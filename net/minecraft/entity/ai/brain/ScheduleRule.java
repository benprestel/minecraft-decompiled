/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.google.common.collect.Lists;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap;
/*    */ import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ScheduleRule {
/*    */   private final List<ScheduleRuleEntry> entries = Lists.newArrayList();
/*    */   private int prioritizedEntryIndex;
/*    */   
/*    */   public ImmutableList<ScheduleRuleEntry> getEntries() {
/* 15 */     return ImmutableList.copyOf(this.entries);
/*    */   }
/*    */   
/*    */   public ScheduleRule add(int startTime, float priority) {
/* 19 */     this.entries.add(new ScheduleRuleEntry(startTime, priority));
/* 20 */     sort();
/* 21 */     return this;
/*    */   }
/*    */   
/*    */   public ScheduleRule add(Collection<ScheduleRuleEntry> entries) {
/* 25 */     this.entries.addAll(entries);
/* 26 */     sort();
/* 27 */     return this;
/*    */   }
/*    */   
/*    */   private void sort() {
/* 31 */     Int2ObjectAVLTreeMap int2ObjectAVLTreeMap = new Int2ObjectAVLTreeMap();
/* 32 */     this.entries.forEach(scheduleRuleEntry -> entry.put(scheduleRuleEntry.getStartTime(), scheduleRuleEntry));
/* 33 */     this.entries.clear();
/* 34 */     this.entries.addAll((Collection<? extends ScheduleRuleEntry>)int2ObjectAVLTreeMap.values());
/* 35 */     this.prioritizedEntryIndex = 0;
/*    */   }
/*    */   
/*    */   public float getPriority(int time) {
/* 39 */     if (this.entries.size() <= 0) {
/* 40 */       return 0.0F;
/*    */     }
/* 42 */     ScheduleRuleEntry scheduleRuleEntry = this.entries.get(this.prioritizedEntryIndex);
/* 43 */     ScheduleRuleEntry scheduleRuleEntry2 = this.entries.get(this.entries.size() - 1);
/* 44 */     boolean bl = (time < scheduleRuleEntry.getStartTime());
/* 45 */     int i = bl ? 0 : this.prioritizedEntryIndex;
/* 46 */     float f = bl ? scheduleRuleEntry2.getPriority() : scheduleRuleEntry.getPriority();
/*    */     
/* 48 */     for (int j = i; j < this.entries.size(); j++) {
/* 49 */       ScheduleRuleEntry scheduleRuleEntry3 = this.entries.get(j);
/* 50 */       if (scheduleRuleEntry3.getStartTime() > time) {
/*    */         break;
/*    */       }
/*    */       
/* 54 */       this.prioritizedEntryIndex = j;
/* 55 */       f = scheduleRuleEntry3.getPriority();
/*    */     } 
/*    */     
/* 58 */     return f;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\ScheduleRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */