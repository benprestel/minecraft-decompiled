/*    */ package net.minecraft.potion;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*    */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*    */ 
/*    */ public class Potion
/*    */   implements ToggleableFeature
/*    */ {
/*    */   public static final Codec<RegistryEntry<Potion>> CODEC = Registries.POTION.getEntryCodec();
/*    */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<Potion>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.POTION);
/*    */   
/*    */   public Potion(String baseName, StatusEffectInstance... effects) {
/* 25 */     this.requiredFeatures = FeatureFlags.VANILLA_FEATURES; this.baseName = baseName;
/* 26 */     this.effects = List.of(effects);
/*    */   }
/*    */   private final String baseName; private final List<StatusEffectInstance> effects; private FeatureSet requiredFeatures;
/*    */   public Potion requires(FeatureFlag... requiredFeatures) {
/* 30 */     this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(requiredFeatures);
/* 31 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public FeatureSet getRequiredFeatures() {
/* 36 */     return this.requiredFeatures;
/*    */   }
/*    */   
/*    */   public List<StatusEffectInstance> getEffects() {
/* 40 */     return this.effects;
/*    */   }
/*    */   
/*    */   public String getBaseName() {
/* 44 */     return this.baseName;
/*    */   }
/*    */   
/*    */   public boolean hasInstantEffect() {
/* 48 */     for (StatusEffectInstance statusEffectInstance : this.effects) {
/* 49 */       if (((StatusEffect)statusEffectInstance.getEffectType().value()).isInstant()) {
/* 50 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 54 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\potion\Potion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */