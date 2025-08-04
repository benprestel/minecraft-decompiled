/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.google.common.base.Suppliers;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Deprecated
/*    */ public class Lazy<T>
/*    */ {
/*    */   private final Supplier<T> supplier;
/*    */   
/*    */   public Lazy(Supplier<T> delegate) {
/* 16 */     Objects.requireNonNull(delegate); this.supplier = (Supplier<T>)Suppliers.memoize(delegate::get);
/*    */   }
/*    */   
/*    */   public T get() {
/* 20 */     return this.supplier.get();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Lazy.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */