/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextAware;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface LootCondition
/*    */   extends LootContextAware, Predicate<LootContext>
/*    */ {
/* 19 */   public static final Codec<LootCondition> BASE_CODEC = Registries.LOOT_CONDITION_TYPE.getCodec().dispatch("condition", LootCondition::getType, LootConditionType::codec); public static final Codec<LootCondition> CODEC = Codec.lazyInitialized(() -> Codec.withAlternative(BASE_CODEC, AllOfLootCondition.INLINE_CODEC)); public static final Codec<RegistryEntry<LootCondition>> ENTRY_CODEC = (Codec<RegistryEntry<LootCondition>>)RegistryElementCodec.of(RegistryKeys.PREDICATE, CODEC);
/*    */   
/*    */   LootConditionType getType();
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface Builder
/*    */   {
/*    */     LootCondition build();
/*    */     
/*    */     default Builder invert() {
/* 29 */       return InvertedLootCondition.builder(this);
/*    */     }
/*    */     
/*    */     default AnyOfLootCondition.Builder or(Builder condition) {
/* 33 */       return AnyOfLootCondition.builder(new Builder[] { this, condition });
/*    */     }
/*    */     
/*    */     default AllOfLootCondition.Builder and(Builder condition) {
/* 37 */       return AllOfLootCondition.builder(new Builder[] { this, condition });
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\LootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */