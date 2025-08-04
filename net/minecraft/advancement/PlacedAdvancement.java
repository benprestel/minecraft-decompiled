/*    */ package net.minecraft.advancement;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
/*    */ import java.util.Set;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PlacedAdvancement {
/*    */   private final AdvancementEntry advancementEntry;
/*    */   @Nullable
/*    */   private final PlacedAdvancement parent;
/*    */   private final Set<PlacedAdvancement> children;
/*    */   
/*    */   @VisibleForTesting
/*    */   public PlacedAdvancement(AdvancementEntry advancementEntry, @Nullable PlacedAdvancement parent) {
/* 16 */     this.children = (Set<PlacedAdvancement>)new ReferenceOpenHashSet(); this.advancementEntry = advancementEntry;
/* 17 */     this.parent = parent;
/*    */   }
/*    */   
/*    */   public Advancement getAdvancement() {
/* 21 */     return this.advancementEntry.value();
/*    */   }
/*    */   
/*    */   public AdvancementEntry getAdvancementEntry() {
/* 25 */     return this.advancementEntry;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public PlacedAdvancement getParent() {
/* 30 */     return this.parent;
/*    */   }
/*    */   
/*    */   public PlacedAdvancement getRoot() {
/* 34 */     return findRoot(this);
/*    */   }
/*    */   
/*    */   public static PlacedAdvancement findRoot(PlacedAdvancement advancement) {
/* 38 */     PlacedAdvancement placedAdvancement = advancement;
/*    */     
/*    */     while (true) {
/* 41 */       PlacedAdvancement placedAdvancement2 = placedAdvancement.getParent();
/* 42 */       if (placedAdvancement2 == null) {
/* 43 */         return placedAdvancement;
/*    */       }
/*    */       
/* 46 */       placedAdvancement = placedAdvancement2;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Iterable<PlacedAdvancement> getChildren() {
/* 51 */     return this.children;
/*    */   }
/*    */   
/*    */   @VisibleForTesting
/*    */   public void addChild(PlacedAdvancement advancement) {
/* 56 */     this.children.add(advancement);
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 60 */     if (this == o) return true;  if (o instanceof PlacedAdvancement) { PlacedAdvancement placedAdvancement = (PlacedAdvancement)o; if (this.advancementEntry.equals(placedAdvancement.advancementEntry)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 64 */     return this.advancementEntry.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 68 */     return this.advancementEntry.id().toString();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\PlacedAdvancement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */