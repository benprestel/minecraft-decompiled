/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.component.type.LoreComponent;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.collection.ListOperation;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SetLoreLootFunction extends ConditionalLootFunction {
/*     */   static {
/*  23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)TextCodecs.CODEC.sizeLimitedListOf(256).fieldOf("lore").forGetter(()), (App)ListOperation.createCodec(256).forGetter(()), (App)LootContext.EntityTarget.CODEC.optionalFieldOf("entity").forGetter(()))).apply((Applicative)instance, SetLoreLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<SetLoreLootFunction> CODEC;
/*     */   
/*     */   private final List<Text> lore;
/*     */   
/*     */   private final ListOperation operation;
/*     */   
/*     */   private final Optional<LootContext.EntityTarget> entity;
/*     */ 
/*     */   
/*     */   public SetLoreLootFunction(List<LootCondition> conditions, List<Text> lore, ListOperation operation, Optional<LootContext.EntityTarget> entity) {
/*  38 */     super(conditions);
/*  39 */     this.lore = List.copyOf(lore);
/*  40 */     this.operation = operation;
/*  41 */     this.entity = entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<SetLoreLootFunction> getType() {
/*  46 */     return LootFunctionTypes.SET_LORE;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  51 */     return this.entity.<Set<ContextParameter<?>>>map(entity -> Set.of(entity.getParameter())).orElseGet(Set::of);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  56 */     stack.apply(DataComponentTypes.LORE, LoreComponent.DEFAULT, component -> new LoreComponent(getNewLoreTexts(component, lootContext)));
/*  57 */     return stack;
/*     */   }
/*     */   
/*     */   private List<Text> getNewLoreTexts(@Nullable LoreComponent current, LootContext context) {
/*  61 */     if (current == null && this.lore.isEmpty()) {
/*  62 */       return List.of();
/*     */     }
/*  64 */     UnaryOperator<Text> unaryOperator = SetNameLootFunction.applySourceEntity(context, this.entity.orElse(null));
/*  65 */     List<Text> list = this.lore.stream().map(unaryOperator).toList();
/*  66 */     return this.operation.apply(current.lines(), list, 256);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     extends ConditionalLootFunction.Builder<Builder>
/*     */   {
/*     */     private Optional<LootContext.EntityTarget> target = Optional.empty();
/*     */     
/*     */     private final ImmutableList.Builder<Text> lore = ImmutableList.builder();
/*     */     
/*     */     private ListOperation operation = (ListOperation)ListOperation.Append.INSTANCE;
/*     */     
/*     */     public Builder operation(ListOperation operation) {
/*  80 */       this.operation = operation;
/*  81 */       return this;
/*     */     }
/*     */     
/*     */     public Builder target(LootContext.EntityTarget target) {
/*  85 */       this.target = Optional.of(target);
/*  86 */       return this;
/*     */     }
/*     */     
/*     */     public Builder lore(Text lore) {
/*  90 */       this.lore.add(lore);
/*  91 */       return this;
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public LootFunction build()
/*     */     {
/* 100 */       return new SetLoreLootFunction(getConditions(), (List<Text>)this.lore.build(), this.operation, this.target); } } public static Builder builder() { return new Builder(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetLoreLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */