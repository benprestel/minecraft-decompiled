/*    */ package net.minecraft.item.consume;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ public interface ConsumeEffect
/*    */ {
/*    */   public static final Codec<ConsumeEffect> CODEC = Registries.CONSUME_EFFECT_TYPE.getCodec().dispatch(ConsumeEffect::getType, Type::codec);
/*    */   public static final PacketCodec<RegistryByteBuf, ConsumeEffect> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.CONSUME_EFFECT_TYPE).dispatch(ConsumeEffect::getType, Type::streamCodec);
/*    */   
/*    */   Type<? extends ConsumeEffect> getType();
/*    */   
/*    */   boolean onConsume(World paramWorld, ItemStack paramItemStack, LivingEntity paramLivingEntity);
/*    */   
/*    */   public static final class Type<T extends ConsumeEffect>
/*    */     extends Record
/*    */   {
/*    */     private final MapCodec<T> codec;
/*    */     private final PacketCodec<RegistryByteBuf, T> streamCodec;
/*    */     public static final Type<ApplyEffectsConsumeEffect> APPLY_EFFECTS = register("apply_effects", ApplyEffectsConsumeEffect.CODEC, ApplyEffectsConsumeEffect.PACKET_CODEC);
/*    */     public static final Type<RemoveEffectsConsumeEffect> REMOVE_EFFECTS = register("remove_effects", RemoveEffectsConsumeEffect.CODEC, RemoveEffectsConsumeEffect.PACKET_CODEC);
/*    */     public static final Type<ClearAllEffectsConsumeEffect> CLEAR_ALL_EFFECTS = register("clear_all_effects", ClearAllEffectsConsumeEffect.CODEC, ClearAllEffectsConsumeEffect.PACKET_CODEC);
/*    */     public static final Type<TeleportRandomlyConsumeEffect> TELEPORT_RANDOMLY = register("teleport_randomly", TeleportRandomlyConsumeEffect.CODEC, TeleportRandomlyConsumeEffect.PACKET_CODEC);
/*    */     public static final Type<PlaySoundConsumeEffect> PLAY_SOUND = register("play_sound", PlaySoundConsumeEffect.CODEC, PlaySoundConsumeEffect.PACKET_CODEC);
/*    */     
/*    */     public Type(MapCodec<T> mapCodec, PacketCodec<RegistryByteBuf, T> packetCodec) {
/*    */       this.codec = mapCodec;
/*    */       this.streamCodec = packetCodec;
/*    */     }
/*    */     
/*    */     private static <T extends ConsumeEffect> Type<T> register(String id, MapCodec<T> codec, PacketCodec<RegistryByteBuf, T> packetCodec) {
/* 42 */       return (Type<T>)Registry.register(Registries.CONSUME_EFFECT_TYPE, id, new Type<>(codec, packetCodec));
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/ConsumeEffect$Type;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/ConsumeEffect$Type;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/ConsumeEffect$Type;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/item/consume/ConsumeEffect$Type<TT;>;
/*    */     }
/*    */     
/*    */     public MapCodec<T> codec() {
/*    */       return this.codec;
/*    */     }
/*    */     
/*    */     public PacketCodec<RegistryByteBuf, T> streamCodec() {
/*    */       return this.streamCodec;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\ConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */