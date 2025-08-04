/*    */ package net.minecraft.village;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class VillagerData extends Record {
/*    */   private final RegistryEntry<VillagerType> type;
/*    */   private final RegistryEntry<VillagerProfession> profession;
/* 19 */   private static final int[] LEVEL_BASE_EXPERIENCE = new int[] { 0, 10, 70, 150, 250 }; private final int level; public static final int MIN_LEVEL = 1; public static final int MAX_LEVEL = 5; public static final Codec<VillagerData> CODEC; public static final PacketCodec<RegistryByteBuf, VillagerData> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.registryEntry(RegistryKeys.VILLAGER_TYPE), VillagerData::type, PacketCodecs.registryEntry(RegistryKeys.VILLAGER_PROFESSION), VillagerData::profession, PacketCodecs.VAR_INT, VillagerData::level, VillagerData::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Registries.VILLAGER_TYPE.getEntryCodec().fieldOf("type").orElseGet(()).forGetter(()), (App)Registries.VILLAGER_PROFESSION.getEntryCodec().fieldOf("profession").orElseGet(()).forGetter(()), (App)Codec.INT.fieldOf("level").orElse(Integer.valueOf(1)).forGetter(())).apply((Applicative)instance, VillagerData::new)); }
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
/*    */   public VillagerData(RegistryEntry<VillagerType> registryEntry, RegistryEntry<VillagerProfession> registryEntry2, int level) {
/* 45 */     level = Math.max(1, level);
/* 46 */     this.type = registryEntry; this.profession = registryEntry2; this.level = level;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public VillagerData withType(RegistryEntry<VillagerType> type) {
/* 52 */     return new VillagerData(type, this.profession, this.level);
/*    */   }
/*    */   
/*    */   public VillagerData withType(RegistryEntryLookup.RegistryLookup registries, RegistryKey<VillagerType> typeKey) {
/* 56 */     return withType((RegistryEntry<VillagerType>)registries.getEntryOrThrow(typeKey));
/*    */   }
/*    */   
/*    */   public VillagerData withProfession(RegistryEntry<VillagerProfession> profession) {
/* 60 */     return new VillagerData(this.type, profession, this.level);
/*    */   }
/*    */   
/*    */   public VillagerData withProfession(RegistryEntryLookup.RegistryLookup registries, RegistryKey<VillagerProfession> professionKey) {
/* 64 */     return withProfession((RegistryEntry<VillagerProfession>)registries.getEntryOrThrow(professionKey));
/*    */   }
/*    */   
/*    */   public VillagerData withLevel(int level) {
/* 68 */     return new VillagerData(this.type, this.profession, level);
/*    */   }
/*    */   
/*    */   public static int getLowerLevelExperience(int level) {
/* 72 */     return canLevelUp(level) ? LEVEL_BASE_EXPERIENCE[level - 1] : 0;
/*    */   }
/*    */   
/*    */   public static int getUpperLevelExperience(int level) {
/* 76 */     return canLevelUp(level) ? LEVEL_BASE_EXPERIENCE[level] : 0;
/*    */   }
/*    */   
/*    */   public static boolean canLevelUp(int level) {
/* 80 */     return (level >= 1 && level < 5);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/village/VillagerData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/village/VillagerData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/village/VillagerData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/village/VillagerData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/village/VillagerData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/village/VillagerData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<VillagerType> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public RegistryEntry<VillagerProfession> profession() {
/*    */     return this.profession;
/*    */   }
/*    */   
/*    */   public int level() {
/*    */     return this.level;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */