/*    */ package net.minecraft.world;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.DataFixTypes;
/*    */ 
/*    */ public final class PersistentStateType<T extends PersistentState> extends Record {
/*    */   private final String id;
/*    */   private final Function<PersistentState.Context, T> constructor;
/*    */   
/*    */   public PersistentStateType(String id, Supplier<T> constructor, Codec<T> codec, DataFixTypes dataFixType) {
/* 12 */     this(id, context -> (PersistentState)supplier.get(), context -> codec, dataFixType);
/*    */   }
/*    */   private final Function<PersistentState.Context, Codec<T>> codec; private final DataFixTypes dataFixType;
/*    */   public boolean equals(Object o) {
/* 16 */     if (o instanceof PersistentStateType) { PersistentStateType<?> persistentStateType = (PersistentStateType)o; if (this.id.equals(persistentStateType.id)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 20 */     return this.id.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 24 */     return "SavedDataType[" + this.id + "]";
/*    */   }
/*    */   
/*    */   public PersistentStateType(String string, Function<PersistentState.Context, T> function, Function<PersistentState.Context, Codec<T>> function2, DataFixTypes dataFixTypes) {
/*    */     this.id = string;
/*    */     this.constructor = function;
/*    */     this.codec = function2;
/*    */     this.dataFixType = dataFixTypes;
/*    */   }
/*    */   
/*    */   public String id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Function<PersistentState.Context, T> constructor() {
/*    */     return this.constructor;
/*    */   }
/*    */   
/*    */   public Function<PersistentState.Context, Codec<T>> codec() {
/*    */     return this.codec;
/*    */   }
/*    */   
/*    */   public DataFixTypes dataFixType() {
/*    */     return this.dataFixType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\PersistentStateType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */