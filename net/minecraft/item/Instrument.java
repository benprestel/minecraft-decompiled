/*    */ package net.minecraft.item;
/*    */ 
/*    */ 
/*    */ public final class Instrument extends Record {
/*    */   private final RegistryEntry<SoundEvent> soundEvent;
/*    */   private final float useDuration;
/*    */   private final float range;
/*    */   private final Text description;
/*    */   public static final Codec<Instrument> CODEC;
/*    */   
/*    */   public Instrument(RegistryEntry<SoundEvent> registryEntry, float f, float g, Text text) {
/*    */     this.soundEvent = registryEntry;
/*    */     this.useDuration = f;
/*    */     this.range = g;
/*    */     this.description = text;
/*    */   }
/*    */   
/* 18 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound_event").forGetter(Instrument::soundEvent), (App)Codecs.POSITIVE_FLOAT.fieldOf("use_duration").forGetter(Instrument::useDuration), (App)Codecs.POSITIVE_FLOAT.fieldOf("range").forGetter(Instrument::range), (App)TextCodecs.CODEC.fieldOf("description").forGetter(Instrument::description)).apply((Applicative)instance, Instrument::new)); } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/Instrument;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/Instrument;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/Instrument;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/Instrument;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/Instrument;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/Instrument;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/* 24 */   } public static final PacketCodec<RegistryByteBuf, Instrument> PACKET_CODEC = PacketCodec.tuple(SoundEvent.ENTRY_PACKET_CODEC, Instrument::soundEvent, PacketCodecs.FLOAT, Instrument::useDuration, PacketCodecs.FLOAT, Instrument::range, TextCodecs.REGISTRY_PACKET_CODEC, Instrument::description, Instrument::new); public RegistryEntry<SoundEvent> soundEvent() { return this.soundEvent; } public float useDuration() { return this.useDuration; } public float range() { return this.range; } public Text description() { return this.description; } public static final Codec<RegistryEntry<Instrument>> ENTRY_CODEC = (Codec<RegistryEntry<Instrument>>)RegistryElementCodec.of(RegistryKeys.INSTRUMENT, CODEC); public static final PacketCodec<RegistryByteBuf, RegistryEntry<Instrument>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.INSTRUMENT, PACKET_CODEC);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\Instrument.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */