/*    */ package net.minecraft.entity.data;
/*    */ public final class TrackedData<T> extends Record {
/*    */   private final int id;
/*    */   
/*  5 */   public boolean equals(Object o) { if (this == o)
/*  6 */       return true; 
/*  7 */     if (o == null || getClass() != o.getClass())
/*    */     {
/*    */ 
/*    */       
/* 11 */       return false; } 
/*    */     TrackedData<?> trackedData = (TrackedData)o;
/*    */     return (this.id == trackedData.id); }
/*    */   private final TrackedDataHandler<T> dataType; public TrackedData(int id, TrackedDataHandler<T> dataType) { this.id = id;
/*    */     this.dataType = dataType; } public int hashCode() {
/* 16 */     return this.id;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 20 */     return "<entity data: " + this.id + ">";
/*    */   }
/*    */   
/*    */   public int id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public TrackedDataHandler<T> dataType() {
/*    */     return this.dataType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\TrackedData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */