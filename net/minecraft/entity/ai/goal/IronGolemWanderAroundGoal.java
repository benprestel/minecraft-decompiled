/*     */ package net.minecraft.entity.ai.goal;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.entity.EntityLike;
/*     */ import net.minecraft.world.poi.PointOfInterest;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class IronGolemWanderAroundGoal extends WanderAroundGoal {
/*     */   private static final int CHUNK_RANGE = 2;
/*     */   private static final int ENTITY_COLLISION_RANGE = 32;
/*     */   
/*     */   public IronGolemWanderAroundGoal(PathAwareEntity pathAwareEntity, double d) {
/*  24 */     super(pathAwareEntity, d, 240, false);
/*     */   }
/*     */   private static final int HORIZONTAL_RANGE = 10; private static final int VERTICAL_RANGE = 7;
/*     */   @Nullable
/*     */   protected Vec3d getWanderTarget() {
/*     */     Vec3d vec3d;
/*  30 */     float f = (this.mob.getWorld()).random.nextFloat();
/*  31 */     if ((this.mob.getWorld()).random.nextFloat() < 0.3F) {
/*  32 */       return findRandomInRange();
/*     */     }
/*     */     
/*  35 */     if (f < 0.7F) {
/*  36 */       vec3d = findVillagerPos();
/*  37 */       if (vec3d == null) {
/*  38 */         vec3d = findRandomBlockPos();
/*     */       }
/*     */     } else {
/*  41 */       vec3d = findRandomBlockPos();
/*  42 */       if (vec3d == null) {
/*  43 */         vec3d = findVillagerPos();
/*     */       }
/*     */     } 
/*     */     
/*  47 */     return (vec3d == null) ? findRandomInRange() : vec3d;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Vec3d findRandomInRange() {
/*  53 */     return FuzzyTargeting.find(this.mob, 10, 7);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Vec3d findVillagerPos() {
/*  58 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/*  59 */     List<VillagerEntity> list = serverWorld.getEntitiesByType((TypeFilter)EntityType.VILLAGER, this.mob.getBoundingBox().expand(32.0D), this::canVillagerSummonGolem);
/*  60 */     if (list.isEmpty()) {
/*  61 */       return null;
/*     */     }
/*  63 */     VillagerEntity villagerEntity = list.get((this.mob.getWorld()).random.nextInt(list.size()));
/*  64 */     Vec3d vec3d = villagerEntity.getPos();
/*  65 */     return FuzzyTargeting.findTo(this.mob, 10, 7, vec3d);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Vec3d findRandomBlockPos() {
/*  71 */     ChunkSectionPos chunkSectionPos = findRandomChunkPos();
/*  72 */     if (chunkSectionPos == null) {
/*  73 */       return null;
/*     */     }
/*  75 */     BlockPos blockPos = findRandomPosInChunk(chunkSectionPos);
/*  76 */     return (blockPos == null) ? null : FuzzyTargeting.findTo(this.mob, 10, 7, Vec3d.ofBottomCenter((Vec3i)blockPos));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private ChunkSectionPos findRandomChunkPos() {
/*  82 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/*     */ 
/*     */     
/*  85 */     List<ChunkSectionPos> list = (List<ChunkSectionPos>)ChunkSectionPos.stream(ChunkSectionPos.from((EntityLike)this.mob), 2).filter(sectionPos -> (serverWorld.getOccupiedPointOfInterestDistance(sectionPos) == 0)).collect(Collectors.toList());
/*  86 */     return list.isEmpty() ? null : list.get(serverWorld.random.nextInt(list.size()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockPos findRandomPosInChunk(ChunkSectionPos pos) {
/*  91 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/*  92 */     PointOfInterestStorage pointOfInterestStorage = serverWorld.getPointOfInterestStorage();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     List<BlockPos> list = (List<BlockPos>)pointOfInterestStorage.getInCircle(registryEntry -> true, pos.getCenterPos(), 8, PointOfInterestStorage.OccupationStatus.IS_OCCUPIED).map(PointOfInterest::getPos).collect(Collectors.toList());
/*  98 */     return list.isEmpty() ? null : list.get(serverWorld.random.nextInt(list.size()));
/*     */   }
/*     */   
/*     */   private boolean canVillagerSummonGolem(VillagerEntity villager) {
/* 102 */     return villager.canSummonGolem(this.mob.getWorld().getTime());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\IronGolemWanderAroundGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */