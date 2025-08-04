/*    */ package net.minecraft.loot;
/*    */ 
/*    */ import java.util.function.UnaryOperator;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public interface ContainerComponentModifier<T> {
/*    */   ComponentType<T> getComponentType();
/*    */   
/*    */   T getDefault();
/*    */   
/*    */   T apply(T paramT, Stream<ItemStack> paramStream);
/*    */   
/*    */   Stream<ItemStack> stream(T paramT);
/*    */   
/*    */   default void apply(ItemStack stack, T component, Stream<ItemStack> contents) {
/* 18 */     T object = (T)stack.getOrDefault(getComponentType(), component);
/* 19 */     T object2 = apply(object, contents);
/* 20 */     stack.set(getComponentType(), object2);
/*    */   }
/*    */   
/*    */   default void apply(ItemStack stack, Stream<ItemStack> contents) {
/* 24 */     apply(stack, getDefault(), contents);
/*    */   }
/*    */   
/*    */   default void apply(ItemStack stack, UnaryOperator<ItemStack> contentsOperator) {
/* 28 */     T object = (T)stack.get(getComponentType());
/* 29 */     if (object != null) {
/* 30 */       UnaryOperator<ItemStack> unaryOperator = contentStack -> {
/*    */           if (contentStack.isEmpty()) {
/*    */             return contentStack;
/*    */           }
/*    */           
/*    */           ItemStack itemStack = unaryOperator.apply(contentStack);
/*    */           itemStack.capCount(itemStack.getMaxCount());
/*    */           return itemStack;
/*    */         };
/* 39 */       apply(stack, stream(object).map(unaryOperator));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\ContainerComponentModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */