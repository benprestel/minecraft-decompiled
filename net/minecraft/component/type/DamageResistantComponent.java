/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public final class DamageResistantComponent extends Record {
/*    */   private final TagKey<DamageType> types;
/* 14 */   public static final PacketCodec<RegistryByteBuf, DamageResistantComponent> PACKET_CODEC = PacketCodec.tuple(TagKey.packetCodec(RegistryKeys.DAMAGE_TYPE), DamageResistantComponent::types, DamageResistantComponent::new); public static final Codec<DamageResistantComponent> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TagKey.codec(RegistryKeys.DAMAGE_TYPE).fieldOf("types").forGetter(DamageResistantComponent::types)).apply((Applicative)instance, DamageResistantComponent::new)); }
/*    */    public TagKey<DamageType> types() {
/*    */     return this.types;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/DamageResistantComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/DamageResistantComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public boolean resists(DamageSource damageSource) {
/* 22 */     return damageSource.isIn(this.types);
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/DamageResistantComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DamageResistantComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/DamageResistantComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DamageResistantComponent;
/*    */   }
/*    */   
/*    */   public DamageResistantComponent(TagKey<DamageType> tagKey) {
/*    */     this.types = tagKey;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\DamageResistantComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */