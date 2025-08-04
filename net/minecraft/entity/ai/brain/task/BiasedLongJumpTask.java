/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiPredicate;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BiasedLongJumpTask<E extends MobEntity>
/*    */   extends LongJumpTask<E>
/*    */ {
/*    */   private final TagKey<Block> favoredBlocks;
/*    */   private final float biasChance;
/*    */   private final List<LongJumpTask.Target> unfavoredTargets;
/*    */   private boolean useBias;
/*    */   
/*    */   public BiasedLongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound, TagKey<Block> favoredBlocks, float biasChance, BiPredicate<E, BlockPos> jumpToPredicate) {
/* 33 */     super(cooldownRange, verticalRange, horizontalRange, maxRange, entityToSound, jumpToPredicate); this.unfavoredTargets = new ArrayList<>();
/* 34 */     this.favoredBlocks = favoredBlocks;
/* 35 */     this.biasChance = biasChance;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void run(ServerWorld serverWorld, E mobEntity, long l) {
/* 40 */     super.run(serverWorld, mobEntity, l);
/* 41 */     this.unfavoredTargets.clear();
/* 42 */     this.useBias = (mobEntity.getRandom().nextFloat() < this.biasChance);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Optional<LongJumpTask.Target> removeRandomTarget(ServerWorld world) {
/* 47 */     if (!this.useBias) {
/* 48 */       return super.removeRandomTarget(world);
/*    */     }
/* 50 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 52 */     while (!this.potentialTargets.isEmpty()) {
/* 53 */       Optional<LongJumpTask.Target> optional = super.removeRandomTarget(world);
/* 54 */       if (optional.isPresent()) {
/* 55 */         LongJumpTask.Target target = optional.get();
/* 56 */         if (world.getBlockState((BlockPos)mutable.set((Vec3i)target.pos(), Direction.DOWN)).isIn(this.favoredBlocks)) {
/* 57 */           return optional;
/*    */         }
/*    */         
/* 60 */         this.unfavoredTargets.add(target);
/*    */       } 
/*    */     } 
/*    */     
/* 64 */     return !this.unfavoredTargets.isEmpty() ? Optional.of(this.unfavoredTargets.remove(0)) : Optional.empty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\BiasedLongJumpTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */