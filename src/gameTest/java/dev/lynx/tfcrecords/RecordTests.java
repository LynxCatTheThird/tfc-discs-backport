package dev.lynx.tfcrecords;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder
@PrefixGameTestTemplate(false)
public class RecordTests {
    @GameTest(template = "igloo/top")
    public static void tears(GameTestHelper t) { check(t, "tears", "sapphire", "tfc:powder/salt", 10); }
    @GameTest(template = "igloo/top")
    public static void lavaChicken(GameTestHelper t) { check(t, "lava_chicken", "ruby", "minecraft:feather", 9); }
    @GameTest(template = "igloo/top")
    public static void bounce(GameTestHelper t) { check(t, "bounce", "topaz", "tfc:powder/sulfur", 8); }
    @GameTest(template = "igloo/top")
    public static void flurry(GameTestHelper t) { check(t, "flurry", "diamond", "tfc:powder/native_silver", 7); }

    private static ItemStack item(String id) {
        return new ItemStack(BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(id)).orElseThrow());
    }

    private static void check(GameTestHelper test, String song, String gem, String side, int signal) {
        var level = test.getLevel();
        var g = item("tfc:powder/" + gem);
        var e = item(side);
        var d = item("tfc:blank_disc");
        var grid = CraftingInput.of(3, 3, List.of(g,e,g, e,d,e, g,e,g));
        var recipe = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, level).orElseThrow();
        var record = recipe.value().assemble(grid, level.registryAccess());
        test.assertTrue(record.getCount() == 1 && record.is(item("tfc_records:music_disc_" + song).getItem()), "Wrong recipe output");
        test.assertTrue(record.getRarity() == Rarity.RARE, "Disc should have rare (aqua) rarity");
        var pos = new BlockPos(2, 1, 2);
        test.setBlock(pos, Blocks.JUKEBOX);
        JukeboxBlockEntity box = test.getBlockEntity(pos);
        test.assertTrue(box.canPlaceItem(0, record), "Record rejected");
        box.setTheItem(record);
        var player = box.getSongPlayer();
        test.assertTrue(player.isPlaying() && box.getComparatorOutput() == signal, "Playback or comparator mismatch");
        var sound = player.getSong().soundEvent().value().getLocation().toString();
        test.assertTrue(sound.equals("tfc_records:music_disc." + song), "Wrong sound: " + sound);
        test.assertTrue(box.removeTheItem().is(record.getItem()) && !player.isPlaying(), "Removal did not stop the song");
        test.succeed();
    }
}
