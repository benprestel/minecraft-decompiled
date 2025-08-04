/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.WeakHashMap;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.profiler.Sampler;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class ExecutorSampling
/*    */ {
/*    */   public static final ExecutorSampling INSTANCE = new ExecutorSampling();
/* 16 */   private final WeakHashMap<SampleableExecutor, Void> activeExecutors = new WeakHashMap<>();
/*    */   
/*    */   public void add(SampleableExecutor executor) {
/* 19 */     this.activeExecutors.put(executor, null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Sampler> createSamplers() {
/* 27 */     Map<String, List<Sampler>> map = (Map<String, List<Sampler>>)this.activeExecutors.keySet().stream().flatMap(executor -> executor.createSamplers().stream()).collect(Collectors.groupingBy(Sampler::getName));
/* 28 */     return mergeSimilarSamplers(map);
/*    */   }
/*    */   
/*    */   private static List<Sampler> mergeSimilarSamplers(Map<String, List<Sampler>> samplers) {
/* 32 */     return (List<Sampler>)samplers.entrySet().stream().map(entry -> {
/*    */           String string = (String)entry.getKey();
/*    */           List<Sampler> list = (List<Sampler>)entry.getValue();
/*    */           return (list.size() > 1) ? new MergedSampler(string, list) : list.get(0);
/* 36 */         }).collect(Collectors.toList());
/*    */   }
/*    */   
/*    */   private static class MergedSampler extends Sampler {
/*    */     private final List<Sampler> delegates;
/*    */     
/*    */     MergedSampler(String id, List<Sampler> delegates) {
/* 43 */       super(id, ((Sampler)delegates.get(0)).getType(), () -> averageRetrievers(list), () -> start(list), combineDeviationCheckers(delegates));
/* 44 */       this.delegates = delegates;
/*    */     }
/*    */     
/*    */     private static Sampler.DeviationChecker combineDeviationCheckers(List<Sampler> delegates) {
/* 48 */       return value -> list.stream().anyMatch(());
/*    */     }
/*    */     
/*    */     private static void start(List<Sampler> samplers) {
/* 52 */       for (Sampler sampler : samplers) {
/* 53 */         sampler.start();
/*    */       }
/*    */     }
/*    */     
/*    */     private static double averageRetrievers(List<Sampler> samplers) {
/* 58 */       double d = 0.0D;
/*    */       
/* 60 */       for (Sampler sampler : samplers) {
/* 61 */         d += sampler.getRetriever().getAsDouble();
/*    */       }
/*    */       
/* 64 */       return d / samplers.size();
/*    */     }
/*    */ 
/*    */     
/*    */     public boolean equals(@Nullable Object object) {
/* 69 */       if (this == object)
/* 70 */         return true; 
/* 71 */       if (object == null || getClass() != object.getClass())
/* 72 */         return false; 
/* 73 */       if (!super.equals(object)) {
/* 74 */         return false;
/*    */       }
/* 76 */       MergedSampler mergedSampler = (MergedSampler)object;
/* 77 */       return this.delegates.equals(mergedSampler.delegates);
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public int hashCode() {
/* 83 */       return Objects.hash(new Object[] { Integer.valueOf(super.hashCode()), this.delegates });
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\ExecutorSampling.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */