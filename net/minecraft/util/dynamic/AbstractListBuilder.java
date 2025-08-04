/*    */ package net.minecraft.util.dynamic;
/*    */ 
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import com.mojang.serialization.ListBuilder;
/*    */ import java.util.function.UnaryOperator;
/*    */ 
/*    */ abstract class AbstractListBuilder<T, B> implements ListBuilder<T> {
/*    */   private final DynamicOps<T> ops;
/*    */   protected DataResult<B> builder;
/*    */   
/*    */   protected AbstractListBuilder(DynamicOps<T> ops) {
/* 14 */     this.builder = DataResult.success(initBuilder(), Lifecycle.stable()); this.ops = ops;
/*    */   }
/*    */ 
/*    */   
/*    */   public DynamicOps<T> ops() {
/* 19 */     return this.ops;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ListBuilder<T> add(T value) {
/* 30 */     this.builder = this.builder.map(object2 -> add((B)object2, (T)object));
/* 31 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ListBuilder<T> add(DataResult<T> value) {
/* 36 */     this.builder = this.builder.apply2stable(this::add, value);
/* 37 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ListBuilder<T> withErrorsFrom(DataResult<?> result) {
/* 42 */     this.builder = this.builder.flatMap(object -> dataResult.map(()));
/* 43 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public ListBuilder<T> mapError(UnaryOperator<String> onError) {
/* 48 */     this.builder = this.builder.mapError(onError);
/* 49 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public DataResult<T> build(T prefix) {
/* 54 */     DataResult<T> dataResult = this.builder.flatMap(object2 -> build((B)object2, (T)object));
/* 55 */     this.builder = DataResult.success(initBuilder(), Lifecycle.stable());
/* 56 */     return dataResult;
/*    */   }
/*    */   
/*    */   protected abstract B initBuilder();
/*    */   
/*    */   protected abstract B add(B paramB, T paramT);
/*    */   
/*    */   protected abstract DataResult<T> build(B paramB, T paramT);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\dynamic\AbstractListBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */