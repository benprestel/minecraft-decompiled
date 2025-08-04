/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public class StainedGlassPaneBlock extends PaneBlock implements Stainable {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(StainedGlassPaneBlock::getColor), (App)createSettingsCodec()).apply((Applicative)instance, StainedGlassPaneBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<StainedGlassPaneBlock> CODEC;
/*    */   private final DyeColor color;
/*    */   
/*    */   public MapCodec<StainedGlassPaneBlock> getCodec() {
/* 16 */     return CODEC;
/*    */   }
/*    */   
/*    */   public StainedGlassPaneBlock(DyeColor color, AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/* 21 */     this.color = color;
/* 22 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   public DyeColor getColor() {
/* 27 */     return this.color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StainedGlassPaneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */