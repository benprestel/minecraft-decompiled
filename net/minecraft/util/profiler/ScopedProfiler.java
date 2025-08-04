/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ScopedProfiler implements AutoCloseable {
/*    */   public static final ScopedProfiler DUMMY = new ScopedProfiler(null);
/*    */   @Nullable
/*    */   private final Profiler wrapped;
/*    */   
/*    */   ScopedProfiler(@Nullable Profiler wrapped) {
/* 12 */     this.wrapped = wrapped;
/*    */   }
/*    */   
/*    */   public ScopedProfiler addLabel(String label) {
/* 16 */     if (this.wrapped != null) {
/* 17 */       this.wrapped.addZoneText(label);
/*    */     }
/*    */     
/* 20 */     return this;
/*    */   }
/*    */   
/*    */   public ScopedProfiler addLabel(Supplier<String> labelSupplier) {
/* 24 */     if (this.wrapped != null) {
/* 25 */       this.wrapped.addZoneText(labelSupplier.get());
/*    */     }
/*    */     
/* 28 */     return this;
/*    */   }
/*    */   
/*    */   public ScopedProfiler addValue(long value) {
/* 32 */     if (this.wrapped != null) {
/* 33 */       this.wrapped.addZoneValue(value);
/*    */     }
/*    */     
/* 36 */     return this;
/*    */   }
/*    */   
/*    */   public ScopedProfiler setColor(int color) {
/* 40 */     if (this.wrapped != null) {
/* 41 */       this.wrapped.setZoneColor(color);
/*    */     }
/*    */     
/* 44 */     return this;
/*    */   }
/*    */   
/*    */   public void close() {
/* 48 */     if (this.wrapped != null)
/* 49 */       this.wrapped.pop(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ScopedProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */