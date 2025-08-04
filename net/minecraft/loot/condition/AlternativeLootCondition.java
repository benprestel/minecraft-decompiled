/*    */ package net.minecraft.loot.condition;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public abstract class AlternativeLootCondition implements LootCondition {
/*    */   protected final List<LootCondition> terms;
/*    */   private final Predicate<LootContext> predicate;
/*    */   
/*    */   protected AlternativeLootCondition(List<LootCondition> terms, Predicate<LootContext> predicate) {
/* 19 */     this.terms = terms;
/* 20 */     this.predicate = predicate;
/*    */   }
/*    */ 
/*    */   
/*    */   protected static <T extends AlternativeLootCondition> MapCodec<T> createCodec(Function<List<LootCondition>, T> termsToCondition) {
/* 25 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)LootCondition.CODEC.listOf().fieldOf("terms").forGetter(())).apply((Applicative)instance, function));
/*    */   }
/*    */ 
/*    */   
/*    */   protected static <T extends AlternativeLootCondition> Codec<T> createInlineCodec(Function<List<LootCondition>, T> termsToCondition) {
/* 30 */     return LootCondition.CODEC.listOf().xmap(termsToCondition, condition -> condition.terms);
/*    */   }
/*    */   
/*    */   public final boolean test(LootContext lootContext) {
/* 34 */     return this.predicate.test(lootContext);
/*    */   }
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 39 */     super.validate(reporter);
/*    */     
/* 41 */     for (int i = 0; i < this.terms.size(); i++) {
/* 42 */       ((LootCondition)this.terms.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("terms", i)));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static abstract class Builder
/*    */     implements LootCondition.Builder
/*    */   {
/* 50 */     private final ImmutableList.Builder<LootCondition> terms = ImmutableList.builder(); protected Builder(LootCondition.Builder... terms) { for (LootCondition.Builder builder : terms) {
/* 51 */         this.terms.add(builder.build());
/*    */       } }
/*    */ 
/*    */     
/*    */     public void add(LootCondition.Builder builder) {
/* 56 */       this.terms.add(builder.build());
/*    */     }
/*    */ 
/*    */     
/*    */     public LootCondition build() {
/* 61 */       return build((List<LootCondition>)this.terms.build());
/*    */     }
/*    */     
/*    */     protected abstract LootCondition build(List<LootCondition> param1List);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\AlternativeLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */