/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import com.mojang.jtracy.Plot;
/*     */ import com.mojang.jtracy.TracyClient;
/*     */ import com.mojang.jtracy.Zone;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TracyProfiler
/*     */   implements Profiler
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final StackWalker STACK_WALKER = StackWalker.getInstance(Set.of(StackWalker.Option.RETAIN_CLASS_REFERENCE), 5);
/*     */   private final List<Zone> zones = new ArrayList<>();
/*     */   private final Map<String, Marker> markers = new HashMap<>();
/*     */   private final String threadName = Thread.currentThread().getName();
/*     */   
/*     */   public void startTick() {}
/*     */   
/*     */   public void endTick() {
/*  32 */     for (Marker marker : this.markers.values()) {
/*  33 */       marker.setCount(0);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void push(String location) {
/*  39 */     String string = "";
/*  40 */     String string2 = "";
/*  41 */     int i = 0;
/*  42 */     if (SharedConstants.isDevelopment) {
/*     */       
/*  44 */       Optional<StackWalker.StackFrame> optional = STACK_WALKER.<Optional<StackWalker.StackFrame>>walk(stream -> stream.filter(()).findFirst());
/*     */       
/*  46 */       if (optional.isPresent()) {
/*  47 */         StackWalker.StackFrame stackFrame = optional.get();
/*  48 */         string = stackFrame.getMethodName();
/*  49 */         string2 = stackFrame.getFileName();
/*  50 */         i = stackFrame.getLineNumber();
/*     */       } 
/*     */     } 
/*     */     
/*  54 */     Zone zone = TracyClient.beginZone(location, string, string2, i);
/*  55 */     this.zones.add(zone);
/*     */   }
/*     */ 
/*     */   
/*     */   public void push(Supplier<String> locationGetter) {
/*  60 */     push(locationGetter.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public void pop() {
/*  65 */     if (this.zones.isEmpty()) {
/*  66 */       LOGGER.error("Tried to pop one too many times! Mismatched push() and pop()?"); return;
/*     */     } 
/*  68 */     Zone zone = (Zone)this.zones.removeLast();
/*  69 */     zone.close();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void swap(String location) {
/*  75 */     pop();
/*  76 */     push(location);
/*     */   }
/*     */ 
/*     */   
/*     */   public void swap(Supplier<String> locationGetter) {
/*  81 */     pop();
/*  82 */     push(locationGetter.get());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void markSampleType(SampleType type) {}
/*     */ 
/*     */   
/*     */   public void visit(String marker, int num) {
/*  91 */     ((Marker)this.markers.computeIfAbsent(marker, markerName -> new Marker(this.threadName + " " + this.threadName))).increment(num);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visit(Supplier<String> markerGetter, int num) {
/*  96 */     visit(markerGetter.get(), num);
/*     */   }
/*     */   
/*     */   private Zone getCurrentZone() {
/* 100 */     return (Zone)this.zones.getLast();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addZoneText(String label) {
/* 105 */     getCurrentZone().addText(label);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addZoneValue(long value) {
/* 110 */     getCurrentZone().addValue(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setZoneColor(int color) {
/* 115 */     getCurrentZone().setColor(color);
/*     */   }
/*     */   
/*     */   private static final class Marker {
/*     */     private final Plot plot;
/*     */     private int count;
/*     */     
/*     */     Marker(String name) {
/* 123 */       this.plot = TracyClient.createPlot(name);
/* 124 */       this.count = 0;
/*     */     }
/*     */     
/*     */     void setCount(int count) {
/* 128 */       this.count = count;
/* 129 */       this.plot.setValue(count);
/*     */     }
/*     */     
/*     */     void increment(int count) {
/* 133 */       setCount(this.count + count);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\TracyProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */