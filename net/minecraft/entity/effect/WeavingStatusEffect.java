/*    */ package net.minecraft.entity.effect;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.Set;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ class WeavingStatusEffect
/*    */   extends StatusEffect {
/*    */   private final ToIntFunction<Random> cobwebChanceFunction;
/*    */   
/*    */   protected WeavingStatusEffect(StatusEffectCategory category, int color, ToIntFunction<Random> cobwebChanceFunction) {
/* 23 */     super(category, color, (ParticleEffect)ParticleTypes.ITEM_COBWEB);
/* 24 */     this.cobwebChanceFunction = cobwebChanceFunction;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onEntityRemoval(ServerWorld world, LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
/* 29 */     if (reason == Entity.RemovalReason.KILLED && (entity instanceof net.minecraft.entity.player.PlayerEntity || world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))) {
/* 30 */       tryPlaceCobweb(world, entity.getRandom(), entity.getBlockPos());
/*    */     }
/*    */   }
/*    */   
/*    */   private void tryPlaceCobweb(ServerWorld world, Random random, BlockPos pos) {
/* 35 */     Set<BlockPos> set = Sets.newHashSet();
/* 36 */     int i = this.cobwebChanceFunction.applyAsInt(random);
/*    */     
/* 38 */     for (BlockPos blockPos : BlockPos.iterateRandomly(random, 15, pos, 1)) {
/* 39 */       BlockPos blockPos2 = blockPos.down();
/* 40 */       if (!set.contains(blockPos) && 
/* 41 */         world.getBlockState(blockPos).isReplaceable() && world.getBlockState(blockPos2).isSideSolidFullSquare((BlockView)world, blockPos2, Direction.UP)) {
/*    */         
/* 43 */         set.add(blockPos.toImmutable());
/* 44 */         if (set.size() >= i) {
/*    */           break;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 50 */     for (BlockPos blockPos : set) {
/* 51 */       world.setBlockState(blockPos, Blocks.COBWEB.getDefaultState(), 3);
/* 52 */       world.syncWorldEvent(3018, blockPos, 0);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\WeavingStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */