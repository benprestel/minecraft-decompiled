/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public final class ReplaceBlockEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*    */   static {
/* 22 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3i.CODEC.optionalFieldOf("offset", Vec3i.ZERO).forGetter(ReplaceBlockEnchantmentEffect::offset), (App)BlockPredicate.BASE_CODEC.optionalFieldOf("predicate").forGetter(ReplaceBlockEnchantmentEffect::predicate), (App)BlockStateProvider.TYPE_CODEC.fieldOf("block_state").forGetter(ReplaceBlockEnchantmentEffect::blockState), (App)GameEvent.CODEC.optionalFieldOf("trigger_game_event").forGetter(ReplaceBlockEnchantmentEffect::triggerGameEvent)).apply((Applicative)instance, ReplaceBlockEnchantmentEffect::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Vec3i offset;
/*    */   private final Optional<BlockPredicate> predicate;
/*    */   private final BlockStateProvider blockState;
/*    */   private final Optional<RegistryEntry<GameEvent>> triggerGameEvent;
/*    */   public static final MapCodec<ReplaceBlockEnchantmentEffect> CODEC;
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 33 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos).add(this.offset);
/* 34 */     if (((Boolean)this.predicate.<Boolean>map(predicate -> Boolean.valueOf(predicate.test(serverWorld, blockPos))).orElse(Boolean.valueOf(true))).booleanValue() && 
/* 35 */       world.setBlockState(blockPos, this.blockState.get(user.getRandom(), blockPos))) {
/* 36 */       this.triggerGameEvent.ifPresent(gameEvent -> serverWorld.emitGameEvent(entity, gameEvent, blockPos));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<ReplaceBlockEnchantmentEffect> getCodec() {
/* 42 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ReplaceBlockEnchantmentEffect(Vec3i vec3i, Optional<BlockPredicate> optional, BlockStateProvider blockStateProvider, Optional<RegistryEntry<GameEvent>> optional2) {
/*    */     this.offset = vec3i;
/*    */     this.predicate = optional;
/*    */     this.blockState = blockStateProvider;
/*    */     this.triggerGameEvent = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/ReplaceBlockEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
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


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\ReplaceBlockEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */