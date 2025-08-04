/*    */ package net.minecraft.loot.provider.score;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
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
/*    */ public class LootScoreProviderTypes
/*    */ {
/*    */   private static final Codec<LootScoreProvider> BASE_CODEC = Registries.LOOT_SCORE_PROVIDER_TYPE.getCodec().dispatch(LootScoreProvider::getType, LootScoreProviderType::codec);
/*    */   public static final Codec<LootScoreProvider> CODEC = Codec.lazyInitialized(() -> Codec.either(ContextLootScoreProvider.INLINE_CODEC, BASE_CODEC).xmap(Either::unwrap, ()));
/*    */   public static final LootScoreProviderType FIXED = register("fixed", (MapCodec)FixedLootScoreProvider.CODEC);
/*    */   public static final LootScoreProviderType CONTEXT = register("context", (MapCodec)ContextLootScoreProvider.CODEC);
/*    */   
/*    */   private static LootScoreProviderType register(String id, MapCodec<? extends LootScoreProvider> codec) {
/* 25 */     return (LootScoreProviderType)Registry.register(Registries.LOOT_SCORE_PROVIDER_TYPE, Identifier.ofVanilla(id), new LootScoreProviderType(codec));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\score\LootScoreProviderTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */