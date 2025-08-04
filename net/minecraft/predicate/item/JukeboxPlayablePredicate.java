/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.jukebox.JukeboxSong;
/*    */ import net.minecraft.component.type.JukeboxPlayableComponent;
/*    */ import net.minecraft.predicate.component.ComponentSubPredicate;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class JukeboxPlayablePredicate extends Record implements ComponentSubPredicate<JukeboxPlayableComponent> {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.JUKEBOX_SONG).optionalFieldOf("song").forGetter(JukeboxPlayablePredicate::song)).apply((Applicative)instance, JukeboxPlayablePredicate::new));
/*    */   }
/*    */   private final Optional<RegistryEntryList<JukeboxSong>> song;
/*    */   public static final Codec<JukeboxPlayablePredicate> CODEC;
/*    */   
/*    */   public ComponentType<JukeboxPlayableComponent> getComponentType() {
/* 25 */     return DataComponentTypes.JUKEBOX_PLAYABLE;
/*    */   }
/*    */   
/*    */   public boolean test(JukeboxPlayableComponent jukeboxPlayableComponent) {
/* 29 */     if (this.song.isPresent()) {
/*    */ 
/*    */       
/* 32 */       boolean bl = false;
/*    */       
/* 34 */       for (RegistryEntry<JukeboxSong> registryEntry : this.song.get()) {
/* 35 */         Optional<RegistryKey<JukeboxSong>> optional = registryEntry.getKey();
/* 36 */         if (!optional.isEmpty() && optional.equals(jukeboxPlayableComponent.song().getKey())) {
/* 37 */           bl = true;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/* 42 */       return bl;
/*    */     } 
/*    */     return true;
/*    */   }
/*    */   public static JukeboxPlayablePredicate empty() {
/* 47 */     return new JukeboxPlayablePredicate(Optional.empty());
/*    */   }
/*    */   
/*    */   public JukeboxPlayablePredicate(Optional<RegistryEntryList<JukeboxSong>> optional) {
/*    */     this.song = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/JukeboxPlayablePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<RegistryEntryList<JukeboxSong>> song() {
/*    */     return this.song;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\JukeboxPlayablePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */