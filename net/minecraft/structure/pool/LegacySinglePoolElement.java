/*    */ package net.minecraft.structure.pool;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.StructureLiquidSettings;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*    */ import net.minecraft.structure.processor.StructureProcessor;
/*    */ import net.minecraft.structure.processor.StructureProcessorList;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ 
/*    */ public class LegacySinglePoolElement extends SinglePoolElement {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)locationGetter(), (App)processorsGetter(), (App)projectionGetter(), (App)overrideLiquidSettingsGetter()).apply((Applicative)instance, LegacySinglePoolElement::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<LegacySinglePoolElement> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   protected LegacySinglePoolElement(Either<Identifier, StructureTemplate> either, RegistryEntry<StructureProcessorList> registryEntry, StructurePool.Projection projection, Optional<StructureLiquidSettings> optional) {
/* 29 */     super(either, registryEntry, projection, optional);
/*    */   }
/*    */ 
/*    */   
/*    */   protected StructurePlacementData createPlacementData(BlockRotation rotation, BlockBox box, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/* 34 */     StructurePlacementData structurePlacementData = super.createPlacementData(rotation, box, liquidSettings, keepJigsaws);
/* 35 */     structurePlacementData.removeProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS);
/* 36 */     structurePlacementData.addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS);
/* 37 */     return structurePlacementData;
/*    */   }
/*    */ 
/*    */   
/*    */   public StructurePoolElementType<?> getType() {
/* 42 */     return StructurePoolElementType.LEGACY_SINGLE_POOL_ELEMENT;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 47 */     return "LegacySingle[" + String.valueOf(this.location) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\LegacySinglePoolElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */