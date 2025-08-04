/*    */ package net.minecraft.util.context;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import java.util.IdentityHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.NoSuchElementException;
/*    */ import org.jetbrains.annotations.Contract;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ContextParameterMap
/*    */ {
/*    */   private final Map<ContextParameter<?>, Object> map;
/*    */   
/*    */   ContextParameterMap(Map<ContextParameter<?>, Object> map) {
/* 15 */     this.map = map;
/*    */   }
/*    */   
/*    */   public boolean contains(ContextParameter<?> parameter) {
/* 19 */     return this.map.containsKey(parameter);
/*    */   }
/*    */   
/*    */   public <T> T getOrThrow(ContextParameter<T> parameter) {
/* 23 */     T object = (T)this.map.get(parameter);
/* 24 */     if (object == null) {
/* 25 */       throw new NoSuchElementException(parameter.getId().toString());
/*    */     }
/* 27 */     return object;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T> T getNullable(ContextParameter<T> parameter) {
/* 33 */     return (T)this.map.get(parameter);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   @Contract("_,!null->!null; _,_->_")
/*    */   public <T> T getOrDefault(ContextParameter<T> parameter, @Nullable T defaultValue) {
/* 39 */     return (T)this.map.getOrDefault(parameter, defaultValue);
/*    */   }
/*    */   
/*    */   public static class Builder {
/*    */     private final Map<ContextParameter<?>, Object> map = new IdentityHashMap<>();
/*    */     
/*    */     public <T> Builder add(ContextParameter<T> parameter, T value) {
/* 46 */       this.map.put(parameter, value);
/* 47 */       return this;
/*    */     }
/*    */     
/*    */     public <T> Builder addNullable(ContextParameter<T> parameter, @Nullable T value) {
/* 51 */       if (value == null) {
/* 52 */         this.map.remove(parameter);
/*    */       } else {
/* 54 */         this.map.put(parameter, value);
/*    */       } 
/*    */       
/* 57 */       return this;
/*    */     }
/*    */     
/*    */     public <T> T getOrThrow(ContextParameter<T> parameter) {
/* 61 */       T object = (T)this.map.get(parameter);
/* 62 */       if (object == null) {
/* 63 */         throw new NoSuchElementException(parameter.getId().toString());
/*    */       }
/* 65 */       return object;
/*    */     }
/*    */ 
/*    */     
/*    */     @Nullable
/*    */     public <T> T getNullable(ContextParameter<T> parameter) {
/* 71 */       return (T)this.map.get(parameter);
/*    */     }
/*    */     
/*    */     public ContextParameterMap build(ContextType type) {
/* 75 */       Sets.SetView setView1 = Sets.difference(this.map.keySet(), type.getAllowed());
/* 76 */       if (!setView1.isEmpty()) {
/* 77 */         throw new IllegalArgumentException("Parameters not allowed in this parameter set: " + String.valueOf(setView1));
/*    */       }
/* 79 */       Sets.SetView setView2 = Sets.difference(type.getRequired(), this.map.keySet());
/* 80 */       if (!setView2.isEmpty()) {
/* 81 */         throw new IllegalArgumentException("Missing required parameters: " + String.valueOf(setView2));
/*    */       }
/* 83 */       return new ContextParameterMap(this.map);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\context\ContextParameterMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */