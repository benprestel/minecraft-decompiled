/*     */ package net.minecraft.world.gen.feature.util;
/*     */ 
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PointedDripstoneBlock;
/*     */ import net.minecraft.block.enums.Thickness;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class DripstoneHelper {
/*     */   protected static double scaleHeightFromRadius(double radius, double scale, double heightScale, double bluntness) {
/*  18 */     if (radius < bluntness) {
/*  19 */       radius = bluntness;
/*     */     }
/*     */     
/*  22 */     double d = 0.384D;
/*  23 */     double e = radius / scale * 0.384D;
/*  24 */     double f = 0.75D * Math.pow(e, 1.3333333333333333D);
/*  25 */     double g = Math.pow(e, 0.6666666666666666D);
/*  26 */     double h = 0.3333333333333333D * Math.log(e);
/*  27 */     double i = heightScale * (f - g - h);
/*  28 */     i = Math.max(i, 0.0D);
/*  29 */     return i / 0.384D * scale;
/*     */   }
/*     */   
/*     */   protected static boolean canGenerateBase(StructureWorldAccess world, BlockPos pos, int height) {
/*  33 */     if (canGenerateOrLava((WorldAccess)world, pos)) {
/*  34 */       return false;
/*     */     }
/*  36 */     float f = 6.0F;
/*  37 */     float g = 6.0F / height;
/*     */     float h;
/*  39 */     for (h = 0.0F; h < 6.2831855F; h += g) {
/*  40 */       int i = (int)(MathHelper.cos(h) * height);
/*  41 */       int j = (int)(MathHelper.sin(h) * height);
/*  42 */       if (canGenerateOrLava((WorldAccess)world, pos.add(i, 0, j))) {
/*  43 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  47 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static boolean canGenerate(WorldAccess world, BlockPos pos) {
/*  52 */     return world.testBlockState(pos, DripstoneHelper::canGenerate);
/*     */   }
/*     */   
/*     */   protected static boolean canGenerateOrLava(WorldAccess world, BlockPos pos) {
/*  56 */     return world.testBlockState(pos, DripstoneHelper::canGenerateOrLava);
/*     */   }
/*     */   
/*     */   protected static void getDripstoneThickness(Direction direction, int height, boolean merge, Consumer<BlockState> callback) {
/*  60 */     if (height >= 3) {
/*  61 */       callback.accept(getState(direction, Thickness.BASE));
/*     */       
/*  63 */       for (int i = 0; i < height - 3; i++) {
/*  64 */         callback.accept(getState(direction, Thickness.MIDDLE));
/*     */       }
/*     */     } 
/*     */     
/*  68 */     if (height >= 2) {
/*  69 */       callback.accept(getState(direction, Thickness.FRUSTUM));
/*     */     }
/*     */     
/*  72 */     if (height >= 1) {
/*  73 */       callback.accept(getState(direction, merge ? Thickness.TIP_MERGE : Thickness.TIP));
/*     */     }
/*     */   }
/*     */   
/*     */   protected static void generatePointedDripstone(WorldAccess world, BlockPos pos, Direction direction, int height, boolean merge) {
/*  78 */     if (!canReplace(world.getBlockState(pos.offset(direction.getOpposite()))))
/*  79 */       return;  BlockPos.Mutable mutable = pos.mutableCopy();
/*  80 */     getDripstoneThickness(direction, height, merge, state -> {
/*     */           if (state.isOf(Blocks.POINTED_DRIPSTONE)) {
/*     */             state = (BlockState)state.with((Property)PointedDripstoneBlock.WATERLOGGED, Boolean.valueOf(worldAccess.isWater((BlockPos)mutable)));
/*     */           }
/*     */           worldAccess.setBlockState((BlockPos)mutable, state, 2);
/*     */           mutable.move(direction);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static boolean generateDripstoneBlock(WorldAccess world, BlockPos pos) {
/*  92 */     BlockState blockState = world.getBlockState(pos);
/*  93 */     if (blockState.isIn(BlockTags.DRIPSTONE_REPLACEABLE_BLOCKS)) {
/*  94 */       world.setBlockState(pos, Blocks.DRIPSTONE_BLOCK.getDefaultState(), 2);
/*  95 */       return true;
/*     */     } 
/*  97 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockState getState(Direction direction, Thickness thickness) {
/* 102 */     return (BlockState)((BlockState)Blocks.POINTED_DRIPSTONE.getDefaultState().with((Property)PointedDripstoneBlock.VERTICAL_DIRECTION, (Comparable)direction)).with((Property)PointedDripstoneBlock.THICKNESS, (Comparable)thickness);
/*     */   }
/*     */   
/*     */   public static boolean canReplaceOrLava(BlockState state) {
/* 106 */     return (canReplace(state) || state.isOf(Blocks.LAVA));
/*     */   }
/*     */   
/*     */   public static boolean canReplace(BlockState state) {
/* 110 */     return (state.isOf(Blocks.DRIPSTONE_BLOCK) || state.isIn(BlockTags.DRIPSTONE_REPLACEABLE_BLOCKS));
/*     */   }
/*     */   
/*     */   public static boolean canGenerate(BlockState state) {
/* 114 */     return (state.isAir() || state.isOf(Blocks.WATER));
/*     */   }
/*     */   
/*     */   public static boolean cannotGenerate(BlockState state) {
/* 118 */     return (!state.isAir() && !state.isOf(Blocks.WATER));
/*     */   }
/*     */   
/*     */   public static boolean canGenerateOrLava(BlockState state) {
/* 122 */     return (state.isAir() || state.isOf(Blocks.WATER) || state.isOf(Blocks.LAVA));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\DripstoneHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */