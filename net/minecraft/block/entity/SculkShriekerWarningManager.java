/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ public class SculkShriekerWarningManager {
/*     */   static {
/*  20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.fieldOf("ticks_since_last_warning").orElse(Integer.valueOf(0)).forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("warning_level").orElse(Integer.valueOf(0)).forGetter(()), (App)Codecs.NON_NEGATIVE_INT.fieldOf("cooldown_ticks").orElse(Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, SculkShriekerWarningManager::new));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final Codec<SculkShriekerWarningManager> CODEC;
/*     */   
/*     */   public static final int MAX_WARNING_LEVEL = 4;
/*     */   
/*     */   private static final double WARN_RANGE = 16.0D;
/*     */   private static final int WARN_WARDEN_RANGE = 48;
/*     */   private static final int WARN_DECREASE_COOLDOWN = 12000;
/*     */   private static final int WARN_INCREASE_COOLDOWN = 200;
/*     */   private int ticksSinceLastWarning;
/*     */   private int warningLevel;
/*     */   private int cooldownTicks;
/*     */   
/*     */   public SculkShriekerWarningManager(int ticksSinceLastWarning, int warningLevel, int cooldownTicks) {
/*  37 */     this.ticksSinceLastWarning = ticksSinceLastWarning;
/*  38 */     this.warningLevel = warningLevel;
/*  39 */     this.cooldownTicks = cooldownTicks;
/*     */   }
/*     */   
/*     */   public SculkShriekerWarningManager() {
/*  43 */     this(0, 0, 0);
/*     */   }
/*     */   
/*     */   public void tick() {
/*  47 */     if (this.ticksSinceLastWarning >= 12000) {
/*  48 */       decreaseWarningLevel();
/*  49 */       this.ticksSinceLastWarning = 0;
/*     */     } else {
/*  51 */       this.ticksSinceLastWarning++;
/*     */     } 
/*     */     
/*  54 */     if (this.cooldownTicks > 0) {
/*  55 */       this.cooldownTicks--;
/*     */     }
/*     */   }
/*     */   
/*     */   public void reset() {
/*  60 */     this.ticksSinceLastWarning = 0;
/*  61 */     this.warningLevel = 0;
/*  62 */     this.cooldownTicks = 0;
/*     */   }
/*     */   
/*     */   public static OptionalInt warnNearbyPlayers(ServerWorld world, BlockPos pos, ServerPlayerEntity player) {
/*  66 */     if (isWardenNearby(world, pos)) {
/*  67 */       return OptionalInt.empty();
/*     */     }
/*  69 */     List<ServerPlayerEntity> list = getPlayersInRange(world, pos);
/*  70 */     if (!list.contains(player)) {
/*  71 */       list.add(player);
/*     */     }
/*     */ 
/*     */     
/*  75 */     if (list.stream().anyMatch(nearbyPlayer -> ((Boolean)nearbyPlayer.getSculkShriekerWarningManager().map(SculkShriekerWarningManager::isInCooldown).orElse(Boolean.valueOf(false))).booleanValue())) {
/*  76 */       return OptionalInt.empty();
/*     */     }
/*     */ 
/*     */     
/*  80 */     Optional<SculkShriekerWarningManager> optional = list.stream().flatMap(playerx -> playerx.getSculkShriekerWarningManager().stream()).max(Comparator.comparingInt(SculkShriekerWarningManager::getWarningLevel));
/*  81 */     if (optional.isPresent()) {
/*  82 */       SculkShriekerWarningManager sculkShriekerWarningManager = optional.get();
/*  83 */       sculkShriekerWarningManager.increaseWarningLevel();
/*  84 */       list.forEach(nearbyPlayer -> nearbyPlayer.getSculkShriekerWarningManager().ifPresent(()));
/*  85 */       return OptionalInt.of(sculkShriekerWarningManager.warningLevel);
/*     */     } 
/*  87 */     return OptionalInt.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isInCooldown() {
/*  94 */     return (this.cooldownTicks > 0);
/*     */   }
/*     */   
/*     */   private static boolean isWardenNearby(ServerWorld world, BlockPos pos) {
/*  98 */     Box box = Box.of(Vec3d.ofCenter((Vec3i)pos), 48.0D, 48.0D, 48.0D);
/*  99 */     return !world.getNonSpectatingEntities(WardenEntity.class, box).isEmpty();
/*     */   }
/*     */   
/*     */   private static List<ServerPlayerEntity> getPlayersInRange(ServerWorld world, BlockPos pos) {
/* 103 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos);
/* 104 */     return world.getPlayers(player -> (!player.isSpectator() && player.getPos().isInRange((Position)vec3d, 16.0D) && player.isAlive()));
/*     */   }
/*     */   
/*     */   private void increaseWarningLevel() {
/* 108 */     if (!isInCooldown()) {
/* 109 */       this.ticksSinceLastWarning = 0;
/* 110 */       this.cooldownTicks = 200;
/* 111 */       setWarningLevel(getWarningLevel() + 1);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void decreaseWarningLevel() {
/* 116 */     setWarningLevel(getWarningLevel() - 1);
/*     */   }
/*     */   
/*     */   public void setWarningLevel(int warningLevel) {
/* 120 */     this.warningLevel = MathHelper.clamp(warningLevel, 0, 4);
/*     */   }
/*     */   
/*     */   public int getWarningLevel() {
/* 124 */     return this.warningLevel;
/*     */   }
/*     */   
/*     */   private void copy(SculkShriekerWarningManager other) {
/* 128 */     this.warningLevel = other.warningLevel;
/* 129 */     this.cooldownTicks = other.cooldownTicks;
/* 130 */     this.ticksSinceLastWarning = other.ticksSinceLastWarning;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkShriekerWarningManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */