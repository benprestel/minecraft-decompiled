/*    */ package net.minecraft.world.gen;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
/*    */ 
/*    */ public final class FlatLevelGeneratorPreset extends Record {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Item.ENTRY_CODEC.fieldOf("display").forGetter(()), (App)FlatChunkGeneratorConfig.CODEC.fieldOf("settings").forGetter(())).apply((Applicative)instance, FlatLevelGeneratorPreset::new));
/*    */   }
/*    */   private final RegistryEntry<Item> displayItem; private final FlatChunkGeneratorConfig settings;
/*    */   public static final Codec<FlatLevelGeneratorPreset> CODEC;
/* 17 */   public static final Codec<RegistryEntry<FlatLevelGeneratorPreset>> ENTRY_CODEC = (Codec<RegistryEntry<FlatLevelGeneratorPreset>>)RegistryElementCodec.of(RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, CODEC);
/*    */   
/*    */   public FlatLevelGeneratorPreset(RegistryEntry<Item> registryEntry, FlatChunkGeneratorConfig flatChunkGeneratorConfig) {
/*    */     this.displayItem = registryEntry;
/*    */     this.settings = flatChunkGeneratorConfig;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/gen/FlatLevelGeneratorPreset;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Item> displayItem() {
/*    */     return this.displayItem;
/*    */   }
/*    */   
/*    */   public FlatChunkGeneratorConfig settings() {
/*    */     return this.settings;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\FlatLevelGeneratorPreset.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */