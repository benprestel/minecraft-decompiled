/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class WeaponComponent extends Record {
/*    */   private final int itemDamagePerAttack;
/*    */   private final float disableBlockingForSeconds;
/* 13 */   public static final PacketCodec<RegistryByteBuf, WeaponComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, WeaponComponent::itemDamagePerAttack, PacketCodecs.FLOAT, WeaponComponent::disableBlockingForSeconds, WeaponComponent::new); public static final float AXE_DISABLE_BLOCKING_FOR_SECONDS = 5.0F; public static final Codec<WeaponComponent> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.optionalFieldOf("item_damage_per_attack", Integer.valueOf(1)).forGetter(WeaponComponent::itemDamagePerAttack), (App)Codecs.NON_NEGATIVE_FLOAT.optionalFieldOf("disable_blocking_for_seconds", Float.valueOf(0.0F)).forGetter(WeaponComponent::disableBlockingForSeconds)).apply((Applicative)instance, WeaponComponent::new)); }
/*    */    public float disableBlockingForSeconds() {
/*    */     return this.disableBlockingForSeconds;
/*    */   }
/*    */   public int itemDamagePerAttack() {
/*    */     return this.itemDamagePerAttack;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/WeaponComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/WeaponComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public WeaponComponent(int itemDamagePerAttack) {
/* 24 */     this(itemDamagePerAttack, 0.0F);
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/WeaponComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/WeaponComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/WeaponComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/WeaponComponent;
/*    */   }
/*    */   
/*    */   public WeaponComponent(int i, float f) {
/*    */     this.itemDamagePerAttack = i;
/*    */     this.disableBlockingForSeconds = f;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\WeaponComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */