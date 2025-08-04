/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.component.type.BlockStateComponent;
/*    */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*    */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public final class SetBlockPropertiesEnchantmentEffect extends Record implements EnchantmentEntityEffect {
/*    */   static {
/* 22 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockStateComponent.CODEC.fieldOf("properties").forGetter(SetBlockPropertiesEnchantmentEffect::properties), (App)Vec3i.CODEC.optionalFieldOf("offset", Vec3i.ZERO).forGetter(SetBlockPropertiesEnchantmentEffect::offset), (App)GameEvent.CODEC.optionalFieldOf("trigger_game_event").forGetter(SetBlockPropertiesEnchantmentEffect::triggerGameEvent)).apply((Applicative)instance, SetBlockPropertiesEnchantmentEffect::new));
/*    */   }
/*    */   
/*    */   private final BlockStateComponent properties;
/*    */   private final Vec3i offset;
/*    */   private final Optional<RegistryEntry<GameEvent>> triggerGameEvent;
/*    */   public static final MapCodec<SetBlockPropertiesEnchantmentEffect> CODEC;
/*    */   
/*    */   public SetBlockPropertiesEnchantmentEffect(BlockStateComponent properties) {
/* 31 */     this(properties, Vec3i.ZERO, (Optional)Optional.of(GameEvent.BLOCK_CHANGE));
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) {
/* 36 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos).add(this.offset);
/* 37 */     BlockState blockState = user.getWorld().getBlockState(blockPos);
/* 38 */     BlockState blockState2 = this.properties.applyToState(blockState);
/* 39 */     if (blockState != blockState2 && user.getWorld().setBlockState(blockPos, blockState2, 3)) {
/* 40 */       this.triggerGameEvent.ifPresent(gameEvent -> serverWorld.emitGameEvent(entity, gameEvent, blockPos));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<SetBlockPropertiesEnchantmentEffect> getCodec() {
/* 46 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SetBlockPropertiesEnchantmentEffect(BlockStateComponent blockStateComponent, Vec3i vec3i, Optional<RegistryEntry<GameEvent>> optional) {
/*    */     this.properties = blockStateComponent;
/*    */     this.offset = vec3i;
/*    */     this.triggerGameEvent = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/SetBlockPropertiesEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockStateComponent properties() {
/*    */     return this.properties;
/*    */   }
/*    */   
/*    */   public Vec3i offset() {
/*    */     return this.offset;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntry<GameEvent>> triggerGameEvent() {
/*    */     return this.triggerGameEvent;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\SetBlockPropertiesEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */