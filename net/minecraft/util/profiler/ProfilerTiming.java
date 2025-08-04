/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ public final class ProfilerTiming implements Comparable<ProfilerTiming> {
/*    */   public final double parentSectionUsagePercentage;
/*    */   public final double totalUsagePercentage;
/*    */   public final long visitCount;
/*    */   public final String name;
/*    */   
/*    */   public ProfilerTiming(String name, double parentUsagePercentage, double totalUsagePercentage, long visitCount) {
/* 10 */     this.name = name;
/* 11 */     this.parentSectionUsagePercentage = parentUsagePercentage;
/* 12 */     this.totalUsagePercentage = totalUsagePercentage;
/* 13 */     this.visitCount = visitCount;
/*    */   }
/*    */   
/*    */   public int compareTo(ProfilerTiming profilerTiming) {
/* 17 */     if (profilerTiming.parentSectionUsagePercentage < this.parentSectionUsagePercentage) {
/* 18 */       return -1;
/*    */     }
/* 20 */     return (profilerTiming.parentSectionUsagePercentage > this.parentSectionUsagePercentage) ? 1 : profilerTiming.name.compareTo(this.name);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColor() {
/* 25 */     return (this.name.hashCode() & 0xAAAAAA) + -12303292;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ProfilerTiming.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */