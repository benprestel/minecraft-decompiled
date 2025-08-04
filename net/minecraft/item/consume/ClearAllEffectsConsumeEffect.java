/*    */ package net.minecraft.item.consume;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class ClearAllEffectsConsumeEffect
/*    */   extends Record implements ConsumeEffect {
/*    */   public static final ClearAllEffectsConsumeEffect INSTANCE = new ClearAllEffectsConsumeEffect();
/*    */   public static final MapCodec<ClearAllEffectsConsumeEffect> CODEC = MapCodec.unit(INSTANCE);
/*    */   public static final PacketCodec<RegistryByteBuf, ClearAllEffectsConsumeEffect> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public ConsumeEffect.Type<ClearAllEffectsConsumeEffect> getType() {
/* 17 */     return ConsumeEffect.Type.CLEAR_ALL_EFFECTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
/* 22 */     return user.clearStatusEffects();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/consume/ClearAllEffectsConsumeEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\ClearAllEffectsConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */