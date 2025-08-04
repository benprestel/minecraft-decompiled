/*    */ package net.minecraft.entity.passive;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.VariantSelectorProvider;
/*    */ import net.minecraft.entity.spawn.SpawnCondition;
/*    */ import net.minecraft.entity.spawn.SpawnConditionSelectors;
/*    */ import net.minecraft.entity.spawn.SpawnContext;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.AssetInfo;
/*    */ 
/*    */ public final class CatVariant extends Record implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
/*    */   private final AssetInfo assetInfo;
/*    */   private final SpawnConditionSelectors spawnConditions;
/*    */   
/* 20 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)AssetInfo.MAP_CODEC.forGetter(CatVariant::assetInfo), (App)SpawnConditionSelectors.CODEC.fieldOf("spawn_conditions").forGetter(CatVariant::spawnConditions)).apply((Applicative)instance, CatVariant::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 26 */     NETWORK_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)AssetInfo.MAP_CODEC.forGetter(CatVariant::assetInfo)).apply((Applicative)instance, CatVariant::new)); } public static final Codec<CatVariant> CODEC; public static final Codec<CatVariant> NETWORK_CODEC; public static final Codec<RegistryEntry<CatVariant>> ENTRY_CODEC = (Codec<RegistryEntry<CatVariant>>)RegistryFixedCodec.of(RegistryKeys.CAT_VARIANT); public static final PacketCodec<RegistryByteBuf, RegistryEntry<CatVariant>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.CAT_VARIANT);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private CatVariant(AssetInfo assetInfo) {
/* 32 */     this(assetInfo, SpawnConditionSelectors.EMPTY);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors() {
/* 37 */     return this.spawnConditions.selectors();
/*    */   }
/*    */   
/*    */   public CatVariant(AssetInfo assetInfo, SpawnConditionSelectors spawnConditionSelectors) {
/*    */     this.assetInfo = assetInfo;
/*    */     this.spawnConditions = spawnConditionSelectors;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/CatVariant;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/CatVariant;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/CatVariant;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/CatVariant;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/CatVariant;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/passive/CatVariant;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public AssetInfo assetInfo() {
/*    */     return this.assetInfo;
/*    */   }
/*    */   
/*    */   public SpawnConditionSelectors spawnConditions() {
/*    */     return this.spawnConditions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CatVariant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */