/*     */ package net.minecraft.world.dimension;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function16;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalLong;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DimensionType
/*     */   extends Record
/*     */ {
/*     */   private final OptionalLong fixedTime;
/*     */   private final boolean hasSkyLight;
/*     */   private final boolean hasCeiling;
/*     */   private final boolean ultrawarm;
/*     */   private final boolean natural;
/*     */   private final double coordinateScale;
/*     */   private final boolean bedWorks;
/*     */   private final boolean respawnAnchorWorks;
/*     */   private final int minY;
/*     */   private final int height;
/*     */   private final int logicalHeight;
/*     */   private final TagKey<Block> infiniburn;
/*     */   private final Identifier effects;
/*     */   private final float ambientLight;
/*     */   private final Optional<Integer> cloudHeight;
/*     */   private final MonsterSettings monsterSettings;
/*  52 */   public static final int SIZE_BITS_Y = BlockPos.SIZE_BITS_Y; public static final int field_33411 = 16; public static final int MAX_HEIGHT = (1 << SIZE_BITS_Y) - 32; public static final int MAX_COLUMN_HEIGHT = (MAX_HEIGHT >> 1) - 1; public static final int MIN_HEIGHT = MAX_COLUMN_HEIGHT - MAX_HEIGHT + 1; public static final int field_35478 = MAX_COLUMN_HEIGHT << 4; public static final int field_35479 = MIN_HEIGHT << 4; public static final Codec<DimensionType> CODEC; public static final PacketCodec<RegistryByteBuf, RegistryEntry<DimensionType>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.DIMENSION_TYPE); public static final int field_31440 = 8; public static final float[] MOON_SIZES = new float[] { 1.0F, 0.75F, 0.5F, 0.25F, 0.0F, 0.25F, 0.5F, 0.75F }; public static final Codec<RegistryEntry<DimensionType>> REGISTRY_CODEC = (Codec<RegistryEntry<DimensionType>>)RegistryElementCodec.of(RegistryKeys.DIMENSION_TYPE, CODEC); static { CODEC = Codecs.exceptionCatching(RecordCodecBuilder.create(instance -> instance.group((App)Codecs.optionalLong(Codec.LONG.lenientOptionalFieldOf("fixed_time")).forGetter(DimensionType::fixedTime), (App)Codec.BOOL.fieldOf("has_skylight").forGetter(DimensionType::hasSkyLight), (App)Codec.BOOL.fieldOf("has_ceiling").forGetter(DimensionType::hasCeiling), (App)Codec.BOOL.fieldOf("ultrawarm").forGetter(DimensionType::ultrawarm), (App)Codec.BOOL.fieldOf("natural").forGetter(DimensionType::natural), (App)Codec.doubleRange(9.999999747378752E-6D, 3.0E7D).fieldOf("coordinate_scale").forGetter(DimensionType::coordinateScale), (App)Codec.BOOL.fieldOf("bed_works").forGetter(DimensionType::bedWorks), (App)Codec.BOOL.fieldOf("respawn_anchor_works").forGetter(DimensionType::respawnAnchorWorks), (App)Codec.intRange(MIN_HEIGHT, MAX_COLUMN_HEIGHT).fieldOf("min_y").forGetter(DimensionType::minY), (App)Codec.intRange(16, MAX_HEIGHT).fieldOf("height").forGetter(DimensionType::height), (App)Codec.intRange(0, MAX_HEIGHT).fieldOf("logical_height").forGetter(DimensionType::logicalHeight), (App)TagKey.codec(RegistryKeys.BLOCK).fieldOf("infiniburn").forGetter(DimensionType::infiniburn), (App)Identifier.CODEC.fieldOf("effects").orElse(DimensionTypes.OVERWORLD_ID).forGetter(DimensionType::effects), (App)Codec.FLOAT.fieldOf("ambient_light").forGetter(DimensionType::ambientLight), (App)Codec.intRange(MIN_HEIGHT, MAX_COLUMN_HEIGHT).optionalFieldOf("cloud_height").forGetter(DimensionType::cloudHeight), (App)MonsterSettings.CODEC.forGetter(DimensionType::monsterSettings)).apply((Applicative)instance, DimensionType::new))); }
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
/*     */   public DimensionType(OptionalLong fixedTime, boolean hasSkylight, boolean hasCeiling, boolean ultrawarm, boolean natural, double coordinateScale, boolean bedWorks, boolean piglinSafe, int minY, int height, int logicalHeight, TagKey<Block> infiniburn, Identifier effects, float ambientLight, Optional<Integer> cloudHeight, MonsterSettings monsterSettings) {
/*  96 */     if (height < 16)
/*  97 */       throw new IllegalStateException("height has to be at least 16"); 
/*  98 */     if (minY + height > MAX_COLUMN_HEIGHT + 1)
/*  99 */       throw new IllegalStateException("min_y + height cannot be higher than: " + MAX_COLUMN_HEIGHT + 1); 
/* 100 */     if (logicalHeight > height)
/* 101 */       throw new IllegalStateException("logical_height cannot be higher than height"); 
/* 102 */     if (height % 16 != 0)
/* 103 */       throw new IllegalStateException("height has to be multiple of 16"); 
/* 104 */     if (minY % 16 != 0) {
/* 105 */       throw new IllegalStateException("min_y has to be a multiple of 16");
/*     */     }
/* 107 */     this.fixedTime = fixedTime; this.hasSkyLight = hasSkylight; this.hasCeiling = hasCeiling; this.ultrawarm = ultrawarm; this.natural = natural; this.coordinateScale = coordinateScale; this.bedWorks = bedWorks; this.respawnAnchorWorks = piglinSafe; this.minY = minY; this.height = height; this.logicalHeight = logicalHeight; this.infiniburn = infiniburn; this.effects = effects; this.ambientLight = ambientLight; this.cloudHeight = cloudHeight; this.monsterSettings = monsterSettings;
/*     */   }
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
/*     */   public static double getCoordinateScaleFactor(DimensionType fromDimension, DimensionType toDimension) {
/* 127 */     double d = fromDimension.coordinateScale();
/* 128 */     double e = toDimension.coordinateScale();
/* 129 */     return d / e;
/*     */   }
/*     */   
/*     */   public static Path getSaveDirectory(RegistryKey<World> worldRef, Path worldDirectory) {
/* 133 */     if (worldRef == World.OVERWORLD)
/* 134 */       return worldDirectory; 
/* 135 */     if (worldRef == World.END) {
/* 136 */       return worldDirectory.resolve("DIM1");
/*     */     }
/* 138 */     if (worldRef == World.NETHER)
/* 139 */       return worldDirectory.resolve("DIM-1"); 
/* 140 */     return worldDirectory.resolve("dimensions").resolve(worldRef.getValue().getNamespace()).resolve(worldRef.getValue().getPath());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasFixedTime() {
/* 145 */     return this.fixedTime.isPresent();
/*     */   }
/*     */   
/*     */   public float getSkyAngle(long time) {
/* 149 */     double d = MathHelper.fractionalPart(this.fixedTime.orElse(time) / 24000.0D - 0.25D);
/* 150 */     double e = 0.5D - Math.cos(d * Math.PI) / 2.0D;
/* 151 */     return (float)(d * 2.0D + e) / 3.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMoonPhase(long time) {
/* 162 */     return (int)(time / 24000L % 8L + 8L) % 8;
/*     */   }
/*     */   
/*     */   public boolean piglinSafe() {
/* 166 */     return this.monsterSettings.piglinSafe();
/*     */   }
/*     */   
/*     */   public boolean hasRaids() {
/* 170 */     return this.monsterSettings.hasRaids();
/*     */   }
/*     */   
/*     */   public IntProvider monsterSpawnLightTest() {
/* 174 */     return this.monsterSettings.monsterSpawnLightTest();
/*     */   }
/*     */   public static final class MonsterSettings extends Record
/*     */   {
/*     */     private final boolean piglinSafe;
/*     */     private final boolean hasRaids;
/*     */     private final IntProvider monsterSpawnLightTest; private final int monsterSpawnBlockLightLimit; public static final MapCodec<MonsterSettings> CODEC; public MonsterSettings(boolean bl, boolean bl2, IntProvider intProvider, int i) { this.piglinSafe = bl;
/*     */       this.hasRaids = bl2;
/*     */       this.monsterSpawnLightTest = intProvider;
/*     */       this.monsterSpawnBlockLightLimit = i; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionType$MonsterSettings;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionType$MonsterSettings; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionType$MonsterSettings;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionType$MonsterSettings; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionType$MonsterSettings;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionType$MonsterSettings;
/* 183 */       //   0	8	1	object	Ljava/lang/Object; } public boolean piglinSafe() { return this.piglinSafe; } static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("piglin_safe").forGetter(MonsterSettings::piglinSafe), (App)Codec.BOOL.fieldOf("has_raids").forGetter(MonsterSettings::hasRaids), (App)IntProvider.createValidatingCodec(0, 15).fieldOf("monster_spawn_light_level").forGetter(MonsterSettings::monsterSpawnLightTest), (App)Codec.intRange(0, 15).fieldOf("monster_spawn_block_light_limit").forGetter(MonsterSettings::monsterSpawnBlockLightLimit)).apply((Applicative)instance, MonsterSettings::new)); } public boolean hasRaids() { return this.hasRaids; } public IntProvider monsterSpawnLightTest() {
/*     */       return this.monsterSpawnLightTest;
/*     */     } public int monsterSpawnBlockLightLimit() {
/*     */       return this.monsterSpawnBlockLightLimit;
/*     */     }
/*     */   } public int monsterSpawnBlockLightLimit() {
/* 189 */     return this.monsterSettings.monsterSpawnBlockLightLimit();
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionType;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionType;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionType;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionType;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionType;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionType;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public OptionalLong fixedTime() {
/*     */     return this.fixedTime;
/*     */   }
/*     */   
/*     */   public boolean hasSkyLight() {
/*     */     return this.hasSkyLight;
/*     */   }
/*     */   
/*     */   public boolean hasCeiling() {
/*     */     return this.hasCeiling;
/*     */   }
/*     */   
/*     */   public boolean ultrawarm() {
/*     */     return this.ultrawarm;
/*     */   }
/*     */   
/*     */   public boolean natural() {
/*     */     return this.natural;
/*     */   }
/*     */   
/*     */   public double coordinateScale() {
/*     */     return this.coordinateScale;
/*     */   }
/*     */   
/*     */   public boolean bedWorks() {
/*     */     return this.bedWorks;
/*     */   }
/*     */   
/*     */   public boolean respawnAnchorWorks() {
/*     */     return this.respawnAnchorWorks;
/*     */   }
/*     */   
/*     */   public int minY() {
/*     */     return this.minY;
/*     */   }
/*     */   
/*     */   public int height() {
/*     */     return this.height;
/*     */   }
/*     */   
/*     */   public int logicalHeight() {
/*     */     return this.logicalHeight;
/*     */   }
/*     */   
/*     */   public TagKey<Block> infiniburn() {
/*     */     return this.infiniburn;
/*     */   }
/*     */   
/*     */   public Identifier effects() {
/*     */     return this.effects;
/*     */   }
/*     */   
/*     */   public float ambientLight() {
/*     */     return this.ambientLight;
/*     */   }
/*     */   
/*     */   public Optional<Integer> cloudHeight() {
/*     */     return this.cloudHeight;
/*     */   }
/*     */   
/*     */   public MonsterSettings monsterSettings() {
/*     */     return this.monsterSettings;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\DimensionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */