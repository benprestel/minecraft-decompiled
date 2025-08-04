/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.function.BiPredicate;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DoubleBlockProperties
/*    */ {
/*    */   public static <S extends BlockEntity> PropertySource<S> toPropertySource(BlockEntityType<S> blockEntityType, Function<BlockState, Type> typeMapper, Function<BlockState, Direction> directionMapper, Property<Direction> facingProperty, BlockState state, WorldAccess world, BlockPos pos, BiPredicate<WorldAccess, BlockPos> fallbackTester) {
/* 23 */     BlockEntity blockEntity = blockEntityType.get((BlockView)world, pos);
/* 24 */     if (blockEntity == null)
/* 25 */       return PropertyRetriever::getFallback; 
/* 26 */     if (fallbackTester.test(world, pos)) {
/* 27 */       return PropertyRetriever::getFallback;
/*    */     }
/* 29 */     Type type = typeMapper.apply(state);
/* 30 */     boolean bl = (type == Type.SINGLE);
/* 31 */     boolean bl2 = (type == Type.FIRST);
/* 32 */     if (bl) {
/* 33 */       return new PropertySource.Single<>((S)blockEntity);
/*    */     }
/* 35 */     BlockPos blockPos = pos.offset(directionMapper.apply(state));
/* 36 */     BlockState blockState = world.getBlockState(blockPos);
/* 37 */     if (blockState.isOf(state.getBlock())) {
/* 38 */       Type type2 = typeMapper.apply(blockState);
/* 39 */       if (type2 != Type.SINGLE && type != type2 && blockState.get(facingProperty) == state.get(facingProperty)) {
/* 40 */         if (fallbackTester.test(world, blockPos)) {
/* 41 */           return PropertyRetriever::getFallback;
/*    */         }
/*    */         
/* 44 */         BlockEntity blockEntity1 = blockEntityType.get((BlockView)world, blockPos);
/* 45 */         if (blockEntity1 != null) {
/* 46 */           BlockEntity blockEntity2 = bl2 ? blockEntity : blockEntity1;
/* 47 */           BlockEntity blockEntity3 = bl2 ? blockEntity1 : blockEntity;
/* 48 */           return new PropertySource.Pair<>((S)blockEntity2, (S)blockEntity3);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     return new PropertySource.Single<>((S)blockEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   public static interface PropertyRetriever<S, T>
/*    */   {
/*    */     T getFromBoth(S param1S1, S param1S2);
/*    */ 
/*    */     
/*    */     T getFrom(S param1S);
/*    */     
/*    */     T getFallback();
/*    */   }
/*    */   
/*    */   public static final class Pair<S>
/*    */     implements PropertySource<S>
/*    */   {
/*    */     private final S first;
/*    */     private final S second;
/*    */     
/*    */     public Pair(S first, S second) {
/* 74 */       this.first = first;
/* 75 */       this.second = second;
/*    */     }
/*    */ 
/*    */     
/*    */     public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) {
/* 80 */       return propertyRetriever.getFromBoth(this.first, this.second);
/*    */     }
/*    */   }
/*    */   
/*    */   public static final class Single<S> implements PropertySource<S> {
/*    */     private final S single;
/*    */     
/*    */     public Single(S single) {
/* 88 */       this.single = single;
/*    */     }
/*    */     
/*    */     public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever)
/*    */     {
/* 93 */       return propertyRetriever.getFrom(this.single); } } public enum Type { SINGLE, FIRST, SECOND; } public static interface PropertySource<S> { <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> param1PropertyRetriever); public static final class Pair<S> implements PropertySource<S> { private final S first; private final S second; public Pair(S first, S second) { this.first = first; this.second = second; } public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) { return propertyRetriever.getFromBoth(this.first, this.second); } } public static final class Single<S> implements PropertySource<S> { public <T> T apply(DoubleBlockProperties.PropertyRetriever<? super S, T> propertyRetriever) { return propertyRetriever.getFrom(this.single); }
/*    */ 
/*    */       
/*    */       private final S single;
/*    */       
/*    */       public Single(S single) {
/*    */         this.single = single;
/*    */       } }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DoubleBlockProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */