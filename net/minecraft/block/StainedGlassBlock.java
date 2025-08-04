/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public class StainedGlassBlock extends TransparentBlock implements Stainable {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(StainedGlassBlock::getColor), (App)createSettingsCodec()).apply((Applicative)instance, StainedGlassBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<StainedGlassBlock> CODEC;
/*    */   private final DyeColor color;
/*    */   
/*    */   public MapCodec<StainedGlassBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public StainedGlassBlock(DyeColor color, AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/* 21 */     this.color = color;
/*    */   }
/*    */ 
/*    */   
/*    */   public DyeColor getColor() {
/* 26 */     return this.color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StainedGlassBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */