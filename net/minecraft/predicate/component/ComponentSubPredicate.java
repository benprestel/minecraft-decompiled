/*    */ package net.minecraft.predicate.component;
/*    */ 
/*    */ import net.minecraft.component.ComponentType;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ 
/*    */ public interface ComponentSubPredicate<T>
/*    */   extends ComponentPredicate {
/*    */   default boolean test(ComponentsAccess components) {
/*  9 */     T object = (T)components.get(getComponentType());
/* 10 */     return (object != null && test(object));
/*    */   }
/*    */   
/*    */   ComponentType<T> getComponentType();
/*    */   
/*    */   boolean test(T paramT);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\component\ComponentSubPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */