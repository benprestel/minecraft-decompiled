/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.SculkSpreadManager;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public class SculkBlock extends ExperienceDroppingBlock implements SculkSpreadable {
/*    */   public static final MapCodec<SculkBlock> CODEC = createCodec(SculkBlock::new);
/*    */   
/*    */   public MapCodec<SculkBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SculkBlock(AbstractBlock.Settings settings) {
/* 23 */     super((IntProvider)ConstantIntProvider.create(1), settings);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) {
/* 30 */     int i = cursor.getCharge();
/* 31 */     if (i == 0 || random.nextInt(spreadManager.getSpreadChance()) != 0)
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 48 */       return i; }  BlockPos blockPos = cursor.getPos(); boolean bl = blockPos.isWithinDistance((Vec3i)catalystPos, spreadManager.getMaxDistance()); if (bl || !shouldNotDecay(world, blockPos))
/*    */       return (random.nextInt(spreadManager.getDecayChance()) != 0) ? i : (i - (bl ? 1 : getDecay(spreadManager, blockPos, catalystPos, i)));  int j = spreadManager.getExtraBlockChance(); if (random.nextInt(j) < i) {
/*    */       BlockPos blockPos2 = blockPos.up(); BlockState blockState = getExtraBlockState(world, blockPos2, random, spreadManager.isWorldGen()); world.setBlockState(blockPos2, blockState, 3);
/*    */       world.playSound(null, blockPos, blockState.getSoundGroup().getPlaceSound(), SoundCategory.BLOCKS, 1.0F, 1.0F);
/*    */     } 
/* 53 */     return Math.max(0, i - j); } private static int getDecay(SculkSpreadManager spreadManager, BlockPos cursorPos, BlockPos catalystPos, int charge) { int i = spreadManager.getMaxDistance();
/* 54 */     float f = MathHelper.square((float)Math.sqrt(cursorPos.getSquaredDistance((Vec3i)catalystPos)) - i);
/* 55 */     int j = MathHelper.square(24 - i);
/* 56 */     float g = Math.min(1.0F, f / j);
/* 57 */     return Math.max(1, (int)(charge * g * 0.5F)); }
/*    */ 
/*    */   
/*    */   private BlockState getExtraBlockState(WorldAccess world, BlockPos pos, Random random, boolean allowShrieker) {
/*    */     BlockState blockState;
/* 62 */     if (random.nextInt(11) == 0) {
/* 63 */       blockState = (BlockState)Blocks.SCULK_SHRIEKER.getDefaultState().with((Property)SculkShriekerBlock.CAN_SUMMON, Boolean.valueOf(allowShrieker));
/*    */     } else {
/* 65 */       blockState = Blocks.SCULK_SENSOR.getDefaultState();
/*    */     } 
/*    */     
/* 68 */     return (blockState.contains((Property)Properties.WATERLOGGED) && !world.getFluidState(pos).isEmpty()) ? (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true)) : blockState;
/*    */   }
/*    */   
/*    */   private static boolean shouldNotDecay(WorldAccess world, BlockPos pos) {
/* 72 */     BlockState blockState = world.getBlockState(pos.up());
/* 73 */     if (!blockState.isAir() && (!blockState.isOf(Blocks.WATER) || !blockState.getFluidState().isOf((Fluid)Fluids.WATER)))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 89 */       return false; }  int i = 0; for (BlockPos blockPos : BlockPos.iterate(pos.add(-4, 0, -4), pos.add(4, 2, 4))) {
/*    */       BlockState blockState2 = world.getBlockState(blockPos); if (blockState2.isOf(Blocks.SCULK_SENSOR) || blockState2.isOf(Blocks.SCULK_SHRIEKER))
/*    */         i++; 
/*    */       if (i > 2)
/*    */         return false; 
/*    */     } 
/* 95 */     return true; } public boolean shouldConvertToSpreadable() { return false; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */