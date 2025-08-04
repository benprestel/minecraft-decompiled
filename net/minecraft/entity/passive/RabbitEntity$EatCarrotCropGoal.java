/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CarrotsBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class EatCarrotCropGoal
/*     */   extends MoveToTargetPosGoal
/*     */ {
/*     */   private final RabbitEntity rabbit;
/*     */   private boolean wantsCarrots;
/*     */   private boolean hasTarget;
/*     */   
/*     */   public EatCarrotCropGoal(RabbitEntity rabbit) {
/* 451 */     super(rabbit, 0.699999988079071D, 16);
/* 452 */     this.rabbit = rabbit;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 457 */     if (this.cooldown <= 0) {
/* 458 */       if (!getServerWorld((Entity)this.rabbit).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 459 */         return false;
/*     */       }
/*     */       
/* 462 */       this.hasTarget = false;
/* 463 */       this.wantsCarrots = this.rabbit.wantsCarrots();
/*     */     } 
/*     */     
/* 466 */     return super.canStart();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 471 */     return (this.hasTarget && super.shouldContinue());
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 476 */     super.tick();
/* 477 */     this.rabbit.getLookControl().lookAt(this.targetPos.getX() + 0.5D, (this.targetPos.getY() + 1), this.targetPos.getZ() + 0.5D, 10.0F, this.rabbit.getMaxLookPitchChange());
/*     */ 
/*     */     
/* 480 */     if (hasReached()) {
/* 481 */       World world = this.rabbit.getWorld();
/* 482 */       BlockPos blockPos = this.targetPos.up();
/* 483 */       BlockState blockState = world.getBlockState(blockPos);
/* 484 */       Block block = blockState.getBlock();
/* 485 */       if (this.hasTarget && block instanceof CarrotsBlock) {
/* 486 */         int i = ((Integer)blockState.get((Property)CarrotsBlock.AGE)).intValue();
/* 487 */         if (i == 0) {
/* 488 */           world.setBlockState(blockPos, Blocks.AIR.getDefaultState(), 2);
/* 489 */           world.breakBlock(blockPos, true, (Entity)this.rabbit);
/*     */         } else {
/* 491 */           world.setBlockState(blockPos, (BlockState)blockState.with((Property)CarrotsBlock.AGE, Integer.valueOf(i - 1)), 2);
/* 492 */           world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)this.rabbit));
/* 493 */           world.syncWorldEvent(2001, blockPos, Block.getRawIdFromState(blockState));
/*     */         } 
/*     */         
/* 496 */         this.rabbit.moreCarrotTicks = 40;
/*     */       } 
/*     */       
/* 499 */       this.hasTarget = false;
/* 500 */       this.cooldown = 10;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 506 */     BlockState blockState = world.getBlockState(pos);
/* 507 */     if (blockState.isOf(Blocks.FARMLAND) && this.wantsCarrots && !this.hasTarget) {
/* 508 */       blockState = world.getBlockState(pos.up());
/* 509 */       if (blockState.getBlock() instanceof CarrotsBlock && ((CarrotsBlock)blockState.getBlock()).isMature(blockState)) {
/* 510 */         this.hasTarget = true;
/* 511 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 515 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\RabbitEntity$EatCarrotCropGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */