/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import net.minecraft.world.chunk.ChunkGenerationStep;
/*    */ import net.minecraft.world.chunk.ChunkGenerationSteps;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Contract;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChunkLevels {
/*    */   private static final int FULL = 33;
/*    */   private static final int BLOCK_TICKING = 32;
/*    */   private static final int ENTITY_TICKING = 31;
/*    */   private static final ChunkGenerationStep FULL_GENERATION_STEP = ChunkGenerationSteps.GENERATION.get(ChunkStatus.FULL);
/*    */   public static final int FULL_GENERATION_REQUIRED_LEVEL = FULL_GENERATION_STEP.accumulatedDependencies().getMaxLevel();
/*    */   public static final int INACCESSIBLE = 33 + FULL_GENERATION_REQUIRED_LEVEL;
/*    */   
/*    */   @Nullable
/*    */   public static ChunkStatus getStatus(int level) {
/* 19 */     return getStatusForAdditionalLevel(level - 33, null);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   @Contract("_,!null->!null;_,_->_")
/*    */   public static ChunkStatus getStatusForAdditionalLevel(int additionalLevel, @Nullable ChunkStatus emptyStatus) {
/* 25 */     if (additionalLevel > FULL_GENERATION_REQUIRED_LEVEL) {
/* 26 */       return emptyStatus;
/*    */     }
/* 28 */     return (additionalLevel <= 0) ? ChunkStatus.FULL : FULL_GENERATION_STEP.accumulatedDependencies().get(additionalLevel);
/*    */   }
/*    */ 
/*    */   
/*    */   public static ChunkStatus getStatusForAdditionalLevel(int level) {
/* 33 */     return getStatusForAdditionalLevel(level, ChunkStatus.EMPTY);
/*    */   }
/*    */   
/*    */   public static int getLevelFromStatus(ChunkStatus status) {
/* 37 */     return 33 + FULL_GENERATION_STEP.getAdditionalLevel(status);
/*    */   }
/*    */   
/*    */   public static ChunkLevelType getType(int level) {
/* 41 */     if (level <= 31)
/* 42 */       return ChunkLevelType.ENTITY_TICKING; 
/* 43 */     if (level <= 32) {
/* 44 */       return ChunkLevelType.BLOCK_TICKING;
/*    */     }
/* 46 */     return (level <= 33) ? ChunkLevelType.FULL : ChunkLevelType.INACCESSIBLE;
/*    */   }
/*    */ 
/*    */   
/*    */   public static int getLevelFromType(ChunkLevelType type) {
/* 51 */     switch (null.field_44853[type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: break; }  return 
/*    */ 
/*    */ 
/*    */       
/* 55 */       31;
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean shouldTickEntities(int level) {
/* 60 */     return (level <= 31);
/*    */   }
/*    */   
/*    */   public static boolean shouldTickBlocks(int level) {
/* 64 */     return (level <= 32);
/*    */   }
/*    */   
/*    */   public static boolean isAccessible(int level) {
/* 68 */     return (level <= INACCESSIBLE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkLevels.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */