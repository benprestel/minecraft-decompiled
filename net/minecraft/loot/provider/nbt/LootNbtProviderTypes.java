/*    */ package net.minecraft.loot.provider.nbt;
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
/*    */ public class LootNbtProviderTypes
/*    */ {
/*    */   private static final Codec<LootNbtProvider> BASE_CODEC = Registries.LOOT_NBT_PROVIDER_TYPE.getCodec().dispatch(LootNbtProvider::getType, LootNbtProviderType::codec);
/*    */   public static final Codec<LootNbtProvider> CODEC = Codec.lazyInitialized(() -> Codec.either(ContextLootNbtProvider.INLINE_CODEC, BASE_CODEC).xmap(Either::unwrap, ()));
/*    */   public static final LootNbtProviderType STORAGE = register("storage", (MapCodec)StorageLootNbtProvider.CODEC);
/*    */   public static final LootNbtProviderType CONTEXT = register("context", (MapCodec)ContextLootNbtProvider.CODEC);
/*    */   
/*    */   private static LootNbtProviderType register(String id, MapCodec<? extends LootNbtProvider> codec) {
/* 25 */     return (LootNbtProviderType)Registry.register(Registries.LOOT_NBT_PROVIDER_TYPE, Identifier.ofVanilla(id), new LootNbtProviderType(codec));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\provider\nbt\LootNbtProviderTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */