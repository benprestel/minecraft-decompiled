/*    */ package net.minecraft.block.jukebox;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.component.type.JukeboxPlayableComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class JukeboxSong extends Record {
/*    */   private final RegistryEntry<SoundEvent> soundEvent;
/*    */   private final Text description;
/* 24 */   public static final PacketCodec<RegistryByteBuf, JukeboxSong> PACKET_CODEC = PacketCodec.tuple(SoundEvent.ENTRY_PACKET_CODEC, JukeboxSong::soundEvent, TextCodecs.REGISTRY_PACKET_CODEC, JukeboxSong::description, PacketCodecs.FLOAT, JukeboxSong::lengthInSeconds, PacketCodecs.VAR_INT, JukeboxSong::comparatorOutput, JukeboxSong::new); private final float lengthInSeconds; private final int comparatorOutput; public static final Codec<JukeboxSong> CODEC; public static final Codec<RegistryEntry<JukeboxSong>> ENTRY_CODEC = (Codec<RegistryEntry<JukeboxSong>>)RegistryFixedCodec.of(RegistryKeys.JUKEBOX_SONG); public static final PacketCodec<RegistryByteBuf, RegistryEntry<JukeboxSong>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.JUKEBOX_SONG, PACKET_CODEC); private static final int TICKS_PER_SECOND = 20; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)SoundEvent.ENTRY_CODEC.fieldOf("sound_event").forGetter(JukeboxSong::soundEvent), (App)TextCodecs.CODEC.fieldOf("description").forGetter(JukeboxSong::description), (App)Codecs.POSITIVE_FLOAT.fieldOf("length_in_seconds").forGetter(JukeboxSong::lengthInSeconds), (App)Codecs.rangedInt(0, 15).fieldOf("comparator_output").forGetter(JukeboxSong::comparatorOutput)).apply((Applicative)instance, JukeboxSong::new)); }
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
/*    */   public int getLengthInTicks() {
/* 50 */     return MathHelper.ceil(this.lengthInSeconds * 20.0F);
/*    */   }
/*    */   
/*    */   public boolean shouldStopPlaying(long ticksSinceSongStarted) {
/* 54 */     return (ticksSinceSongStarted >= (getLengthInTicks() + 20));
/*    */   }
/*    */   
/*    */   public static Optional<RegistryEntry<JukeboxSong>> getSongEntryFromStack(RegistryWrapper.WrapperLookup registries, ItemStack stack) {
/* 58 */     JukeboxPlayableComponent jukeboxPlayableComponent = (JukeboxPlayableComponent)stack.get(DataComponentTypes.JUKEBOX_PLAYABLE);
/* 59 */     return (jukeboxPlayableComponent != null) ? jukeboxPlayableComponent.song().resolveEntry(registries) : Optional.empty();
/*    */   }
/*    */   
/*    */   public JukeboxSong(RegistryEntry<SoundEvent> registryEntry, Text text, float f, int i) {
/*    */     this.soundEvent = registryEntry;
/*    */     this.description = text;
/*    */     this.lengthInSeconds = f;
/*    */     this.comparatorOutput = i;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/jukebox/JukeboxSong;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/jukebox/JukeboxSong;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/jukebox/JukeboxSong;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/jukebox/JukeboxSong;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/jukebox/JukeboxSong;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/jukebox/JukeboxSong;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> soundEvent() {
/*    */     return this.soundEvent;
/*    */   }
/*    */   
/*    */   public Text description() {
/*    */     return this.description;
/*    */   }
/*    */   
/*    */   public float lengthInSeconds() {
/*    */     return this.lengthInSeconds;
/*    */   }
/*    */   
/*    */   public int comparatorOutput() {
/*    */     return this.comparatorOutput;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\jukebox\JukeboxSong.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */