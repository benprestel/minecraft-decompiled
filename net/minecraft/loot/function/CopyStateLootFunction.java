/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BlockStateComponent;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ 
/*     */ public class CopyStateLootFunction extends ConditionalLootFunction {
/*     */   static {
/*  26 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Registries.BLOCK.getEntryCodec().fieldOf("block").forGetter(()), (App)Codec.STRING.listOf().fieldOf("properties").forGetter(()))).apply((Applicative)instance, CopyStateLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<CopyStateLootFunction> CODEC;
/*     */   
/*     */   private final RegistryEntry<Block> block;
/*     */   
/*     */   private final Set<Property<?>> properties;
/*     */ 
/*     */   
/*     */   CopyStateLootFunction(List<LootCondition> conditions, RegistryEntry<Block> block, Set<Property<?>> properties) {
/*  39 */     super(conditions);
/*  40 */     this.block = block;
/*  41 */     this.properties = properties;
/*     */   }
/*     */   
/*     */   private CopyStateLootFunction(List<LootCondition> conditions, RegistryEntry<Block> block, List<String> properties) {
/*  45 */     this(conditions, block, (Set<Property<?>>)properties.stream()
/*     */ 
/*     */         
/*  48 */         .map(((Block)block.value()).getStateManager()::getProperty).filter(Objects::nonNull).collect(Collectors.toSet()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootFunctionType<CopyStateLootFunction> getType() {
/*  54 */     return LootFunctionTypes.COPY_STATE;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  59 */     return Set.of(LootContextParameters.BLOCK_STATE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack process(ItemStack stack, LootContext context) {
/*  64 */     BlockState blockState = (BlockState)context.get(LootContextParameters.BLOCK_STATE);
/*  65 */     if (blockState != null) {
/*  66 */       stack.apply(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT, component -> {
/*     */             for (Property<?> property : this.properties) {
/*     */               if (blockState.contains(property)) {
/*     */                 component = component.with(property, blockState);
/*     */               }
/*     */             } 
/*     */             
/*     */             return component;
/*     */           });
/*     */     }
/*     */     
/*  77 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     extends ConditionalLootFunction.Builder<Builder>
/*     */   {
/*     */     private final RegistryEntry<Block> block;
/*     */     
/*     */     private final ImmutableSet.Builder<Property<?>> properties;
/*     */     
/*     */     Builder(Block block) {
/*  89 */       this.properties = ImmutableSet.builder(); this.block = (RegistryEntry<Block>)block.getRegistryEntry();
/*     */     }
/*     */     
/*     */     public Builder addProperty(Property<?> property) {
/*  93 */       if (!((Block)this.block.value()).getStateManager().getProperties().contains(property)) {
/*  94 */         throw new IllegalStateException("Property " + String.valueOf(property) + " is not present on block " + String.valueOf(this.block));
/*     */       }
/*  96 */       this.properties.add(property);
/*  97 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected Builder getThisBuilder() {
/* 102 */       return this;
/*     */     }
/*     */     
/*     */     public LootFunction build()
/*     */     {
/* 107 */       return new CopyStateLootFunction(getConditions(), this.block, (Set<Property<?>>)this.properties.build()); } } public static Builder builder(Block block) { return new Builder(block); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\CopyStateLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */