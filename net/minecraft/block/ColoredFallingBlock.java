/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.ColorCode;
/*    */ 
/*    */ public class ColoredFallingBlock extends FallingBlock {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ColorCode.CODEC.fieldOf("falling_dust_color").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ColoredFallingBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<ColoredFallingBlock> CODEC;
/*    */   protected final ColorCode color;
/*    */   
/*    */   public MapCodec<? extends ColoredFallingBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ColoredFallingBlock(ColorCode color, AbstractBlock.Settings settings) {
/* 22 */     super(settings);
/* 23 */     this.color = color;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColor(BlockState state, BlockView world, BlockPos pos) {
/* 28 */     return this.color.rgba();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ColoredFallingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */