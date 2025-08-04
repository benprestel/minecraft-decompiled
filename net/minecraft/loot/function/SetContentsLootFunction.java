/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.ContainerComponentModifier;
/*    */ import net.minecraft.loot.ContainerComponentModifiers;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.entry.LootPoolEntry;
/*    */ import net.minecraft.loot.entry.LootPoolEntryTypes;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class SetContentsLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)ContainerComponentModifiers.MODIFIER_CODEC.fieldOf("component").forGetter(()), (App)LootPoolEntryTypes.CODEC.listOf().fieldOf("entries").forGetter(()))).apply((Applicative)instance, SetContentsLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetContentsLootFunction> CODEC;
/*    */   
/*    */   private final ContainerComponentModifier<?> component;
/*    */   
/*    */   private final List<LootPoolEntry> entries;
/*    */ 
/*    */   
/*    */   SetContentsLootFunction(List<LootCondition> conditions, ContainerComponentModifier<?> component, List<LootPoolEntry> entries) {
/* 34 */     super(conditions);
/* 35 */     this.component = component;
/* 36 */     this.entries = List.copyOf(entries);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetContentsLootFunction> getType() {
/* 41 */     return LootFunctionTypes.SET_CONTENTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 46 */     if (stack.isEmpty()) {
/* 47 */       return stack;
/*    */     }
/* 49 */     Stream.Builder<ItemStack> builder = Stream.builder();
/* 50 */     this.entries.forEach(entry -> entry.expand(lootContext, ()));
/* 51 */     this.component.apply(stack, builder.build());
/* 52 */     return stack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 58 */     super.validate(reporter);
/*    */     
/* 60 */     for (int i = 0; i < this.entries.size(); i++) {
/* 61 */       ((LootPoolEntry)this.entries.get(i)).validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.NamedListElementContext("entries", i)));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends ConditionalLootFunction.Builder<Builder>
/*    */   {
/*    */     private final ImmutableList.Builder<LootPoolEntry> entries;
/*    */     
/*    */     private final ContainerComponentModifier<?> componentModifier;
/*    */     
/*    */     public Builder(ContainerComponentModifier<?> componentModifier) {
/* 74 */       this.entries = ImmutableList.builder(); this.componentModifier = componentModifier;
/*    */     }
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 78 */       return this;
/*    */     }
/*    */     
/*    */     public Builder withEntry(LootPoolEntry.Builder<?> entryBuilder) {
/* 82 */       this.entries.add(entryBuilder.build());
/* 83 */       return this;
/*    */     }
/*    */     
/*    */     public LootFunction build()
/*    */     {
/* 88 */       return new SetContentsLootFunction(getConditions(), this.componentModifier, (List<LootPoolEntry>)this.entries.build()); } } public static Builder builder(ContainerComponentModifier<?> componentModifier) { return new Builder(componentModifier); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetContentsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */