/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public final class ReplaceDiskEnchantmentEffect
/*    */   extends Record implements EnchantmentEntityEffect {
/*    */   private final EnchantmentLevelBasedValue radius;
/*    */   
/*    */   static {
/* 30 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("radius").forGetter(ReplaceDiskEnchantmentEffect::radius), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("height").forGetter(ReplaceDiskEnchantmentEffect::height), (App)Vec3i.CODEC.optionalFieldOf("offset", Vec3i.ZERO).forGetter(ReplaceDiskEnchantmentEffect::offset), (App)BlockPredicate.BASE_CODEC.optionalFieldOf("predicate").forGetter(ReplaceDiskEnchantmentEffect::predicate), (App)BlockStateProvider.TYPE_CODEC.fieldOf("block_state").forGetter(ReplaceDiskEnchantmentEffect::blockState), (App)GameEvent.CODEC.optionalFieldOf("trigger_game_event").forGetter(ReplaceDiskEnchantmentEffect::triggerGameEvent)).apply((Applicative)instance, ReplaceDiskEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final EnchantmentLevelBasedValue height;
/*    */   
/*    */   private final Vec3i offset;
/*    */   private final Optional<BlockPredicate> predicate;
/*    */   private final BlockStateProvider blockState;
/*    */   private final Optional<RegistryEntry<GameEvent>> triggerGameEvent;
/*    */   public static final MapCodec<ReplaceDiskEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 43 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos).add(this.offset);
/* 44 */     Random random = user.getRandom();
/* 45 */     int i = (int)this.radius.getValue(level);
/* 46 */     int j = (int)this.height.getValue(level);
/*    */     
/* 48 */     for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-i, 0, -i), blockPos.add(i, Math.min(j - 1, 0), i))) {
/*    */       
/* 50 */       if (blockPos2.getSquaredDistanceFromCenter(pos.getX(), blockPos2.getY() + 0.5D, pos.getZ()) < MathHelper.square(i) && ((Boolean)this.predicate.<Boolean>map(predicate -> Boolean.valueOf(predicate.test(serverWorld, blockPos))).orElse(Boolean.valueOf(true))).booleanValue() && 
/* 51 */         world.setBlockState(blockPos2, this.blockState.get(random, blockPos2))) {
/* 52 */         this.triggerGameEvent.ifPresent(gameEvent -> serverWorld.emitGameEvent(entity, gameEvent, blockPos));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ReplaceDiskEnchantmentEffect> getCodec() {
/* 59 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ReplaceDiskEnchantmentEffect(EnchantmentLevelBasedValue enchantmentLevelBasedValue, EnchantmentLevelBasedValue enchantmentLevelBasedValue2, Vec3i vec3i, Optional<BlockPredicate> optional, BlockStateProvider blockStateProvider, Optional<RegistryEntry<GameEvent>> optional2) {
/*    */     this.radius = enchantmentLevelBasedValue;
/*    */     this.height = enchantmentLevelBasedValue2;
/*    */     this.offset = vec3i;
/*    */     this.predicate = optional;
/*    */     this.blockState = blockStateProvider;
/*    */     this.triggerGameEvent = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceDiskEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue radius() {
/*    */     return this.radius;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue height() {
/*    */     return this.height;
/*    */   }
/*    */   
/*    */   public Vec3i offset() {
/*    */     return this.offset;
/*    */   }
/*    */   
/*    */   public Optional<BlockPredicate> predicate() {
/*    */     return this.predicate;
/*    */   }
/*    */   
/*    */   public BlockStateProvider blockState() {
/*    */     return this.blockState;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<GameEvent>> triggerGameEvent() {
/*    */     return this.triggerGameEvent;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\ReplaceDiskEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */