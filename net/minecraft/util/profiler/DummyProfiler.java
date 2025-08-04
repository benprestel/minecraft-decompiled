/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import java.util.Set;
/*    */ import java.util.function.Supplier;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DummyProfiler
/*    */   implements ReadableProfiler
/*    */ {
/*    */   public static final DummyProfiler INSTANCE = new DummyProfiler();
/*    */   
/*    */   public void startTick() {}
/*    */   
/*    */   public void endTick() {}
/*    */   
/*    */   public void push(String location) {}
/*    */   
/*    */   public void push(Supplier<String> locationGetter) {}
/*    */   
/*    */   public void markSampleType(SampleType type) {}
/*    */   
/*    */   public void pop() {}
/*    */   
/*    */   public void swap(String location) {}
/*    */   
/*    */   public void swap(Supplier<String> locationGetter) {}
/*    */   
/*    */   public ScopedProfiler scoped(String name) {
/* 49 */     return ScopedProfiler.DUMMY;
/*    */   }
/*    */ 
/*    */   
/*    */   public ScopedProfiler scoped(Supplier<String> nameSupplier) {
/* 54 */     return ScopedProfiler.DUMMY;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void visit(String marker, int num) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void visit(Supplier<String> markerGetter, int num) {}
/*    */ 
/*    */   
/*    */   public ProfileResult getResult() {
/* 67 */     return EmptyProfileResult.INSTANCE;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public ProfilerSystem.LocatedInfo getInfo(String name) {
/* 73 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<Pair<String, SampleType>> getSampleTargets() {
/* 78 */     return (Set<Pair<String, SampleType>>)ImmutableSet.of();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\DummyProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */