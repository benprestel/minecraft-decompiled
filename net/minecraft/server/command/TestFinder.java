/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import java.util.Collection;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.test.RuntimeTestInstances;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.test.TestInstanceBlockFinder;
/*     */ import net.minecraft.test.TestInstanceFinder;
/*     */ import net.minecraft.test.TestInstanceUtil;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ 
/*     */ public class TestFinder implements TestInstanceFinder, TestInstanceBlockFinder {
/*     */   static final TestInstanceFinder NOOP_TEST_FUNCTION_FINDER = Stream::empty;
/*     */   static final TestInstanceBlockFinder NOOP_TEST_INSTANCE_BLOCK_FINDER = Stream::empty;
/*     */   private final TestInstanceFinder instanceFinder;
/*     */   private final TestInstanceBlockFinder blockFinder;
/*     */   private final ServerCommandSource commandSource;
/*     */   
/*     */   public Stream<BlockPos> findTestPos() {
/*  27 */     return this.blockFinder.findTestPos();
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  31 */     return new Builder();
/*     */   }
/*     */   
/*     */   TestFinder(ServerCommandSource commandSource, TestInstanceFinder instanceFinder, TestInstanceBlockFinder blockFinder) {
/*  35 */     this.commandSource = commandSource;
/*  36 */     this.instanceFinder = instanceFinder;
/*  37 */     this.blockFinder = blockFinder;
/*     */   }
/*     */   
/*     */   public ServerCommandSource getCommandSource() {
/*  41 */     return this.commandSource;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*     */     private final UnaryOperator<Supplier<Stream<RegistryEntry.Reference<TestInstance>>>> testInstanceFinderMapper;
/*     */     
/*     */     private final UnaryOperator<Supplier<Stream<BlockPos>>> testInstanceBlockFinderMapper;
/*     */ 
/*     */     
/*     */     public Builder() {
/*  54 */       this.testInstanceFinderMapper = (finder -> finder);
/*  55 */       this.testInstanceBlockFinderMapper = (finder -> finder);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private Builder(UnaryOperator<Supplier<Stream<RegistryEntry.Reference<TestInstance>>>> testInstanceFinderMapper, UnaryOperator<Supplier<Stream<BlockPos>>> testInstanceBlockFinderMapper) {
/*  62 */       this.testInstanceFinderMapper = testInstanceFinderMapper;
/*  63 */       this.testInstanceBlockFinderMapper = testInstanceBlockFinderMapper;
/*     */     }
/*     */     
/*     */     public Builder repeat(int count) {
/*  67 */       return new Builder(repeating(count), repeating(count));
/*     */     }
/*     */     
/*     */     private static <Q> UnaryOperator<Supplier<Stream<Q>>> repeating(int count) {
/*  71 */       return supplier -> {
/*     */           List<Q> list = new LinkedList<>();
/*     */           List<Q> list2 = ((Stream<Q>)supplier.get()).toList();
/*     */           for (int j = 0; j < i; j++) {
/*     */             list.addAll(list2);
/*     */           }
/*     */           Objects.requireNonNull(list);
/*     */           return list::stream;
/*     */         };
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private TestFinder build(ServerCommandSource source, TestInstanceFinder instanceFinder, TestInstanceBlockFinder blockFinder) {
/*  86 */       Objects.requireNonNull(instanceFinder); Objects.requireNonNull(this.testInstanceFinderMapper.apply(instanceFinder::findTests));
/*  87 */       Objects.requireNonNull(blockFinder); Objects.requireNonNull(this.testInstanceBlockFinderMapper.apply(blockFinder::findTestPos)); return new TestFinder(source, (Supplier)this.testInstanceFinderMapper.apply(instanceFinder::findTests)::get, (Supplier)this.testInstanceBlockFinderMapper.apply(blockFinder::findTestPos)::get);
/*     */     }
/*     */ 
/*     */     
/*     */     public TestFinder surface(CommandContext<ServerCommandSource> context, int radius) {
/*  92 */       ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*  93 */       BlockPos blockPos = BlockPos.ofFloored((Position)serverCommandSource.getPosition());
/*     */       
/*  95 */       return build(serverCommandSource, TestFinder.NOOP_TEST_FUNCTION_FINDER, () -> TestInstanceUtil.findTestInstanceBlocks(blockPos, i, serverCommandSource.getWorld()));
/*     */     }
/*     */ 
/*     */     
/*     */     public TestFinder nearest(CommandContext<ServerCommandSource> context) {
/* 100 */       ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 101 */       BlockPos blockPos = BlockPos.ofFloored((Position)serverCommandSource.getPosition());
/*     */ 
/*     */ 
/*     */       
/* 105 */       return build(serverCommandSource, TestFinder.NOOP_TEST_FUNCTION_FINDER, () -> TestInstanceUtil.findNearestTestInstanceBlock(blockPos, 15, serverCommandSource.getWorld()).stream());
/*     */     }
/*     */ 
/*     */     
/*     */     public TestFinder allStructures(CommandContext<ServerCommandSource> context) {
/* 110 */       ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 111 */       BlockPos blockPos = BlockPos.ofFloored((Position)serverCommandSource.getPosition());
/*     */       
/* 113 */       return build(serverCommandSource, TestFinder.NOOP_TEST_FUNCTION_FINDER, () -> TestInstanceUtil.findTestInstanceBlocks(blockPos, 200, serverCommandSource.getWorld()));
/*     */     }
/*     */ 
/*     */     
/*     */     public TestFinder targeted(CommandContext<ServerCommandSource> context) {
/* 118 */       ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 123 */       return build(serverCommandSource, TestFinder.NOOP_TEST_FUNCTION_FINDER, () -> TestInstanceUtil.findTargetedTestInstanceBlock(BlockPos.ofFloored((Position)serverCommandSource.getPosition()), serverCommandSource.getPlayer().getCameraEntity(), serverCommandSource.getWorld()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public TestFinder failed(CommandContext<ServerCommandSource> context, boolean onlyRequired) {
/* 131 */       return build((ServerCommandSource)context.getSource(), () -> RuntimeTestInstances.stream().filter(()), TestFinder.NOOP_TEST_INSTANCE_BLOCK_FINDER);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public TestFinder selector(CommandContext<ServerCommandSource> context, Collection<RegistryEntry.Reference<TestInstance>> selected) {
/* 137 */       Objects.requireNonNull(selected); return build((ServerCommandSource)context.getSource(), selected::stream, TestFinder.NOOP_TEST_INSTANCE_BLOCK_FINDER);
/*     */     }
/*     */     
/*     */     public TestFinder failed(CommandContext<ServerCommandSource> context) {
/* 141 */       return failed(context, false); } } public Stream<RegistryEntry.Reference<TestInstance>> findTests() { return this.instanceFinder.findTests(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TestFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */