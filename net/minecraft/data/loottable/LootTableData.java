package net.minecraft.data.loottable;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.DyeColor;

public interface LootTableData {
  public static final Map<DyeColor, ItemConvertible> WOOL_FROM_DYE_COLOR = Maps.newEnumMap(Map.ofEntries((Map.Entry<?, ?>[])new Map.Entry[] { 
          Map.entry(DyeColor.WHITE, Blocks.WHITE_WOOL), Map.entry(DyeColor.ORANGE, Blocks.ORANGE_WOOL), Map.entry(DyeColor.MAGENTA, Blocks.MAGENTA_WOOL), Map.entry(DyeColor.LIGHT_BLUE, Blocks.LIGHT_BLUE_WOOL), Map.entry(DyeColor.YELLOW, Blocks.YELLOW_WOOL), Map.entry(DyeColor.LIME, Blocks.LIME_WOOL), Map.entry(DyeColor.PINK, Blocks.PINK_WOOL), Map.entry(DyeColor.GRAY, Blocks.GRAY_WOOL), Map.entry(DyeColor.LIGHT_GRAY, Blocks.LIGHT_GRAY_WOOL), Map.entry(DyeColor.CYAN, Blocks.CYAN_WOOL), 
          Map.entry(DyeColor.PURPLE, Blocks.PURPLE_WOOL), Map.entry(DyeColor.BLUE, Blocks.BLUE_WOOL), Map.entry(DyeColor.BROWN, Blocks.BROWN_WOOL), Map.entry(DyeColor.GREEN, Blocks.GREEN_WOOL), Map.entry(DyeColor.RED, Blocks.RED_WOOL), Map.entry(DyeColor.BLACK, Blocks.BLACK_WOOL) }));
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\LootTableData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */