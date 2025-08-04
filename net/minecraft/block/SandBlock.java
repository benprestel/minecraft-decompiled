/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.ColorCode;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class SandBlock extends ColoredFallingBlock {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ColorCode.CODEC.fieldOf("falling_dust_color").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, SandBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SandBlock> CODEC;
/*    */   
/*    */   public MapCodec<SandBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SandBlock(ColorCode colorCode, AbstractBlock.Settings settings) {
/* 23 */     super(colorCode, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 28 */     AmbientDesertBlockSounds.tryPlaySandSounds(world, pos, random);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SandBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */