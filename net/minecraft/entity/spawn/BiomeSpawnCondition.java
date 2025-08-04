/*    */ package net.minecraft.entity.spawn;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ 
/*    */ public final class BiomeSpawnCondition extends Record implements SpawnCondition {
/*    */   private final RegistryEntryList<Biome> requiredBiomes;
/*    */   
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BIOME).fieldOf("biomes").forGetter(BiomeSpawnCondition::requiredBiomes)).apply((Applicative)instance, BiomeSpawnCondition::new));
/*    */   }
/*    */   public static final MapCodec<BiomeSpawnCondition> CODEC;
/*    */   
/*    */   public boolean test(SpawnContext spawnContext) {
/* 17 */     return this.requiredBiomes.contains(spawnContext.biome());
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<BiomeSpawnCondition> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public BiomeSpawnCondition(RegistryEntryList<Biome> registryEntryList) {
/*    */     this.requiredBiomes = registryEntryList;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/spawn/BiomeSpawnCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/BiomeSpawnCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/spawn/BiomeSpawnCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/spawn/BiomeSpawnCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/spawn/BiomeSpawnCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/spawn/BiomeSpawnCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<Biome> requiredBiomes() {
/*    */     return this.requiredBiomes;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\spawn\BiomeSpawnCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */