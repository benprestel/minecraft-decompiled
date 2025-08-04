/*    */ package net.minecraft.predicate.block;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BlockStatePredicate
/*    */   implements Predicate<BlockState> {
/*    */   public static final Predicate<BlockState> ANY = state -> true;
/*    */   private final StateManager<Block, BlockState> manager;
/*    */   private final Map<Property<?>, Predicate<Object>> propertyTests;
/*    */   
/*    */   private BlockStatePredicate(StateManager<Block, BlockState> manager) {
/* 19 */     this.propertyTests = Maps.newHashMap(); this.manager = manager;
/*    */   }
/*    */   
/*    */   public static BlockStatePredicate forBlock(Block block) {
/* 23 */     return new BlockStatePredicate(block.getStateManager());
/*    */   }
/*    */   
/*    */   public boolean test(@Nullable BlockState blockState) {
/* 27 */     if (blockState == null || !blockState.getBlock().equals(this.manager.getOwner()))
/*    */     {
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
/* 40 */       return false; }  if (this.propertyTests.isEmpty())
/*    */       return true;  for (Map.Entry<Property<?>, Predicate<Object>> entry : this.propertyTests.entrySet()) {
/*    */       if (!testProperty(blockState, (Property<Comparable>)entry.getKey(), entry.getValue()))
/*    */         return false; 
/*    */     } 
/* 45 */     return true; } protected <T extends Comparable<T>> boolean testProperty(BlockState blockState, Property<T> property, Predicate<Object> predicate) { Comparable comparable = blockState.get(property);
/* 46 */     return predicate.test(comparable); }
/*    */ 
/*    */   
/*    */   public <V extends Comparable<V>> BlockStatePredicate with(Property<V> property, Predicate<Object> predicate) {
/* 50 */     if (!this.manager.getProperties().contains(property)) {
/* 51 */       throw new IllegalArgumentException(String.valueOf(this.manager) + " cannot support property " + String.valueOf(this.manager));
/*    */     }
/* 53 */     this.propertyTests.put(property, predicate);
/* 54 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\block\BlockStatePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */