/*    */ package net.minecraft.component;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface ComponentsAccess {
/*    */   @Nullable
/*    */   <T> T get(ComponentType<? extends T> paramComponentType);
/*    */   
/*    */   default <T> T getOrDefault(ComponentType<? extends T> type, T fallback) {
/* 10 */     T object = get(type);
/* 11 */     return (object != null) ? object : fallback;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   default <T> Component<T> getTyped(ComponentType<T> type) {
/* 16 */     T object = get(type);
/* 17 */     return (object != null) ? new Component<>(type, object) : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\ComponentsAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */