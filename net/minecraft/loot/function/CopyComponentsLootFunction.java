/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ 
/*     */ public class CopyComponentsLootFunction extends ConditionalLootFunction {
/*     */   static {
/*  25 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Source.CODEC.fieldOf("source").forGetter(()), (App)ComponentType.CODEC.listOf().optionalFieldOf("include").forGetter(()), (App)ComponentType.CODEC.listOf().optionalFieldOf("exclude").forGetter(()))).apply((Applicative)instance, CopyComponentsLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<CopyComponentsLootFunction> CODEC;
/*     */ 
/*     */   
/*     */   private final Source source;
/*     */   
/*     */   private final Optional<List<ComponentType<?>>> include;
/*     */   
/*     */   private final Optional<List<ComponentType<?>>> exclude;
/*     */   
/*     */   private final Predicate<ComponentType<?>> filter;
/*     */ 
/*     */   
/*     */   CopyComponentsLootFunction(List<LootCondition> conditions, Source source, Optional<List<ComponentType<?>>> include, Optional<List<ComponentType<?>>> exclude) {
/*  43 */     super(conditions);
/*  44 */     this.source = source;
/*  45 */     this.include = include.map(List::copyOf);
/*  46 */     this.exclude = exclude.map(List::copyOf);
/*  47 */     List<Predicate<ComponentType<?>>> list = new ArrayList<>(2);
/*  48 */     exclude.ifPresent(excludedTypes -> list.add(()));
/*  49 */     include.ifPresent(includedTypes -> { Objects.requireNonNull(includedTypes); list.add(includedTypes::contains);
/*  50 */         }); this.filter = Util.allOf(list);
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<CopyComponentsLootFunction> getType() {
/*  55 */     return LootFunctionTypes.COPY_COMPONENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  60 */     return this.source.getRequiredParameters();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  65 */     ComponentMap componentMap = this.source.getComponents(context);
/*  66 */     stack.applyComponentsFrom(componentMap.filtered(this.filter));
/*  67 */     return stack;
/*     */   }
/*     */   
/*     */   public static Builder builder(Source source) {
/*  71 */     return new Builder(source);
/*     */   }
/*     */   
/*     */   public static class Builder extends ConditionalLootFunction.Builder<Builder> {
/*     */     private final CopyComponentsLootFunction.Source source;
/*     */     private Optional<ImmutableList.Builder<ComponentType<?>>> include;
/*     */     private Optional<ImmutableList.Builder<ComponentType<?>>> exclude;
/*     */     
/*     */     Builder(CopyComponentsLootFunction.Source source) {
/*  80 */       this.include = Optional.empty(); this.exclude = Optional.empty(); this.source = source;
/*     */     }
/*     */     
/*     */     public Builder include(ComponentType<?> type) {
/*  84 */       if (this.include.isEmpty()) {
/*  85 */         this.include = Optional.of(ImmutableList.builder());
/*     */       }
/*     */       
/*  88 */       ((ImmutableList.Builder)this.include.get()).add(type);
/*  89 */       return this;
/*     */     }
/*     */     
/*     */     public Builder exclude(ComponentType<?> type) {
/*  93 */       if (this.exclude.isEmpty()) {
/*  94 */         this.exclude = Optional.of(ImmutableList.builder());
/*     */       }
/*     */       
/*  97 */       ((ImmutableList.Builder)this.exclude.get()).add(type);
/*  98 */       return this;
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/* 102 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LootFunction build() {
/* 107 */       return new CopyComponentsLootFunction(
/* 108 */           getConditions(), this.source, this.include.map(ImmutableList.Builder::build), this.exclude.map(ImmutableList.Builder::build));
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Source
/*     */     implements StringIdentifiable
/*     */   {
/*     */     BLOCK_ENTITY("block_entity");
/*     */     public static final Codec<Source> CODEC = StringIdentifiable.createBasicCodec(Source::values);
/*     */     private final String id;
/*     */     
/*     */     Source(String id) {
/* 120 */       this.id = id;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public ComponentMap getComponents(LootContext context) {
/* 127 */       switch (ordinal()) { default: throw new MatchException(null, null);case 0: break; }  BlockEntity blockEntity = (BlockEntity)context.get(LootContextParameters.BLOCK_ENTITY); return (blockEntity != null) ? blockEntity.createComponentMap() : ComponentMap.EMPTY;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Set<ContextParameter<?>> getRequiredParameters() {
/* 136 */       switch (ordinal()) { default: throw new MatchException(null, null);case 0: break; }  return Set.of(LootContextParameters.BLOCK_ENTITY);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public String asString() {
/* 144 */       return this.id;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyComponentsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */