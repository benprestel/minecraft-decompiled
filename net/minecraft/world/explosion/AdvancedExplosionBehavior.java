/*    */ package net.minecraft.world.explosion;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ 
/*    */ public class AdvancedExplosionBehavior
/*    */   extends ExplosionBehavior
/*    */ {
/*    */   private final boolean destroyBlocks;
/*    */   private final boolean damageEntities;
/*    */   private final Optional<Float> knockbackModifier;
/*    */   private final Optional<RegistryEntryList<Block>> immuneBlocks;
/*    */   
/*    */   public AdvancedExplosionBehavior(boolean destroyBlocks, boolean damageEntities, Optional<Float> knockbackModifier, Optional<RegistryEntryList<Block>> immuneBlocks) {
/* 22 */     this.destroyBlocks = destroyBlocks;
/* 23 */     this.damageEntities = damageEntities;
/* 24 */     this.knockbackModifier = knockbackModifier;
/* 25 */     this.immuneBlocks = immuneBlocks;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/* 30 */     if (this.immuneBlocks.isPresent()) {
/* 31 */       return blockState.isIn(this.immuneBlocks.get()) ? Optional.of(Float.valueOf(3600000.0F)) : Optional.empty();
/*    */     }
/* 33 */     return super.getBlastResistance(explosion, world, pos, blockState, fluidState);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) {
/* 39 */     return this.destroyBlocks;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldDamage(Explosion explosion, Entity entity) {
/* 44 */     return this.damageEntities;
/*    */   }
/*    */   
/*    */   public float getKnockbackModifier(Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: instanceof net/minecraft/entity/player/PlayerEntity
/*    */     //   4: ifeq -> 26
/*    */     //   7: aload_1
/*    */     //   8: checkcast net/minecraft/entity/player/PlayerEntity
/*    */     //   11: astore_3
/*    */     //   12: aload_3
/*    */     //   13: invokevirtual getAbilities : ()Lnet/minecraft/entity/player/PlayerAbilities;
/*    */     //   16: getfield flying : Z
/*    */     //   19: ifeq -> 26
/*    */     //   22: iconst_1
/*    */     //   23: goto -> 27
/*    */     //   26: iconst_0
/*    */     //   27: istore_2
/*    */     //   28: iload_2
/*    */     //   29: ifeq -> 36
/*    */     //   32: fconst_0
/*    */     //   33: goto -> 56
/*    */     //   36: aload_0
/*    */     //   37: getfield knockbackModifier : Ljava/util/Optional;
/*    */     //   40: aload_0
/*    */     //   41: aload_1
/*    */     //   42: <illegal opcode> get : (Lnet/minecraft/world/explosion/AdvancedExplosionBehavior;Lnet/minecraft/entity/Entity;)Ljava/util/function/Supplier;
/*    */     //   47: invokevirtual orElseGet : (Ljava/util/function/Supplier;)Ljava/lang/Object;
/*    */     //   50: checkcast java/lang/Float
/*    */     //   53: invokevirtual floatValue : ()F
/*    */     //   56: freturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #49	-> 0
/*    */     //   #50	-> 28
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	57	0	this	Lnet/minecraft/world/explosion/AdvancedExplosionBehavior;
/*    */     //   0	57	1	entity	Lnet/minecraft/entity/Entity;
/*    */     //   12	14	3	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*    */     //   28	29	2	bl	Z
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\explosion\AdvancedExplosionBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */