/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*    */ import it.unimi.dsi.fastutil.ints.IntSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.profiler.Profiler;
/*    */ import net.minecraft.util.profiler.Profilers;
/*    */ 
/*    */ public class MobVisibilityCache {
/*    */   private final MobEntity owner;
/*    */   private final IntSet visibleEntities;
/*    */   private final IntSet invisibleEntities;
/*    */   
/*    */   public MobVisibilityCache(MobEntity owner) {
/* 15 */     this.visibleEntities = (IntSet)new IntOpenHashSet(); this.invisibleEntities = (IntSet)new IntOpenHashSet(); this.owner = owner;
/*    */   }
/*    */   
/*    */   public void clear() {
/* 19 */     this.visibleEntities.clear();
/* 20 */     this.invisibleEntities.clear();
/*    */   }
/*    */   
/*    */   public boolean canSee(Entity entity) {
/* 24 */     int i = entity.getId();
/* 25 */     if (this.visibleEntities.contains(i))
/* 26 */       return true; 
/* 27 */     if (this.invisibleEntities.contains(i)) {
/* 28 */       return false;
/*    */     }
/* 30 */     Profiler profiler = Profilers.get();
/* 31 */     profiler.push("hasLineOfSight");
/* 32 */     boolean bl = this.owner.canSee(entity);
/* 33 */     profiler.pop();
/* 34 */     if (bl) {
/* 35 */       this.visibleEntities.add(i);
/*    */     } else {
/* 37 */       this.invisibleEntities.add(i);
/*    */     } 
/*    */     
/* 40 */     return bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\MobVisibilityCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */