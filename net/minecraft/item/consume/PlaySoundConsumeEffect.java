/*    */ package net.minecraft.item.consume;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class PlaySoundConsumeEffect extends Record implements ConsumeEffect {
/*    */   private final RegistryEntry<SoundEvent> sound;
/* 15 */   public static final PacketCodec<RegistryByteBuf, PlaySoundConsumeEffect> PACKET_CODEC = PacketCodec.tuple(SoundEvent.ENTRY_PACKET_CODEC, PlaySoundConsumeEffect::sound, PlaySoundConsumeEffect::new); public static final MapCodec<PlaySoundConsumeEffect> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound").forGetter(PlaySoundConsumeEffect::sound)).apply((Applicative)instance, PlaySoundConsumeEffect::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ConsumeEffect.Type<PlaySoundConsumeEffect> getType() {
/* 23 */     return ConsumeEffect.Type.PLAY_SOUND;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
/* 28 */     world.playSound(null, user.getBlockPos(), (SoundEvent)this.sound.value(), user.getSoundCategory(), 1.0F, 1.0F);
/* 29 */     return true;
/*    */   }
/*    */   
/*    */   public PlaySoundConsumeEffect(RegistryEntry<SoundEvent> registryEntry) {
/*    */     this.sound = registryEntry;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/PlaySoundConsumeEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/PlaySoundConsumeEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/PlaySoundConsumeEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/PlaySoundConsumeEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/PlaySoundConsumeEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/consume/PlaySoundConsumeEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> sound() {
/*    */     return this.sound;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\PlaySoundConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */