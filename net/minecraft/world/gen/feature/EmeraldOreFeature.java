/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class EmeraldOreFeature
/*    */   extends Feature<EmeraldOreFeatureConfig> {
/*    */   public EmeraldOreFeature(Codec<EmeraldOreFeatureConfig> codec) {
/* 11 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<EmeraldOreFeatureConfig> context) {
/* 16 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 17 */     BlockPos blockPos = context.getOrigin();
/* 18 */     EmeraldOreFeatureConfig emeraldOreFeatureConfig = (EmeraldOreFeatureConfig)context.getConfig();
/*    */     
/* 20 */     for (OreFeatureConfig.Target target : emeraldOreFeatureConfig.targets) {
/* 21 */       if (target.target.test(structureWorldAccess.getBlockState(blockPos), context.getRandom())) {
/* 22 */         structureWorldAccess.setBlockState(blockPos, target.state, 2);
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 27 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EmeraldOreFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */