/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SetStewEffectLootFunction
/*     */   extends ConditionalLootFunction
/*     */ {
/*     */   private static final Codec<List<StewEffect>> STEW_EFFECT_LIST_CODEC;
/*     */   public static final MapCodec<SetStewEffectLootFunction> CODEC;
/*     */   private final List<StewEffect> stewEffects;
/*     */   
/*     */   static {
/*  40 */     STEW_EFFECT_LIST_CODEC = StewEffect.CODEC.listOf().validate(stewEffects -> { ObjectOpenHashSet<RegistryEntry<StatusEffect>> objectOpenHashSet = new ObjectOpenHashSet(); for (StewEffect stewEffect : stewEffects) { if (!objectOpenHashSet.add(stewEffect.effect())) return (Function)DataResult.error(());  }  return (Function)DataResult.success(stewEffects); }); CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and((App)STEW_EFFECT_LIST_CODEC.optionalFieldOf("effects", List.of()).forGetter(())).apply((Applicative)instance, SetStewEffectLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SetStewEffectLootFunction(List<LootCondition> conditions, List<StewEffect> stewEffects) {
/*  47 */     super(conditions);
/*  48 */     this.stewEffects = stewEffects;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<SetStewEffectLootFunction> getType() {
/*  53 */     return LootFunctionTypes.SET_STEW_EFFECT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  60 */     return (Set<ContextParameter<?>>)this.stewEffects.stream().flatMap(stewEffect -> stewEffect.duration().getAllowedParameters().stream()).collect(ImmutableSet.toImmutableSet());
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context)
/*     */   {
/*  66 */     if (!stack.isOf(Items.SUSPICIOUS_STEW) || this.stewEffects.isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       return stack; }  StewEffect stewEffect = (StewEffect)Util.getRandom(this.stewEffects, context.getRandom()); RegistryEntry<StatusEffect> registryEntry = stewEffect.effect(); int i = stewEffect.duration().nextInt(context);
/*     */     if (!((StatusEffect)registryEntry.value()).isInstant())
/*     */       i *= 20; 
/*     */     SuspiciousStewEffectsComponent.StewEffect stewEffect2 = new SuspiciousStewEffectsComponent.StewEffect(registryEntry, i);
/*     */     stack.apply(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, SuspiciousStewEffectsComponent.DEFAULT, stewEffect2, SuspiciousStewEffectsComponent::with);
/*  83 */     return stack; } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */   
/*     */   public static class Builder extends ConditionalLootFunction.Builder<Builder> {
/*     */     private final ImmutableList.Builder<SetStewEffectLootFunction.StewEffect> map = ImmutableList.builder();
/*     */     
/*     */     protected Builder getThisBuilder() {
/*  90 */       return this;
/*     */     }
/*     */     
/*     */     public Builder withEffect(RegistryEntry<StatusEffect> effect, LootNumberProvider durationRange) {
/*  94 */       this.map.add(new SetStewEffectLootFunction.StewEffect(effect, durationRange));
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public LootFunction build()
/*     */     {
/* 100 */       return new SetStewEffectLootFunction(getConditions(), (List<SetStewEffectLootFunction.StewEffect>)this.map.build());
/*     */     } }
/*     */   private static final class StewEffect extends Record { private final RegistryEntry<StatusEffect> effect;
/*     */     private final LootNumberProvider duration;
/*     */     
/*     */     static {
/* 106 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)StatusEffect.ENTRY_CODEC.fieldOf("type").forGetter(StewEffect::effect), (App)LootNumberProviderTypes.CODEC.fieldOf("duration").forGetter(StewEffect::duration)).apply((Applicative)instance, StewEffect::new));
/*     */     }
/*     */     
/*     */     public static final Codec<StewEffect> CODEC;
/*     */     
/*     */     StewEffect(RegistryEntry<StatusEffect> registryEntry, LootNumberProvider lootNumberProvider) {
/*     */       this.effect = registryEntry;
/*     */       this.duration = lootNumberProvider;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/SetStewEffectLootFunction$StewEffect;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryEntry<StatusEffect> effect() {
/*     */       return this.effect;
/*     */     }
/*     */     
/*     */     public LootNumberProvider duration() {
/*     */       return this.duration;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetStewEffectLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */