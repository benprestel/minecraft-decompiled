/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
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
/*    */ public class Schedule
/*    */ {
/*    */   public static final int WORK_TIME = 2000;
/*    */   public static final int field_30693 = 7000;
/*    */   public static final Schedule EMPTY = register("empty").withActivity(0, Activity.IDLE).build();
/*    */   public static final Schedule SIMPLE = register("simple").withActivity(5000, Activity.WORK).withActivity(11000, Activity.REST).build();
/*    */   public static final Schedule VILLAGER_BABY = register("villager_baby").withActivity(10, Activity.IDLE).withActivity(3000, Activity.PLAY).withActivity(6000, Activity.IDLE).withActivity(10000, Activity.PLAY).withActivity(12000, Activity.REST).build();
/*    */   public static final Schedule VILLAGER_DEFAULT = register("villager_default").withActivity(10, Activity.IDLE).withActivity(2000, Activity.WORK).withActivity(9000, Activity.MEET).withActivity(11000, Activity.IDLE).withActivity(12000, Activity.REST).build();
/*    */   private final Map<Activity, ScheduleRule> scheduleRules = Maps.newHashMap();
/*    */   
/*    */   protected static ScheduleBuilder register(String id) {
/* 34 */     Schedule schedule = (Schedule)Registry.register(Registries.SCHEDULE, id, new Schedule());
/* 35 */     return new ScheduleBuilder(schedule);
/*    */   }
/*    */   
/*    */   protected void addActivity(Activity activity) {
/* 39 */     if (!this.scheduleRules.containsKey(activity)) {
/* 40 */       this.scheduleRules.put(activity, new ScheduleRule());
/*    */     }
/*    */   }
/*    */   
/*    */   protected ScheduleRule getRule(Activity activity) {
/* 45 */     return this.scheduleRules.get(activity);
/*    */   }
/*    */   
/*    */   protected List<ScheduleRule> getOtherRules(Activity activity) {
/* 49 */     return (List<ScheduleRule>)this.scheduleRules.entrySet().stream().filter(rule -> (rule.getKey() != activity)).map(Map.Entry::getValue).collect(Collectors.toList());
/*    */   }
/*    */   
/*    */   public Activity getActivityForTime(int time) {
/* 53 */     return this.scheduleRules.entrySet()
/*    */       
/* 55 */       .stream()
/* 56 */       .max(Comparator.comparingDouble(rule -> ((ScheduleRule)rule.getValue()).getPriority(i)))
/* 57 */       .map(Map.Entry::getKey)
/* 58 */       .orElse(Activity.IDLE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\Schedule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */