/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import java.util.function.Supplier;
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
/*     */ public class UnionProfiler
/*     */   implements Profiler
/*     */ {
/*     */   private final Profiler first;
/*     */   private final Profiler second;
/*     */   
/*     */   public UnionProfiler(Profiler first, Profiler second) {
/*  87 */     this.first = first;
/*  88 */     this.second = second;
/*     */   }
/*     */ 
/*     */   
/*     */   public void startTick() {
/*  93 */     this.first.startTick();
/*  94 */     this.second.startTick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void endTick() {
/*  99 */     this.first.endTick();
/* 100 */     this.second.endTick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void push(String location) {
/* 105 */     this.first.push(location);
/* 106 */     this.second.push(location);
/*     */   }
/*     */ 
/*     */   
/*     */   public void push(Supplier<String> locationGetter) {
/* 111 */     this.first.push(locationGetter);
/* 112 */     this.second.push(locationGetter);
/*     */   }
/*     */ 
/*     */   
/*     */   public void markSampleType(SampleType type) {
/* 117 */     this.first.markSampleType(type);
/* 118 */     this.second.markSampleType(type);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pop() {
/* 123 */     this.first.pop();
/* 124 */     this.second.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   public void swap(String location) {
/* 129 */     this.first.swap(location);
/* 130 */     this.second.swap(location);
/*     */   }
/*     */ 
/*     */   
/*     */   public void swap(Supplier<String> locationGetter) {
/* 135 */     this.first.swap(locationGetter);
/* 136 */     this.second.swap(locationGetter);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visit(String marker, int num) {
/* 141 */     this.first.visit(marker, num);
/* 142 */     this.second.visit(marker, num);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visit(Supplier<String> markerGetter, int num) {
/* 147 */     this.first.visit(markerGetter, num);
/* 148 */     this.second.visit(markerGetter, num);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addZoneText(String label) {
/* 153 */     this.first.addZoneText(label);
/* 154 */     this.second.addZoneText(label);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addZoneValue(long value) {
/* 159 */     this.first.addZoneValue(value);
/* 160 */     this.second.addZoneValue(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setZoneColor(int color) {
/* 165 */     this.first.setZoneColor(color);
/* 166 */     this.second.setZoneColor(color);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\Profiler$UnionProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */