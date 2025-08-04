/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class Activity {
/*    */   public static final Activity CORE = register("core");
/*    */   public static final Activity IDLE = register("idle");
/*    */   public static final Activity WORK = register("work");
/*    */   public static final Activity PLAY = register("play");
/*    */   public static final Activity REST = register("rest");
/*    */   public static final Activity MEET = register("meet");
/*    */   public static final Activity PANIC = register("panic");
/*    */   public static final Activity RAID = register("raid");
/*    */   public static final Activity PRE_RAID = register("pre_raid");
/*    */   public static final Activity HIDE = register("hide");
/*    */   public static final Activity FIGHT = register("fight");
/*    */   public static final Activity CELEBRATE = register("celebrate");
/*    */   public static final Activity ADMIRE_ITEM = register("admire_item");
/*    */   public static final Activity AVOID = register("avoid");
/*    */   public static final Activity RIDE = register("ride");
/*    */   public static final Activity PLAY_DEAD = register("play_dead");
/*    */   public static final Activity LONG_JUMP = register("long_jump");
/*    */   public static final Activity RAM = register("ram");
/*    */   public static final Activity TONGUE = register("tongue");
/*    */   public static final Activity SWIM = register("swim");
/*    */   public static final Activity LAY_SPAWN = register("lay_spawn");
/*    */   public static final Activity SNIFF = register("sniff");
/*    */   public static final Activity INVESTIGATE = register("investigate");
/*    */   public static final Activity ROAR = register("roar");
/*    */   public static final Activity EMERGE = register("emerge");
/*    */   public static final Activity DIG = register("dig");
/*    */   private final String id;
/*    */   private final int hashCode;
/*    */   
/*    */   public Activity(String id) {
/* 37 */     this.id = id;
/* 38 */     this.hashCode = id.hashCode();
/*    */   }
/*    */   
/*    */   public String getId() {
/* 42 */     return this.id;
/*    */   }
/*    */   
/*    */   private static Activity register(String id) {
/* 46 */     return (Activity)Registry.register(Registries.ACTIVITY, id, new Activity(id));
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 50 */     if (this == o)
/* 51 */       return true; 
/* 52 */     if (o == null || getClass() != o.getClass())
/*    */     {
/*    */ 
/*    */       
/* 56 */       return false; } 
/*    */     Activity activity = (Activity)o;
/*    */     return this.id.equals(activity.id);
/*    */   }
/*    */   public int hashCode() {
/* 61 */     return this.hashCode;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 65 */     return getId();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\Activity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */