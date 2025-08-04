/*    */ package net.minecraft.world.gen.treedecorator;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.Comparator;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class TreeDecorator
/*    */ {
/*    */   public static final Codec<TreeDecorator> TYPE_CODEC = Registries.TREE_DECORATOR_TYPE.getCodec().dispatch(TreeDecorator::getType, TreeDecoratorType::getCodec);
/*    */   
/*    */   protected abstract TreeDecoratorType<?> getType();
/*    */   
/*    */   public abstract void generate(Generator paramGenerator);
/*    */   
/*    */   public static final class Generator
/*    */   {
/*    */     private final TestableWorld world;
/*    */     private final BiConsumer<BlockPos, BlockState> replacer;
/*    */     private final Random random;
/*    */     private final ObjectArrayList<BlockPos> logPositions;
/*    */     private final ObjectArrayList<BlockPos> leavesPositions;
/*    */     private final ObjectArrayList<BlockPos> rootPositions;
/*    */     
/*    */     public Generator(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, Set<BlockPos> logPositions, Set<BlockPos> leavesPositions, Set<BlockPos> rootPositions) {
/* 45 */       this.world = world;
/* 46 */       this.replacer = replacer;
/* 47 */       this.random = random;
/* 48 */       this.rootPositions = new ObjectArrayList(rootPositions);
/* 49 */       this.logPositions = new ObjectArrayList(logPositions);
/* 50 */       this.leavesPositions = new ObjectArrayList(leavesPositions);
/* 51 */       this.logPositions.sort(Comparator.comparingInt(Vec3i::getY));
/* 52 */       this.leavesPositions.sort(Comparator.comparingInt(Vec3i::getY));
/* 53 */       this.rootPositions.sort(Comparator.comparingInt(Vec3i::getY));
/*    */     }
/*    */     
/*    */     public void replaceWithVine(BlockPos pos, BooleanProperty faceProperty) {
/* 57 */       replace(pos, (BlockState)Blocks.VINE.getDefaultState().with((Property)faceProperty, Boolean.valueOf(true)));
/*    */     }
/*    */     
/*    */     public void replace(BlockPos pos, BlockState state) {
/* 61 */       this.replacer.accept(pos, state);
/*    */     }
/*    */     
/*    */     public boolean isAir(BlockPos pos) {
/* 65 */       return this.world.testBlockState(pos, AbstractBlock.AbstractBlockState::isAir);
/*    */     }
/*    */     
/*    */     public boolean matches(BlockPos pos, Predicate<BlockState> statePredicate) {
/* 69 */       return this.world.testBlockState(pos, statePredicate);
/*    */     }
/*    */     
/*    */     public TestableWorld getWorld() {
/* 73 */       return this.world;
/*    */     }
/*    */     
/*    */     public Random getRandom() {
/* 77 */       return this.random;
/*    */     }
/*    */     
/*    */     public ObjectArrayList<BlockPos> getLogPositions() {
/* 81 */       return this.logPositions;
/*    */     }
/*    */     
/*    */     public ObjectArrayList<BlockPos> getLeavesPositions() {
/* 85 */       return this.leavesPositions;
/*    */     }
/*    */     
/*    */     public ObjectArrayList<BlockPos> getRootPositions() {
/* 89 */       return this.rootPositions;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\treedecorator\TreeDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */