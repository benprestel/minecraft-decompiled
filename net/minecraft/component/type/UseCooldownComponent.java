/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class UseCooldownComponent extends Record {
/*    */   private final float seconds;
/* 17 */   public static final PacketCodec<RegistryByteBuf, UseCooldownComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, UseCooldownComponent::seconds, Identifier.PACKET_CODEC.collect(PacketCodecs::optional), UseCooldownComponent::cooldownGroup, UseCooldownComponent::new); private final Optional<Identifier> cooldownGroup; public static final Codec<UseCooldownComponent> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_FLOAT.fieldOf("seconds").forGetter(UseCooldownComponent::seconds), (App)Identifier.CODEC.optionalFieldOf("cooldown_group").forGetter(UseCooldownComponent::cooldownGroup)).apply((Applicative)instance, UseCooldownComponent::new)); }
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
/*    */   public UseCooldownComponent(float seconds) {
/* 32 */     this(seconds, Optional.empty());
/*    */   }
/*    */   
/*    */   public int getCooldownTicks() {
/* 36 */     return (int)(this.seconds * 20.0F);
/*    */   }
/*    */   
/*    */   public void set(ItemStack stack, LivingEntity user) {
/* 40 */     if (user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/* 41 */       playerEntity.getItemCooldownManager().set(stack, getCooldownTicks()); }
/*    */   
/*    */   }
/*    */   
/*    */   public UseCooldownComponent(float f, Optional<Identifier> optional) {
/*    */     this.seconds = f;
/*    */     this.cooldownGroup = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/UseCooldownComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/UseCooldownComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/UseCooldownComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/UseCooldownComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/UseCooldownComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/UseCooldownComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float seconds() {
/*    */     return this.seconds;
/*    */   }
/*    */   
/*    */   public Optional<Identifier> cooldownGroup() {
/*    */     return this.cooldownGroup;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\UseCooldownComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */