package net.minecraft.structure;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

interface Part {
  void init();
  
  boolean create(StructureTemplateManager paramStructureTemplateManager, int paramInt, EndCityGenerator.Piece paramPiece, BlockPos paramBlockPos, List<StructurePiece> paramList, Random paramRandom);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\EndCityGenerator$Part.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */