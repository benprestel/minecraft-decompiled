/*     */ package net.minecraft.datafixer;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.RewriteResult;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.View;
/*     */ import com.mojang.datafixers.functions.PointFreeRule;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.BitSet;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ public class FixUtil {
/*     */   public static Dynamic<?> fixBlockPos(Dynamic<?> dynamic) {
/*  27 */     Optional<Number> optional = dynamic.get("X").asNumber().result();
/*  28 */     Optional<Number> optional2 = dynamic.get("Y").asNumber().result();
/*  29 */     Optional<Number> optional3 = dynamic.get("Z").asNumber().result();
/*  30 */     if (optional.isEmpty() || optional2.isEmpty() || optional3.isEmpty())
/*     */     {
/*  32 */       return dynamic; } 
/*     */     return createBlockPos(dynamic, ((Number)optional.get()).intValue(), ((Number)optional2.get()).intValue(), ((Number)optional3.get()).intValue());
/*     */   }
/*     */   public static Dynamic<?> consolidateBlockPos(Dynamic<?> dynamic, String xKey, String yKey, String zKey, String newPosKey) {
/*  36 */     Optional<Number> optional = dynamic.get(xKey).asNumber().result();
/*  37 */     Optional<Number> optional2 = dynamic.get(yKey).asNumber().result();
/*  38 */     Optional<Number> optional3 = dynamic.get(zKey).asNumber().result();
/*  39 */     if (optional.isEmpty() || optional2.isEmpty() || optional3.isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/*  44 */       return dynamic; } 
/*     */     return dynamic.remove(xKey).remove(yKey).remove(zKey).set(newPosKey, createBlockPos(dynamic, ((Number)optional.get()).intValue(), ((Number)optional2.get()).intValue(), ((Number)optional3.get()).intValue()));
/*     */   }
/*     */   public static Dynamic<?> createBlockPos(Dynamic<?> dynamic, int x, int y, int z) {
/*  48 */     return dynamic.createIntList(IntStream.of(new int[] { x, y, z }));
/*     */   }
/*     */   
/*     */   public static <T, R> Typed<R> withType(Type<R> type, Typed<T> typed) {
/*  52 */     return new Typed(type, typed.getOps(), typed.getValue());
/*     */   }
/*     */   
/*     */   public static <T> Typed<T> withType(Type<T> type, Object value, DynamicOps<?> ops) {
/*  56 */     return new Typed(type, ops, value);
/*     */   }
/*     */   
/*     */   public static Type<?> withTypeChanged(Type<?> type, Type<?> oldType, Type<?> newType) {
/*  60 */     return type.all(typeChangingRule(oldType, newType), true, false).view().newType();
/*     */   }
/*     */   
/*     */   private static <A, B> TypeRewriteRule typeChangingRule(Type<A> oldType, Type<B> newType) {
/*  64 */     RewriteResult<A, B> rewriteResult = RewriteResult.create(View.create("Patcher", oldType, newType, ops -> ()), new BitSet());
/*     */ 
/*     */     
/*  67 */     return TypeRewriteRule.everywhere(TypeRewriteRule.ifSame(oldType, rewriteResult), PointFreeRule.nop(), true, true);
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   public static <T> Function<Typed<?>, Typed<?>> compose(Function<Typed<?>, Typed<?>>... fixes) {
/*  72 */     return typed -> {
/*     */         for (Function<Typed<?>, Typed<?>> function : functions) {
/*     */           typed = function.apply(typed);
/*     */         }
/*     */         return typed;
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public static Dynamic<?> createBlockState(String id, Map<String, String> properties) {
/*  82 */     Dynamic<NbtElement> dynamic = new Dynamic((DynamicOps)NbtOps.INSTANCE, new NbtCompound());
/*  83 */     Dynamic<NbtElement> dynamic2 = dynamic.set("Name", dynamic.createString(id));
/*  84 */     if (!properties.isEmpty())
/*     */     {
/*     */       
/*  87 */       dynamic2 = dynamic2.set("Properties", dynamic.createMap((Map)properties.entrySet().stream()
/*     */ 
/*     */             
/*  90 */             .collect(Collectors.toMap(entry -> dynamic.createString((String)entry.getKey()), entry -> dynamic.createString((String)entry.getValue())))));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  95 */     return dynamic2;
/*     */   }
/*     */   
/*     */   public static Dynamic<?> createBlockState(String id) {
/*  99 */     return createBlockState(id, Map.of());
/*     */   }
/*     */   
/*     */   public static Dynamic<?> apply(Dynamic<?> dynamic, String fieldName, UnaryOperator<String> applier) {
/* 103 */     return dynamic.update(fieldName, value -> {
/*     */           Objects.requireNonNull(dynamic);
/*     */           return (Dynamic)DataFixUtils.orElse(value.asString().map(unaryOperator).map(dynamic::createString).result(), value);
/*     */         }); } public static String getColorName(int index) {
/* 107 */     switch (index) { default: case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: break; }  return 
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
/* 122 */       "black";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Typed<?> method_67590(Typed<?> typed, OpticFinder<T> opticFinder, Dynamic<?> dynamic) {
/* 128 */     return typed.set(opticFinder, Util.readTyped(opticFinder.type(), dynamic, true));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\FixUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */