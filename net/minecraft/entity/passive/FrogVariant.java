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
/*    */ public final class FrogVariant extends Record implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
/*    */   private final AssetInfo assetInfo;
/*    */   private final SpawnConditionSelectors spawnConditions;
/*    */   
/* 20 */   static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)AssetInfo.MAP_CODEC.forGetter(FrogVariant::assetInfo), (App)SpawnConditionSelectors.CODEC.fieldOf("spawn_conditions").forGetter(FrogVariant::spawnConditions)).apply((Applicative)instance, FrogVariant::new));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 26 */     NETWORK_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)AssetInfo.MAP_CODEC.forGetter(FrogVariant::assetInfo)).apply((Applicative)instance, FrogVariant::new)); } public static final Codec<FrogVariant> CODEC; public static final Codec<FrogVariant> NETWORK_CODEC; public static final Codec<RegistryEntry<FrogVariant>> ENTRY_CODEC = (Codec<RegistryEntry<FrogVariant>>)RegistryFixedCodec.of(RegistryKeys.FROG_VARIANT); public static final PacketCodec<RegistryByteBuf, RegistryEntry<FrogVariant>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.FROG_VARIANT);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private FrogVariant(AssetInfo assetInfo) {
/* 32 */     this(assetInfo, SpawnConditionSelectors.EMPTY);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors() {
/* 37 */     return this.spawnConditions.selectors();
/*    */   }
/*    */   
/*    */   public FrogVariant(AssetInfo assetInfo, SpawnConditionSelectors spawnConditionSelectors) {
/*    */     this.assetInfo = assetInfo;
/*    */     this.spawnConditions = spawnConditionSelectors;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/passive/FrogVariant;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/FrogVariant;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/passive/FrogVariant;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/passive/FrogVariant;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/passive/FrogVariant;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/passive/FrogVariant;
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


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FrogVariant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */