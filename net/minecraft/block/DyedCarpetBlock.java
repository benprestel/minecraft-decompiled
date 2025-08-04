/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public class DyedCarpetBlock extends CarpetBlock {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(DyedCarpetBlock::getDyeColor), (App)createSettingsCodec()).apply((Applicative)instance, DyedCarpetBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<DyedCarpetBlock> CODEC;
/*    */   private final DyeColor dyeColor;
/*    */   
/*    */   public MapCodec<DyedCarpetBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DyedCarpetBlock(DyeColor dyeColor, AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/* 27 */     this.dyeColor = dyeColor;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DyeColor getDyeColor() {
/* 37 */     return this.dyeColor;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DyedCarpetBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */