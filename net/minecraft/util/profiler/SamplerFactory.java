/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*    */ import java.util.Set;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.util.TimeHelper;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SamplerFactory
/*    */ {
/*    */   private final Set<String> sampledFullPaths = (Set<String>)new ObjectOpenHashSet();
/*    */   
/*    */   public Set<Sampler> createSamplers(Supplier<ReadableProfiler> profilerSupplier) {
/* 18 */     Set<Sampler> set = (Set<Sampler>)((ReadableProfiler)profilerSupplier.get()).getSampleTargets().stream().filter(target -> !this.sampledFullPaths.contains(target.getLeft())).map(target -> createSampler(supplier, (String)target.getLeft(), (SampleType)target.getRight())).collect(Collectors.toSet());
/*    */     
/* 20 */     for (Sampler sampler : set) {
/* 21 */       this.sampledFullPaths.add(sampler.getName());
/*    */     }
/*    */     
/* 24 */     return set;
/*    */   }
/*    */   
/*    */   private static Sampler createSampler(Supplier<ReadableProfiler> profilerSupplier, String id, SampleType type) {
/* 28 */     return Sampler.create(id, type, () -> {
/*    */           ProfilerSystem.LocatedInfo locatedInfo = ((ReadableProfiler)supplier.get()).getInfo(string);
/*    */           return (locatedInfo == null) ? 0.0D : (locatedInfo.getMaxTime() / TimeHelper.MILLI_IN_NANOS);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\SamplerFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */