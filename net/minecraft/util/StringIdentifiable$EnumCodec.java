/*     */ package net.minecraft.util;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnumCodec<E extends Enum<E> & StringIdentifiable>
/*     */   extends StringIdentifiable.BasicCodec<E>
/*     */ {
/*     */   private final Function<String, E> idToIdentifiable;
/*     */   
/*     */   public EnumCodec(E[] values, Function<String, E> idToIdentifiable) {
/* 113 */     super(values, idToIdentifiable, enum_ -> ((Enum)enum_).ordinal());
/* 114 */     this.idToIdentifiable = idToIdentifiable;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public E byId(@Nullable String id) {
/* 119 */     return this.idToIdentifiable.apply(id);
/*     */   }
/*     */   
/*     */   public E byId(@Nullable String id, E fallback) {
/* 123 */     return (E)Objects.<Enum>requireNonNullElse((Enum)byId(id), (Enum)fallback);
/*     */   }
/*     */   
/*     */   public E byId(@Nullable String id, Supplier<? extends E> fallbackSupplier) {
/* 127 */     return (E)Objects.<Enum>requireNonNullElseGet((Enum)byId(id), fallbackSupplier);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\StringIdentifiable$EnumCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */