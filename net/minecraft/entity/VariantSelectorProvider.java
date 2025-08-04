/*    */ package net.minecraft.entity;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Comparator;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public interface VariantSelectorProvider<Context, Condition extends VariantSelectorProvider.SelectorCondition<Context>> {
/*    */   static <C, T> Stream<T> select(Stream<T> entries, Function<T, VariantSelectorProvider<C, ?>> providerGetter, C context) {
/* 21 */     List<UnwrappedSelector<C, T>> list = new ArrayList<>();
/* 22 */     entries.forEach(entry -> {
/*    */           VariantSelectorProvider<C, ?> variantSelectorProvider = function.apply(entry);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/*    */           for (Selector<C, ?> selector : variantSelectorProvider.getSelectors()) {
/*    */             list.add(new UnwrappedSelector<>(entry, selector.priority(), (SelectorCondition)DataFixUtils.orElseGet(selector.condition(), SelectorCondition::alwaysTrue)));
/*    */           }
/*    */         });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     list.sort(UnwrappedSelector.PRIORITY_COMPARATOR);
/* 40 */     Iterator<UnwrappedSelector<C, T>> iterator = list.iterator();
/* 41 */     int i = Integer.MIN_VALUE;
/*    */     
/* 43 */     while (iterator.hasNext()) {
/* 44 */       UnwrappedSelector<C, T> unwrappedSelector = iterator.next();
/* 45 */       if (unwrappedSelector.priority < i) {
/* 46 */         iterator.remove(); continue;
/* 47 */       }  if (unwrappedSelector.condition.test(context)) {
/* 48 */         i = unwrappedSelector.priority; continue;
/*    */       } 
/* 50 */       iterator.remove();
/*    */     } 
/*    */ 
/*    */     
/* 54 */     return list.stream().map(UnwrappedSelector::entry);
/*    */   }
/*    */   
/*    */   static <C, T> Optional<T> select(Stream<T> entries, Function<T, VariantSelectorProvider<C, ?>> providerGetter, Random random, C context) {
/* 58 */     List<T> list = select(entries, providerGetter, context).toList();
/* 59 */     return Util.getRandomOrEmpty(list, random);
/*    */   }
/*    */   List<Selector<Context, Condition>> getSelectors();
/*    */   public static final class Selector<Context, Condition extends SelectorCondition<Context>> extends Record {
/*    */     private final Optional<Condition> condition;
/*    */     private final int priority;
/*    */     public Selector(Condition condition, int priority) { this(Optional.of(condition), priority); } public Selector(int priority) { this(Optional.empty(), priority); } public Selector(Optional<Condition> optional, int i) { this.condition = optional; this.priority = i; } public static <Context, Condition extends VariantSelectorProvider.SelectorCondition<Context>> Codec<Selector<Context, Condition>> createCodec(Codec<Condition> conditionCodec) { return RecordCodecBuilder.create(instance -> instance.group((App)codec.optionalFieldOf("condition").forGetter(Selector::condition), (App)Codec.INT.fieldOf("priority").forGetter(Selector::priority)).apply((Applicative)instance, Selector::new)); } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/VariantSelectorProvider$Selector;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector<TContext;TCondition;>; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/VariantSelectorProvider$Selector;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector<TContext;TCondition;>; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/VariantSelectorProvider$Selector;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/* 65 */       //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$Selector<TContext;TCondition;>; } public Optional<Condition> condition() { return this.condition; } public int priority() { return this.priority; } } static <Context, Condition extends SelectorCondition<Context>> List<Selector<Context, Condition>> createSingle(Condition condition, int priority) { return List.of(new Selector<>(condition, priority)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static <Context, Condition extends SelectorCondition<Context>> List<Selector<Context, Condition>> createFallback(int priority) {
/* 71 */     return List.of(new Selector<>(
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
/* 99 */           Optional.empty(), priority)); } @FunctionalInterface public static interface SelectorCondition<C> extends Predicate<C> { static <C> SelectorCondition<C> alwaysTrue() { return context -> true; }
/*    */      }
/*    */ 
/*    */   
/*    */   public static final class UnwrappedSelector<C, T> extends Record {
/*    */     private final T entry;
/*    */     final int priority;
/*    */     final VariantSelectorProvider.SelectorCondition<C> condition;
/*    */     public static final Comparator<UnwrappedSelector<?, ?>> PRIORITY_COMPARATOR = Comparator.<UnwrappedSelector<?, ?>>comparingInt(UnwrappedSelector::priority).reversed();
/*    */     
/*    */     public UnwrappedSelector(T object, int i, VariantSelectorProvider.SelectorCondition<C> selectorCondition) {
/*    */       this.entry = object;
/*    */       this.priority = i;
/*    */       this.condition = selectorCondition;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/entity/VariantSelectorProvider$UnwrappedSelector<TC;TT;>;
/*    */     }
/*    */     
/*    */     public T entry() {
/*    */       return this.entry;
/*    */     }
/*    */     
/*    */     public int priority() {
/*    */       return this.priority;
/*    */     }
/*    */     
/*    */     public VariantSelectorProvider.SelectorCondition<C> condition() {
/*    */       return this.condition;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\VariantSelectorProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */