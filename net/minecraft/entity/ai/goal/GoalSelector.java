/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
/*     */ import java.util.EnumMap;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GoalSelector
/*     */ {
/*     */   private static final PrioritizedGoal REPLACEABLE_GOAL = new PrioritizedGoal(2147483647, new Goal()
/*     */       {
/*     */         public boolean canStart() {
/*  29 */           return false;
/*     */         }
/*     */       })
/*     */     {
/*     */       public boolean isRunning() {
/*  34 */         return false;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   private final Map<Goal.Control, PrioritizedGoal> goalsByControl = new EnumMap<>(Goal.Control.class);
/*     */   
/*     */   private final Set<PrioritizedGoal> goals = (Set<PrioritizedGoal>)new ObjectLinkedOpenHashSet();
/*     */   
/*     */   private final EnumSet<Goal.Control> disabledControls = EnumSet.noneOf(Goal.Control.class);
/*     */   
/*     */   public void add(int priority, Goal goal) {
/*  46 */     this.goals.add(new PrioritizedGoal(priority, goal));
/*     */   }
/*     */   
/*     */   public void clear(Predicate<Goal> predicate) {
/*  50 */     this.goals.removeIf(goal -> predicate.test(goal.getGoal()));
/*     */   }
/*     */   
/*     */   public void remove(Goal goal) {
/*  54 */     for (PrioritizedGoal prioritizedGoal : this.goals) {
/*  55 */       if (prioritizedGoal.getGoal() == goal && prioritizedGoal.isRunning()) {
/*  56 */         prioritizedGoal.stop();
/*     */       }
/*     */     } 
/*     */     
/*  60 */     this.goals.removeIf(prioritizedGoal -> (prioritizedGoal.getGoal() == goal));
/*     */   }
/*     */   
/*     */   private static boolean usesAny(PrioritizedGoal goal, EnumSet<Goal.Control> controls) {
/*  64 */     for (Goal.Control control : goal.getControls()) {
/*  65 */       if (controls.contains(control)) {
/*  66 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  70 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean canReplaceAll(PrioritizedGoal goal, Map<Goal.Control, PrioritizedGoal> goalsByControl) {
/*  74 */     for (Goal.Control control : goal.getControls()) {
/*  75 */       if (!((PrioritizedGoal)goalsByControl.getOrDefault(control, REPLACEABLE_GOAL)).canBeReplacedBy(goal)) {
/*  76 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  80 */     return true;
/*     */   }
/*     */   
/*     */   public void tick() {
/*  84 */     Profiler profiler = Profilers.get();
/*  85 */     profiler.push("goalCleanup");
/*     */     
/*  87 */     for (PrioritizedGoal prioritizedGoal : this.goals) {
/*  88 */       if (prioritizedGoal.isRunning() && (usesAny(prioritizedGoal, this.disabledControls) || !prioritizedGoal.shouldContinue())) {
/*  89 */         prioritizedGoal.stop();
/*     */       }
/*     */     } 
/*     */     
/*  93 */     this.goalsByControl.entrySet().removeIf(entry -> !((PrioritizedGoal)entry.getValue()).isRunning());
/*  94 */     profiler.pop();
/*  95 */     profiler.push("goalUpdate");
/*     */     
/*  97 */     for (PrioritizedGoal prioritizedGoal : this.goals) {
/*  98 */       if (prioritizedGoal.isRunning() || usesAny(prioritizedGoal, this.disabledControls) || !canReplaceAll(prioritizedGoal, this.goalsByControl) || !prioritizedGoal.canStart()) {
/*     */         continue;
/*     */       }
/*     */       
/* 102 */       for (Goal.Control control : prioritizedGoal.getControls()) {
/* 103 */         PrioritizedGoal prioritizedGoal2 = this.goalsByControl.getOrDefault(control, REPLACEABLE_GOAL);
/* 104 */         prioritizedGoal2.stop();
/* 105 */         this.goalsByControl.put(control, prioritizedGoal);
/*     */       } 
/*     */       
/* 108 */       prioritizedGoal.start();
/*     */     } 
/*     */ 
/*     */     
/* 112 */     profiler.pop();
/* 113 */     tickGoals(true);
/*     */   }
/*     */   
/*     */   public void tickGoals(boolean tickAll) {
/* 117 */     Profiler profiler = Profilers.get();
/* 118 */     profiler.push("goalTick");
/*     */     
/* 120 */     for (PrioritizedGoal prioritizedGoal : this.goals) {
/* 121 */       if (prioritizedGoal.isRunning() && (tickAll || prioritizedGoal.shouldRunEveryTick())) {
/* 122 */         prioritizedGoal.tick();
/*     */       }
/*     */     } 
/*     */     
/* 126 */     profiler.pop();
/*     */   }
/*     */   
/*     */   public Set<PrioritizedGoal> getGoals() {
/* 130 */     return this.goals;
/*     */   }
/*     */   
/*     */   public void disableControl(Goal.Control control) {
/* 134 */     this.disabledControls.add(control);
/*     */   }
/*     */   
/*     */   public void enableControl(Goal.Control control) {
/* 138 */     this.disabledControls.remove(control);
/*     */   }
/*     */   
/*     */   public void setControlEnabled(Goal.Control control, boolean enabled) {
/* 142 */     if (enabled) {
/* 143 */       enableControl(control);
/*     */     } else {
/* 145 */       disableControl(control);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\GoalSelector.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */