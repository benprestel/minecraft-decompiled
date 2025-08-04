/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.border.WorldBorder;
/*    */ 
/*    */ public class DragonEggBlock extends FallingBlock {
/*    */   public static final MapCodec<DragonEggBlock> CODEC = createCodec(DragonEggBlock::new);
/*    */   
/*    */   public MapCodec<DragonEggBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*    */   public DragonEggBlock(AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 31 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 36 */     teleport(state, world, pos);
/* 37 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
/* 42 */     teleport(state, world, pos);
/*    */   }
/*    */   
/*    */   private void teleport(BlockState state, World world, BlockPos pos) {
/* 46 */     WorldBorder worldBorder = world.getWorldBorder();
/*    */     
/* 48 */     for (int i = 0; i < 1000; i++) {
/* 49 */       BlockPos blockPos = pos.add(world.random
/* 50 */           .nextInt(16) - world.random.nextInt(16), world.random.nextInt(8) - world.random.nextInt(8), world.random.nextInt(16) - world.random.nextInt(16));
/*    */       
/* 52 */       if (world.getBlockState(blockPos).isAir() && worldBorder.contains(blockPos)) {
/* 53 */         if (world.isClient) {
/* 54 */           for (int j = 0; j < 128; j++) {
/* 55 */             double d = world.random.nextDouble();
/* 56 */             float f = (world.random.nextFloat() - 0.5F) * 0.2F;
/* 57 */             float g = (world.random.nextFloat() - 0.5F) * 0.2F;
/* 58 */             float h = (world.random.nextFloat() - 0.5F) * 0.2F;
/* 59 */             double e = MathHelper.lerp(d, blockPos.getX(), pos.getX()) + world.random.nextDouble() - 0.5D + 0.5D;
/* 60 */             double k = MathHelper.lerp(d, blockPos.getY(), pos.getY()) + world.random.nextDouble() - 0.5D;
/* 61 */             double l = MathHelper.lerp(d, blockPos.getZ(), pos.getZ()) + world.random.nextDouble() - 0.5D + 0.5D;
/* 62 */             world.addParticleClient((ParticleEffect)ParticleTypes.PORTAL, e, k, l, f, g, h);
/*    */           } 
/*    */         } else {
/* 65 */           world.setBlockState(blockPos, state, 2);
/* 66 */           world.removeBlock(pos, false);
/*    */         } 
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getFallDelay() {
/* 76 */     return 5;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 81 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColor(BlockState state, BlockView world, BlockPos pos) {
/* 86 */     return -16777216;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DragonEggBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */