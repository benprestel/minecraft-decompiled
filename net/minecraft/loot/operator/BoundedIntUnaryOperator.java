/*     */ package net.minecraft.loot.operator;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BoundedIntUnaryOperator {
/*     */   static {
/*  23 */     OPERATOR_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LootNumberProviderTypes.CODEC.optionalFieldOf("min").forGetter(()), (App)LootNumberProviderTypes.CODEC.optionalFieldOf("max").forGetter(())).apply((Applicative)instance, BoundedIntUnaryOperator::new)); CODEC = Codec.either((Codec)Codec.INT, OPERATOR_CODEC).xmap(either -> (BoundedIntUnaryOperator)either.map(BoundedIntUnaryOperator::create, Function.identity()), operator -> {
/*     */           OptionalInt optionalInt = operator.getConstantValue();
/*     */           return optionalInt.isPresent() ? Either.left(Integer.valueOf(optionalInt.getAsInt())) : Either.right(operator);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private static final Codec<BoundedIntUnaryOperator> OPERATOR_CODEC;
/*     */   
/*     */   public static final Codec<BoundedIntUnaryOperator> CODEC;
/*     */   
/*     */   @Nullable
/*     */   private final LootNumberProvider min;
/*     */   @Nullable
/*     */   private final LootNumberProvider max;
/*     */   private final Applier applier;
/*     */   private final Tester tester;
/*     */   
/*     */   public Set<ContextParameter<?>> getRequiredParameters() {
/*  42 */     ImmutableSet.Builder<ContextParameter<?>> builder = ImmutableSet.builder();
/*  43 */     if (this.min != null) {
/*  44 */       builder.addAll(this.min.getAllowedParameters());
/*     */     }
/*     */     
/*  47 */     if (this.max != null) {
/*  48 */       builder.addAll(this.max.getAllowedParameters());
/*     */     }
/*     */     
/*  51 */     return (Set<ContextParameter<?>>)builder.build();
/*     */   }
/*     */   
/*     */   private BoundedIntUnaryOperator(Optional<LootNumberProvider> min, Optional<LootNumberProvider> max) {
/*  55 */     this(min.orElse(null), max.orElse(null));
/*     */   }
/*     */   
/*     */   private BoundedIntUnaryOperator(@Nullable LootNumberProvider min, @Nullable LootNumberProvider max) {
/*  59 */     this.min = min;
/*  60 */     this.max = max;
/*  61 */     if (min == null) {
/*  62 */       if (max == null) {
/*  63 */         this.applier = ((context, value) -> value);
/*  64 */         this.tester = ((context, value) -> true);
/*     */       } else {
/*  66 */         this.applier = ((context, value) -> Math.min(lootNumberProvider.nextInt(context), value));
/*  67 */         this.tester = ((context, value) -> (value <= lootNumberProvider.nextInt(context)));
/*     */       } 
/*  69 */     } else if (max == null) {
/*  70 */       this.applier = ((context, value) -> Math.max(lootNumberProvider.nextInt(context), value));
/*  71 */       this.tester = ((context, value) -> (value >= lootNumberProvider.nextInt(context)));
/*     */     } else {
/*  73 */       this.applier = ((context, value) -> MathHelper.clamp(value, lootNumberProvider.nextInt(context), lootNumberProvider2.nextInt(context)));
/*  74 */       this.tester = ((context, value) -> (value >= lootNumberProvider.nextInt(context) && value <= lootNumberProvider2.nextInt(context)));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static BoundedIntUnaryOperator create(int value) {
/*  79 */     ConstantLootNumberProvider constantLootNumberProvider = ConstantLootNumberProvider.create(value);
/*  80 */     return new BoundedIntUnaryOperator((Optional)Optional.of(constantLootNumberProvider), (Optional)Optional.of(constantLootNumberProvider));
/*     */   }
/*     */   
/*     */   public static BoundedIntUnaryOperator create(int min, int max) {
/*  84 */     return new BoundedIntUnaryOperator((Optional)Optional.of(ConstantLootNumberProvider.create(min)), (Optional)Optional.of(ConstantLootNumberProvider.create(max)));
/*     */   }
/*     */   
/*     */   public static BoundedIntUnaryOperator createMin(int min) {
/*  88 */     return new BoundedIntUnaryOperator((Optional)Optional.of(ConstantLootNumberProvider.create(min)), Optional.empty());
/*     */   }
/*     */   
/*     */   public static BoundedIntUnaryOperator createMax(int max) {
/*  92 */     return new BoundedIntUnaryOperator(Optional.empty(), (Optional)Optional.of(ConstantLootNumberProvider.create(max)));
/*     */   }
/*     */   
/*     */   public int apply(LootContext context, int value) {
/*  96 */     return this.applier.apply(context, value);
/*     */   }
/*     */   
/*     */   public boolean test(LootContext context, int value) {
/* 100 */     return this.tester.test(context, value);
/*     */   }
/*     */   
/*     */   private OptionalInt getConstantValue() {
/* 104 */     if (Objects.equals(this.min, this.max)) { LootNumberProvider lootNumberProvider = this.min; if (lootNumberProvider instanceof ConstantLootNumberProvider) { ConstantLootNumberProvider constantLootNumberProvider = (ConstantLootNumberProvider)lootNumberProvider;
/*     */         
/* 106 */         if (Math.floor(constantLootNumberProvider.value()) == constantLootNumberProvider.value())
/* 107 */           return OptionalInt.of((int)constantLootNumberProvider.value());  }  }
/* 108 */      return OptionalInt.empty();
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Applier {
/*     */     int apply(LootContext param1LootContext, int param1Int);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Tester {
/*     */     boolean test(LootContext param1LootContext, int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\operator\BoundedIntUnaryOperator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */