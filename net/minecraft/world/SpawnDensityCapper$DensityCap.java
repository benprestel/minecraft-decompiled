/*    */ package net.minecraft.world;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*    */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*    */ import net.minecraft.entity.SpawnGroup;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class DensityCap
/*    */ {
/*    */   private final Object2IntMap<SpawnGroup> spawnGroupsToDensity = (Object2IntMap<SpawnGroup>)new Object2IntOpenHashMap((SpawnGroup.values()).length);
/*    */   
/*    */   public void increaseDensity(SpawnGroup spawnGroup) {
/* 54 */     this.spawnGroupsToDensity.computeInt(spawnGroup, (group, density) -> Integer.valueOf((density == null) ? 1 : (density.intValue() + 1)));
/*    */   }
/*    */   
/*    */   public boolean canSpawn(SpawnGroup spawnGroup) {
/* 58 */     return (this.spawnGroupsToDensity.getOrDefault(spawnGroup, 0) < spawnGroup.getCapacity());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\SpawnDensityCapper$DensityCap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */