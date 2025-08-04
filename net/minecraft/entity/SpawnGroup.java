/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.util.StringIdentifiable;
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
/*     */ public enum SpawnGroup
/*     */   implements StringIdentifiable
/*     */ {
/*     */   MONSTER("monster", 70, false, false, 128),
/*     */   CREATURE("creature", 10, true, true, 128),
/*     */   AMBIENT("ambient", 15, true, false, 128),
/*     */   AXOLOTLS("axolotls", 5, true, false, 128),
/*     */   UNDERGROUND_WATER_CREATURE("underground_water_creature", 5, true, false, 128),
/*     */   WATER_CREATURE("water_creature", 5, true, false, 128),
/*     */   WATER_AMBIENT("water_ambient", 20, true, false, 64),
/*     */   MISC("misc", -1, true, true, 128);
/*     */   public static final Codec<SpawnGroup> CODEC;
/*     */   private final int capacity;
/*     */   private final boolean peaceful;
/*     */   private final boolean rare;
/*     */   private final String name;
/*  38 */   private final int despawnStartRange = 32; SpawnGroup(String name, int spawnCap, boolean peaceful, boolean rare, int immediateDespawnRange) { this.name = name;
/*  39 */     this.capacity = spawnCap;
/*  40 */     this.peaceful = peaceful;
/*  41 */     this.rare = rare;
/*  42 */     this.immediateDespawnRange = immediateDespawnRange; }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final int immediateDespawnRange;
/*     */ 
/*     */   
/*     */   public String getName() {
/*  51 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  56 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCapacity() {
/*  64 */     return this.capacity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPeaceful() {
/*  74 */     return this.peaceful;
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
/*     */   public boolean isRare() {
/*  86 */     return this.rare;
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
/*     */   public int getImmediateDespawnRange() {
/* 100 */     return this.immediateDespawnRange;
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
/*     */   public int getDespawnStartRange() {
/* 114 */     return 32;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<SpawnGroup>)StringIdentifiable.createCodec(SpawnGroup::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\SpawnGroup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */