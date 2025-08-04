/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class SpawnEntry
/*     */   extends Record
/*     */ {
/*     */   private final EntityType<?> type;
/*     */   private final int minGroupSize;
/*     */   private final int maxGroupSize;
/*     */   public static final MapCodec<SpawnEntry> CODEC;
/*     */   
/*     */   static {
/* 122 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.ENTITY_TYPE.getCodec().fieldOf("type").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("minCount").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("maxCount").forGetter(())).apply((Applicative)instance, SpawnEntry::new)).validate(spawnEntry -> (spawnEntry.minGroupSize > spawnEntry.maxGroupSize) ? DataResult.error(()) : DataResult.success(spawnEntry));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SpawnEntry(EntityType<?> type, int i, int minGroupSize) {
/* 131 */     type = (type.getSpawnGroup() == SpawnGroup.MISC) ? EntityType.PIG : type;
/* 132 */     this.type = type; this.minGroupSize = i; this.maxGroupSize = minGroupSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 138 */     return String.valueOf(EntityType.getId(this.type)) + "*(" + String.valueOf(EntityType.getId(this.type)) + "-" + this.minGroupSize + ")";
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public EntityType<?> type() {
/*     */     return this.type;
/*     */   }
/*     */   
/*     */   public int minGroupSize() {
/*     */     return this.minGroupSize;
/*     */   }
/*     */   
/*     */   public int maxGroupSize() {
/*     */     return this.maxGroupSize;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\SpawnSettings$SpawnEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */