"""Import only the four discs from a locally installed PrismLauncher client."""
import argparse
import hashlib
import json
import os
from pathlib import Path
from zipfile import ZipFile

SONGS = {'tears', 'lava_chicken', 'bounce', 'flurry'}
SOURCE = '26.4-pre-1'
NS = 'tfc_disc'


def song_names(client):
    return {Path(n).stem for n in client.namelist()
            if n.startswith('data/minecraft/jukebox_song/') and n.endswith('.json')}


def save(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_bytes(data)


def save_json(path, data):
    save(path, (json.dumps(data, indent=2, ensure_ascii=False) + '\n').encode())


def extract(prism, out):
    def jar(version):
        return ZipFile(prism / f'libraries/com/mojang/minecraft/{version}/minecraft-{version}-client.jar')

    index_id = json.loads((prism / f'meta/net.minecraft/{SOURCE}.json').read_bytes())['assetIndex']['id']
    index = json.loads((prism / f'assets/indexes/{index_id}.json').read_bytes())['objects']

    def asset(name):
        entry = index['minecraft/' + name]
        sha = entry['hash']
        data = (prism / 'assets/objects' / sha[:2] / sha).read_bytes()
        if hashlib.sha1(data).hexdigest() != sha or len(data) != entry['size']:
            raise ValueError('Corrupt Prism asset: ' + name)
        return data

    with jar(SOURCE) as client, jar('1.21.1') as old:
        actual = song_names(client) - song_names(old)
        if actual != SONGS:
            raise ValueError(f'Unexpected catalogue difference: {actual}')
        arts = out / 'assets' / NS
        event_defs = json.loads(asset('sounds.json'))
        sounds = {}
        for song in sorted(SONGS):
            item = 'music_disc_' + song
            event = 'music_disc.' + song
            source = f'textures/item/{item}.png'
            save(arts / source, client.read('assets/minecraft/' + source))
            info = json.loads(client.read(f'data/minecraft/jukebox_song/{song}.json'))
            info['description']['translate'] = f'jukebox_song.{NS}.{song}'
            info['sound_event'] = NS + ':' + event
            save_json(out / f'data/{NS}/jukebox_song/{song}.json', info)
            # Older stacks can store the song key in their jukebox_playable component.
            save_json(out / f'data/tfc_records/jukebox_song/{song}.json', info)
            definition = event_defs[event]
            for sound in definition['sounds']:
                audio = 'sounds/' + sound['name'] + '.ogg'
                target = f'discs/{Path(sound["name"]).name}'
                save(arts / f'sounds/{target}.ogg', asset(audio))
                sound['name'] = f'{NS}:{target}'
            sounds[event] = definition
            save_json(arts / f'models/item/{item}.json', {'parent': 'minecraft:item/template_music_disc',
                      'textures': {'layer0': f'{NS}:item/{item}'}})
        save_json(arts / 'sounds.json', sounds)
        for locale in ('en_us', 'zh_cn', 'zh_tw'):
            file = f'lang/{locale}.json'
            lang = json.loads(client.read('assets/minecraft/' + file) if locale == 'en_us' else asset(file))
            translations = {key.replace('.minecraft.', f'.{NS}.'): lang[key] for s in SONGS
                            for key in (f'item.minecraft.music_disc_{s}', f'jukebox_song.minecraft.{s}')}
            save_json(arts / file, dict(sorted(translations.items())))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path)
    parser.add_argument('--prism', type=Path, default=os.environ.get('PRISM_HOME', Path.home() / '.local/share/PrismLauncher'))
    args = parser.parse_args()
    try:
        extract(args.prism, args.output)
    except (FileNotFoundError, KeyError, ValueError) as error:
        parser.exit(1, f'Import failed: {error}\nSet PRISM_HOME and install 1.21.1 and {SOURCE} (including sounds).\n')
