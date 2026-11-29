package dev.lynx.tfcrecords;

import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(RecordsBackport.ID)
public final class RecordsBackport {
    static final String ID = "tfc_records";
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    private static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, ID);

    public RecordsBackport(IEventBus bus) {
        for (String song : List.of("tears", "lava_chicken", "bounce", "flurry")) {
            var key = ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(ID, song));
            SOUNDS.register("music_disc." + song, SoundEvent::createVariableRangeEvent);
            ITEMS.registerSimpleItem("music_disc_" + song, new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(key));
        }
        ITEMS.register(bus);
        SOUNDS.register(bus);
        bus.addListener(RecordsBackport::addToTab);
    }

    private static void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            ITEMS.getEntries().forEach(entry -> event.accept(entry.get()));
        }
    }
}
