/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ 
/*    */ public class RandomFeatureEntry {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance").forGetter(())).apply((Applicative)instance, RandomFeatureEntry::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<RandomFeatureEntry> CODEC;
/*    */   
/*    */   public final RegistryEntry<PlacedFeature> feature;
/*    */   public final float chance;
/*    */   
/*    */   public RandomFeatureEntry(RegistryEntry<PlacedFeature> feature, float chance) {
/* 23 */     this.feature = feature;
/* 24 */     this.chance = chance;
/*    */   }
/*    */   
/*    */   public boolean generate(StructureWorldAccess world, ChunkGenerator chunkGenerator, Random random, BlockPos pos) {
/* 28 */     return ((PlacedFeature)this.feature.value()).generateUnregistered(world, chunkGenerator, random, pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomFeatureEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */