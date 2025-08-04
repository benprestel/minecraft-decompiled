/*    */ package net.minecraft.test;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.TestBlock;
/*    */ import net.minecraft.block.entity.TestBlockEntity;
/*    */ import net.minecraft.block.enums.TestBlockMode;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BlockBasedTestInstance extends TestInstance {
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TestData.CODEC.forGetter(TestInstance::getData)).apply((Applicative)instance, BlockBasedTestInstance::new));
/*    */   }
/*    */   public static final MapCodec<BlockBasedTestInstance> CODEC;
/*    */   public BlockBasedTestInstance(TestData<RegistryEntry<TestEnvironmentDefinition>> testData) {
/* 24 */     super(testData);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start(TestContext context) {
/* 29 */     BlockPos blockPos = findStartBlockPos(context);
/* 30 */     TestBlockEntity testBlockEntity = context.<TestBlockEntity>getBlockEntity(blockPos, TestBlockEntity.class);
/* 31 */     testBlockEntity.trigger();
/* 32 */     context.forEachRemainingTick(() -> {
/*    */           List<BlockPos> list = findTestBlocks(testContext, TestBlockMode.ACCEPT);
/*    */           if (list.isEmpty()) {
/*    */             testContext.throwGameTestException((Text)Text.translatable("test_block.error.missing", new Object[] { TestBlockMode.ACCEPT.getName() }));
/*    */           }
/*    */           boolean bl = list.stream().map(()).anyMatch(TestBlockEntity::hasTriggered);
/*    */           if (bl) {
/*    */             testContext.complete();
/*    */           } else {
/*    */             handleTrigger(testContext, TestBlockMode.FAIL, ());
/*    */             handleTrigger(testContext, TestBlockMode.LOG, TestBlockEntity::trigger);
/*    */           } 
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   private void handleTrigger(TestContext context, TestBlockMode mode, Consumer<TestBlockEntity> callback) {
/* 49 */     List<BlockPos> list = findTestBlocks(context, mode); for (BlockPos blockPos : list) {
/* 50 */       TestBlockEntity testBlockEntity = context.<TestBlockEntity>getBlockEntity(blockPos, TestBlockEntity.class);
/* 51 */       if (testBlockEntity.hasTriggered()) {
/* 52 */         callback.accept(testBlockEntity);
/* 53 */         testBlockEntity.reset();
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   private BlockPos findStartBlockPos(TestContext context) {
/* 59 */     List<BlockPos> list = findTestBlocks(context, TestBlockMode.START);
/* 60 */     if (list.isEmpty()) {
/* 61 */       context.throwGameTestException((Text)Text.translatable("test_block.error.missing", new Object[] { TestBlockMode.START.getName() }));
/*    */     }
/*    */     
/* 64 */     if (list.size() != 1) {
/* 65 */       context.throwGameTestException((Text)Text.translatable("test_block.error.too_many", new Object[] { TestBlockMode.START.getName() }));
/*    */     }
/*    */     
/* 68 */     return (BlockPos)list.getFirst();
/*    */   }
/*    */   
/*    */   private List<BlockPos> findTestBlocks(TestContext context, TestBlockMode mode) {
/* 72 */     List<BlockPos> list = new ArrayList<>();
/* 73 */     context.forEachRelativePos(pos -> {
/*    */           BlockState blockState = testContext.getBlockState(pos);
/*    */           if (blockState.isOf(Blocks.TEST_BLOCK) && blockState.get((Property)TestBlock.MODE) == testBlockMode) {
/*    */             list.add(pos.toImmutable());
/*    */           }
/*    */         });
/* 79 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<BlockBasedTestInstance> getCodec() {
/* 84 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   protected MutableText getTypeDescription() {
/* 89 */     return Text.translatable("test_instance.type.block_based");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\BlockBasedTestInstance.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */