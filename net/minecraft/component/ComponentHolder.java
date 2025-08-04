/*    */ package net.minecraft.component;
/*    */ 
/*    */ import java.util.stream.Stream;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ComponentHolder
/*    */   extends ComponentsAccess
/*    */ {
/*    */   @Nullable
/*    */   default <T> T get(ComponentType<? extends T> type) {
/* 24 */     return getComponents().get(type);
/*    */   }
/*    */   
/*    */   default <T> Stream<T> streamAll(Class<? extends T> valueClass) {
/* 28 */     return getComponents().stream().map(Component::value).filter(value -> class_.isAssignableFrom(value.getClass())).map(value -> value);
/*    */   }
/*    */ 
/*    */   
/*    */   default <T> T getOrDefault(ComponentType<? extends T> type, T fallback) {
/* 33 */     return getComponents().getOrDefault(type, fallback);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   default boolean contains(ComponentType<?> type) {
/* 42 */     return getComponents().contains(type);
/*    */   }
/*    */   
/*    */   ComponentMap getComponents();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */