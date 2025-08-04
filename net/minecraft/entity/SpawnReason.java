/*    */ package net.minecraft.entity;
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
/*    */ public enum SpawnReason
/*    */ {
/*    */   NATURAL, CHUNK_GENERATION, SPAWNER, STRUCTURE, BREEDING, MOB_SUMMONED, JOCKEY, EVENT, CONVERSION, REINFORCEMENT, TRIGGERED, BUCKET, SPAWN_ITEM_USE, COMMAND, DISPENSER, PATROL, TRIAL_SPAWNER, LOAD, DIMENSION_TRAVEL;
/*    */   
/*    */   public static boolean isAnySpawner(SpawnReason reason) {
/* 25 */     return (reason == SPAWNER || reason == TRIAL_SPAWNER);
/*    */   }
/*    */   
/*    */   public static boolean isTrialSpawner(SpawnReason reason) {
/* 29 */     return (reason == TRIAL_SPAWNER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\SpawnReason.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */