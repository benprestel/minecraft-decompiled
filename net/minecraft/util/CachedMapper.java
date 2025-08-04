/*    */ package net.minecraft.util;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CachedMapper<K, V>
/*    */ {
/*    */   private final Function<K, V> mapper;
/*    */   @Nullable
/*    */   private K cachedInput;
/*    */   @Nullable
/*    */   private V cachedOutput;
/*    */   
/*    */   public CachedMapper(Function<K, V> mapper) {
/* 21 */     this.cachedInput = null; this.mapper = mapper;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public V map(K input) {
/* 28 */     if (this.cachedOutput == null || !Objects.equals(this.cachedInput, input)) {
/* 29 */       this.cachedOutput = this.mapper.apply(input);
/* 30 */       this.cachedInput = input;
/*    */     } 
/*    */     
/* 33 */     return this.cachedOutput;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\CachedMapper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */