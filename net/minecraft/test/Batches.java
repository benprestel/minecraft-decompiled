/*    */ package net.minecraft.test;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.google.common.collect.Streams;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ 
/*    */ public class Batches {
/*    */   static {
/* 17 */     DEFAULT_DECORATOR = ((instance, world) -> Stream.of(new GameTestState(instance, BlockRotation.NONE, world, TestAttemptConfig.once())));
/*    */   }
/*    */   
/*    */   private static final int BATCH_SIZE = 50;
/*    */   public static final Decorator DEFAULT_DECORATOR;
/*    */   
/*    */   public static List<GameTestBatch> batch(Collection<RegistryEntry.Reference<TestInstance>> instances, Decorator decorator, ServerWorld world) {
/* 24 */     Map<RegistryEntry<TestEnvironmentDefinition>, List<GameTestState>> map = (Map<RegistryEntry<TestEnvironmentDefinition>, List<GameTestState>>)instances.stream().flatMap(instance -> decorator.decorate(instance, serverWorld)).collect(Collectors.groupingBy(state -> state.getInstance().getEnvironment()));
/* 25 */     return map.entrySet().stream().flatMap(entry -> {
/*    */           RegistryEntry<TestEnvironmentDefinition> registryEntry = (RegistryEntry<TestEnvironmentDefinition>)entry.getKey();
/*    */           List<GameTestState> list = (List<GameTestState>)entry.getValue();
/*    */           return Streams.mapWithIndex(Lists.partition(list, 50).stream(), ());
/* 29 */         }).toList();
/*    */   }
/*    */   
/*    */   public static TestRunContext.Batcher defaultBatcher() {
/* 33 */     return batcher(50);
/*    */   }
/*    */   
/*    */   public static TestRunContext.Batcher batcher(int batchSize) {
/* 37 */     return states -> {
/*    */         Map<RegistryEntry<TestEnvironmentDefinition>, List<GameTestState>> map = (Map<RegistryEntry<TestEnvironmentDefinition>, List<GameTestState>>)states.stream().filter(Objects::nonNull).collect(Collectors.groupingBy(()));
/*    */         return map.entrySet().stream().flatMap(()).toList();
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static GameTestBatch create(Collection<GameTestState> states, RegistryEntry<TestEnvironmentDefinition> environment, int index) {
/* 50 */     return new GameTestBatch(index, states, environment);
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Decorator {
/*    */     Stream<GameTestState> decorate(RegistryEntry.Reference<TestInstance> param1Reference, ServerWorld param1ServerWorld);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\Batches.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */