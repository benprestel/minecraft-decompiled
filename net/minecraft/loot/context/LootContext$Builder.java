/*     */ package net.minecraft.loot.context;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class Builder
/*     */ {
/*     */   private final LootWorldContext worldContext;
/*     */   @Nullable
/*     */   private Random random;
/*     */   
/*     */   public Builder(LootWorldContext worldContext) {
/*  97 */     this.worldContext = worldContext;
/*     */   }
/*     */   
/*     */   public Builder random(long seed) {
/* 101 */     if (seed != 0L) {
/* 102 */       this.random = Random.create(seed);
/*     */     }
/*     */     
/* 105 */     return this;
/*     */   }
/*     */   
/*     */   public Builder random(Random random) {
/* 109 */     this.random = random;
/* 110 */     return this;
/*     */   }
/*     */   
/*     */   public ServerWorld getWorld() {
/* 114 */     return this.worldContext.getWorld();
/*     */   }
/*     */   
/*     */   public LootContext build(Optional<Identifier> randomId) {
/* 118 */     ServerWorld serverWorld = getWorld();
/* 119 */     MinecraftServer minecraftServer = serverWorld.getServer();
/* 120 */     Objects.requireNonNull(serverWorld); Random random = Optional.<Random>ofNullable(this.random).or(() -> { Objects.requireNonNull(serverWorld); return optional.map(serverWorld::getOrCreateRandom); }).orElseGet(serverWorld::getRandom);
/* 121 */     return new LootContext(this.worldContext, random, (RegistryEntryLookup.RegistryLookup)minecraftServer.getReloadableRegistries().createRegistryLookup());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\context\LootContext$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */