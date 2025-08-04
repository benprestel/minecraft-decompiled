/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface Profiler
/*     */ {
/*     */   public static final String ROOT_NAME = "root";
/*     */   
/*     */   void startTick();
/*     */   
/*     */   void endTick();
/*     */   
/*     */   void push(String paramString);
/*     */   
/*     */   void push(Supplier<String> paramSupplier);
/*     */   
/*     */   void pop();
/*     */   
/*     */   void swap(String paramString);
/*     */   
/*     */   void swap(Supplier<String> paramSupplier);
/*     */   
/*     */   default void addZoneText(String label) {}
/*     */   
/*     */   default void addZoneValue(long value) {}
/*     */   
/*     */   default void setZoneColor(int color) {}
/*     */   
/*     */   default ScopedProfiler scoped(String name) {
/*  32 */     push(name);
/*  33 */     return new ScopedProfiler(this);
/*     */   }
/*     */   
/*     */   default ScopedProfiler scoped(Supplier<String> nameSupplier) {
/*  37 */     push(nameSupplier);
/*  38 */     return new ScopedProfiler(this);
/*     */   }
/*     */   
/*     */   void markSampleType(SampleType paramSampleType);
/*     */   
/*     */   default void visit(String marker) {
/*  44 */     visit(marker, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void visit(String paramString, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void visit(Supplier<String> markerGetter) {
/*  58 */     visit(markerGetter, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void visit(Supplier<String> paramSupplier, int paramInt);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Profiler union(Profiler first, Profiler second) {
/*  75 */     if (first == DummyProfiler.INSTANCE) {
/*  76 */       return second;
/*     */     }
/*  78 */     return (second == DummyProfiler.INSTANCE) ? first : new UnionProfiler(first, second);
/*     */   }
/*     */   
/*     */   public static class UnionProfiler
/*     */     implements Profiler {
/*     */     private final Profiler first;
/*     */     private final Profiler second;
/*     */     
/*     */     public UnionProfiler(Profiler first, Profiler second) {
/*  87 */       this.first = first;
/*  88 */       this.second = second;
/*     */     }
/*     */ 
/*     */     
/*     */     public void startTick() {
/*  93 */       this.first.startTick();
/*  94 */       this.second.startTick();
/*     */     }
/*     */ 
/*     */     
/*     */     public void endTick() {
/*  99 */       this.first.endTick();
/* 100 */       this.second.endTick();
/*     */     }
/*     */ 
/*     */     
/*     */     public void push(String location) {
/* 105 */       this.first.push(location);
/* 106 */       this.second.push(location);
/*     */     }
/*     */ 
/*     */     
/*     */     public void push(Supplier<String> locationGetter) {
/* 111 */       this.first.push(locationGetter);
/* 112 */       this.second.push(locationGetter);
/*     */     }
/*     */ 
/*     */     
/*     */     public void markSampleType(SampleType type) {
/* 117 */       this.first.markSampleType(type);
/* 118 */       this.second.markSampleType(type);
/*     */     }
/*     */ 
/*     */     
/*     */     public void pop() {
/* 123 */       this.first.pop();
/* 124 */       this.second.pop();
/*     */     }
/*     */ 
/*     */     
/*     */     public void swap(String location) {
/* 129 */       this.first.swap(location);
/* 130 */       this.second.swap(location);
/*     */     }
/*     */ 
/*     */     
/*     */     public void swap(Supplier<String> locationGetter) {
/* 135 */       this.first.swap(locationGetter);
/* 136 */       this.second.swap(locationGetter);
/*     */     }
/*     */ 
/*     */     
/*     */     public void visit(String marker, int num) {
/* 141 */       this.first.visit(marker, num);
/* 142 */       this.second.visit(marker, num);
/*     */     }
/*     */ 
/*     */     
/*     */     public void visit(Supplier<String> markerGetter, int num) {
/* 147 */       this.first.visit(markerGetter, num);
/* 148 */       this.second.visit(markerGetter, num);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addZoneText(String label) {
/* 153 */       this.first.addZoneText(label);
/* 154 */       this.second.addZoneText(label);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addZoneValue(long value) {
/* 159 */       this.first.addZoneValue(value);
/* 160 */       this.second.addZoneValue(value);
/*     */     }
/*     */ 
/*     */     
/*     */     public void setZoneColor(int color) {
/* 165 */       this.first.setZoneColor(color);
/* 166 */       this.second.setZoneColor(color);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\Profiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */