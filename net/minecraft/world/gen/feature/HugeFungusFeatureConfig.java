/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ 
/*    */ public class HugeFungusFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockState.CODEC.fieldOf("valid_base_block").forGetter(()), (App)BlockState.CODEC.fieldOf("stem_state").forGetter(()), (App)BlockState.CODEC.fieldOf("hat_state").forGetter(()), (App)BlockState.CODEC.fieldOf("decor_state").forGetter(()), (App)BlockPredicate.BASE_CODEC.fieldOf("replaceable_blocks").forGetter(()), (App)Codec.BOOL.fieldOf("planted").orElse(Boolean.valueOf(false)).forGetter(())).apply((Applicative)instance, HugeFungusFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<HugeFungusFeatureConfig> CODEC;
/*    */   
/*    */   public final BlockState validBaseBlock;
/*    */   
/*    */   public final BlockState stemState;
/*    */   
/*    */   public final BlockState hatState;
/*    */   
/*    */   public final BlockState decorationState;
/*    */   
/*    */   public final BlockPredicate replaceableBlocks;
/*    */   
/*    */   public final boolean planted;
/*    */ 
/*    */   
/*    */   public HugeFungusFeatureConfig(BlockState validBaseBlock, BlockState stemState, BlockState hatState, BlockState decorationState, BlockPredicate replaceableBlocks, boolean planted) {
/* 30 */     this.validBaseBlock = validBaseBlock;
/* 31 */     this.stemState = stemState;
/* 32 */     this.hatState = hatState;
/* 33 */     this.decorationState = decorationState;
/* 34 */     this.replaceableBlocks = replaceableBlocks;
/* 35 */     this.planted = planted;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\HugeFungusFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */