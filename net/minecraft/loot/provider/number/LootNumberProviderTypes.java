/*    */ package net.minecraft.loot.provider.number;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ public class LootNumberProviderTypes
/*    */ {
/*    */   private static final Codec<LootNumberProvider> BASE_CODEC = Registries.LOOT_NUMBER_PROVIDER_TYPE.getCodec().dispatch(LootNumberProvider::getType, LootNumberProviderType::codec);
/*    */   public static final Codec<LootNumberProvider> CODEC;
/*    */   public static final LootNumberProviderType CONSTANT = register("constant", (MapCodec)ConstantLootNumberProvider.CODEC);
/*    */   public static final LootNumberProviderType UNIFORM = register("uniform", (MapCodec)UniformLootNumberProvider.CODEC);
/*    */   public static final LootNumberProviderType BINOMIAL = register("binomial", (MapCodec)BinomialLootNumberProvider.CODEC);
/*    */   public static final LootNumberProviderType SCORE = register("score", (MapCodec)ScoreLootNumberProvider.CODEC);
/*    */   public static final LootNumberProviderType STORAGE = register("storage", (MapCodec)StorageLootNumberProvider.CODEC);
/*    */   public static final LootNumberProviderType ENCHANTMENT_LEVEL = register("enchantment_level", (MapCodec)EnchantmentLevelLootNumberProvider.CODEC);
/*    */   
/*    */   private static LootNumberProviderType register(String id, MapCodec<? extends LootNumberProvider> codec) {
/* 32 */     return (LootNumberProviderType)Registry.register(Registries.LOOT_NUMBER_PROVIDER_TYPE, Identifier.ofVanilla(id), new LootNumberProviderType(codec));
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = Codec.lazyInitialized(() -> {
/*    */           Codec<LootNumberProvider> codec = Codec.withAlternative(BASE_CODEC, UniformLootNumberProvider.CODEC.codec());
/*    */           return (Supplier)Codec.either(ConstantLootNumberProvider.INLINE_CODEC, codec).xmap(Either::unwrap, ());
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\number\LootNumberProviderTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */