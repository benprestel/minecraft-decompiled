/*    */ package net.minecraft.item.consume;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class RemoveEffectsConsumeEffect extends Record implements ConsumeEffect {
/*    */   private final RegistryEntryList<StatusEffect> effects;
/* 19 */   public static final PacketCodec<RegistryByteBuf, RemoveEffectsConsumeEffect> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.registryEntryList(RegistryKeys.STATUS_EFFECT), RemoveEffectsConsumeEffect::effects, RemoveEffectsConsumeEffect::new); public static final MapCodec<RemoveEffectsConsumeEffect> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.STATUS_EFFECT).fieldOf("effects").forGetter(RemoveEffectsConsumeEffect::effects)).apply((Applicative)instance, RemoveEffectsConsumeEffect::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public RemoveEffectsConsumeEffect(RegistryEntry<StatusEffect> effect) {
/* 27 */     this((RegistryEntryList<StatusEffect>)RegistryEntryList.of(new RegistryEntry[] { effect }));
/*    */   }
/*    */ 
/*    */   
/*    */   public ConsumeEffect.Type<RemoveEffectsConsumeEffect> getType() {
/* 32 */     return ConsumeEffect.Type.REMOVE_EFFECTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
/* 37 */     boolean bl = false;
/*    */     
/* 39 */     for (RegistryEntry<StatusEffect> registryEntry : this.effects) {
/* 40 */       if (user.removeStatusEffect(registryEntry)) {
/* 41 */         bl = true;
/*    */       }
/*    */     } 
/*    */     
/* 45 */     return bl;
/*    */   }
/*    */   
/*    */   public RemoveEffectsConsumeEffect(RegistryEntryList<StatusEffect> registryEntryList) {
/*    */     this.effects = registryEntryList;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/consume/RemoveEffectsConsumeEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<StatusEffect> effects() {
/*    */     return this.effects;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\RemoveEffectsConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */