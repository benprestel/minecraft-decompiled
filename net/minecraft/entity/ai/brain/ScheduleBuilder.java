/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import java.util.stream.Collectors;
/*    */ 
/*    */ public class ScheduleBuilder {
/*    */   private final Schedule schedule;
/*    */   
/*    */   public ScheduleBuilder(Schedule schedule) {
/* 13 */     this.activities = Lists.newArrayList(); this.schedule = schedule;
/*    */   }
/*    */   private final List<ActivityEntry> activities;
/*    */   public ScheduleBuilder withActivity(int startTime, Activity activity) {
/* 17 */     this.activities.add(new ActivityEntry(startTime, activity));
/* 18 */     return this;
/*    */   }
/*    */   
/*    */   public Schedule build() {
/* 22 */     Objects.requireNonNull(this.schedule); ((Set)this.activities.stream().map(ActivityEntry::getActivity).collect(Collectors.toSet())).forEach(this.schedule::addActivity);
/* 23 */     this.activities.forEach(activity -> {
/*    */           Activity activity2 = activity.getActivity();
/*    */           this.schedule.getOtherRules(activity2).forEach(());
/*    */           this.schedule.getRule(activity2).add(activity.getStartTime(), 1.0F);
/*    */         });
/* 28 */     return this.schedule;
/*    */   }
/*    */   
/*    */   private static class ActivityEntry {
/*    */     private final int startTime;
/*    */     private final Activity activity;
/*    */     
/*    */     public ActivityEntry(int startTime, Activity activity) {
/* 36 */       this.startTime = startTime;
/* 37 */       this.activity = activity;
/*    */     }
/*    */     
/*    */     public int getStartTime() {
/* 41 */       return this.startTime;
/*    */     }
/*    */     
/*    */     public Activity getActivity() {
/* 45 */       return this.activity;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\ScheduleBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */