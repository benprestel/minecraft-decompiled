/*    */ package net.minecraft.block.spawner;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.EquipmentTable;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class MobSpawnerEntry extends Record {
/*    */   private final NbtCompound entity;
/*    */   private final Optional<CustomSpawnRules> customSpawnRules;
/*    */   private final Optional<EquipmentTable> equipment;
/*    */   public static final String ENTITY_KEY = "entity";
/*    */   public static final Codec<MobSpawnerEntry> CODEC;
/* 20 */   public static final Codec<Pool<MobSpawnerEntry>> DATA_POOL_CODEC = Pool.createCodec(CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NbtCompound.CODEC.fieldOf("entity").forGetter(()), (App)CustomSpawnRules.CODEC.optionalFieldOf("custom_spawn_rules").forGetter(()), (App)EquipmentTable.CODEC.optionalFieldOf("equipment").forGetter(())).apply((Applicative)instance, MobSpawnerEntry::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MobSpawnerEntry() {
/* 30 */     this(new NbtCompound(), Optional.empty(), Optional.empty());
/*    */   }
/*    */   
/*    */   public MobSpawnerEntry(NbtCompound nbtCompound, Optional<CustomSpawnRules> optional, Optional<EquipmentTable> optional2) {
/* 34 */     Optional<Identifier> optional3 = nbtCompound.get("id", Identifier.CODEC);
/* 35 */     if (optional3.isPresent()) {
/* 36 */       nbtCompound.put("id", Identifier.CODEC, optional3.get());
/*    */     } else {
/* 38 */       nbtCompound.remove("id");
/*    */     } 
/*    */     
/* 41 */     this.entity = nbtCompound; this.customSpawnRules = optional; this.equipment = optional2;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public NbtCompound getNbt() {
/* 47 */     return this.entity;
/*    */   } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/MobSpawnerEntry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry; } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/MobSpawnerEntry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry;
/*    */   } public Optional<CustomSpawnRules> getCustomSpawnRules() {
/* 51 */     return this.customSpawnRules;
/*    */   } public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/MobSpawnerEntry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   } public Optional<EquipmentTable> getEquipment() {
/* 55 */     return this.equipment; } public NbtCompound entity() {
/*    */     return this.entity;
/*    */   } public Optional<CustomSpawnRules> customSpawnRules() {
/*    */     return this.customSpawnRules;
/*    */   } public Optional<EquipmentTable> equipment() {
/*    */     return this.equipment;
/* 61 */   } public static final class CustomSpawnRules extends Record { private final Range<Integer> blockLightLimit; private final Range<Integer> skyLightLimit; private static final Range<Integer> DEFAULT = new Range(Integer.valueOf(0), Integer.valueOf(15)); public static final Codec<CustomSpawnRules> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)createLightLimitCodec("block_light_limit").forGetter(()), (App)createLightLimitCodec("sky_light_limit").forGetter(())).apply((Applicative)instance, CustomSpawnRules::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     private static DataResult<Range<Integer>> validate(Range<Integer> provider) {
/* 69 */       return !DEFAULT.contains(provider) ? DataResult.error(() -> "Light values must be withing range " + String.valueOf(DEFAULT)) : DataResult.success(provider);
/*    */     }
/*    */     
/*    */     private static MapCodec<Range<Integer>> createLightLimitCodec(String name) {
/* 73 */       return Range.CODEC.lenientOptionalFieldOf(name, DEFAULT).validate(CustomSpawnRules::validate);
/*    */     }
/*    */     
/*    */     public boolean canSpawn(BlockPos pos, ServerWorld world) {
/* 77 */       return (this.blockLightLimit.contains(Integer.valueOf(world.getLightLevel(LightType.BLOCK, pos))) && this.skyLightLimit.contains(Integer.valueOf(world.getLightLevel(LightType.SKY, pos))));
/*    */     }
/*    */     
/*    */     public CustomSpawnRules(Range<Integer> range, Range<Integer> range2) {
/*    */       this.blockLightLimit = range;
/*    */       this.skyLightLimit = range2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object o) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/block/spawner/MobSpawnerEntry$CustomSpawnRules;
/*    */       //   0	8	1	o	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Range<Integer> blockLightLimit() {
/*    */       return this.blockLightLimit;
/*    */     }
/*    */     
/*    */     public Range<Integer> skyLightLimit() {
/*    */       return this.skyLightLimit;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\spawner\MobSpawnerEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */