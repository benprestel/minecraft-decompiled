package net.minecraft.world;

import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.Map;
import net.minecraft.structure.StructureStart;
import net.minecraft.world.gen.structure.Structure;
import org.jetbrains.annotations.Nullable;

public interface StructureHolder {
  @Nullable
  StructureStart getStructureStart(Structure paramStructure);
  
  void setStructureStart(Structure paramStructure, StructureStart paramStructureStart);
  
  LongSet getStructureReferences(Structure paramStructure);
  
  void addStructureReference(Structure paramStructure, long paramLong);
  
  Map<Structure, LongSet> getStructureReferences();
  
  void setStructureReferences(Map<Structure, LongSet> paramMap);
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\StructureHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */