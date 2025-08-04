/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.processor.StructureProcessorList;
/*    */ import net.minecraft.structure.processor.StructureProcessorType;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class FossilFeatureConfig implements FeatureConfig {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.listOf().fieldOf("fossil_structures").forGetter(()), (App)Identifier.CODEC.listOf().fieldOf("overlay_structures").forGetter(()), (App)StructureProcessorType.REGISTRY_CODEC.fieldOf("fossil_processors").forGetter(()), (App)StructureProcessorType.REGISTRY_CODEC.fieldOf("overlay_processors").forGetter(()), (App)Codec.intRange(0, 7).fieldOf("max_empty_corners_allowed").forGetter(())).apply((Applicative)instance, FossilFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<FossilFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final List<Identifier> fossilStructures;
/*    */ 
/*    */   
/*    */   public final List<Identifier> overlayStructures;
/*    */ 
/*    */   
/*    */   public final RegistryEntry<StructureProcessorList> fossilProcessors;
/*    */   
/*    */   public final RegistryEntry<StructureProcessorList> overlayProcessors;
/*    */   
/*    */   public final int maxEmptyCorners;
/*    */ 
/*    */   
/*    */   public FossilFeatureConfig(List<Identifier> fossilStructures, List<Identifier> overlayStructures, RegistryEntry<StructureProcessorList> fossilProcessors, RegistryEntry<StructureProcessorList> overlayProcessors, int maxEmptyCorners) {
/* 35 */     if (fossilStructures.isEmpty())
/* 36 */       throw new IllegalArgumentException("Fossil structure lists need at least one entry"); 
/* 37 */     if (fossilStructures.size() != overlayStructures.size()) {
/* 38 */       throw new IllegalArgumentException("Fossil structure lists must be equal lengths");
/*    */     }
/* 40 */     this.fossilStructures = fossilStructures;
/* 41 */     this.overlayStructures = overlayStructures;
/* 42 */     this.fossilProcessors = fossilProcessors;
/* 43 */     this.overlayProcessors = overlayProcessors;
/* 44 */     this.maxEmptyCorners = maxEmptyCorners;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FossilFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */