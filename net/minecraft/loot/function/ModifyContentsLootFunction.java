/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.ContainerComponentModifier;
/*    */ import net.minecraft.loot.ContainerComponentModifiers;
/*    */ import net.minecraft.loot.LootTableReporter;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ 
/*    */ public class ModifyContentsLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)ContainerComponentModifiers.MODIFIER_CODEC.fieldOf("component").forGetter(()), (App)LootFunctionTypes.CODEC.fieldOf("modifier").forGetter(()))).apply((Applicative)instance, ModifyContentsLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<ModifyContentsLootFunction> CODEC;
/*    */   
/*    */   private final ContainerComponentModifier<?> component;
/*    */   
/*    */   private final LootFunction modifier;
/*    */ 
/*    */   
/*    */   private ModifyContentsLootFunction(List<LootCondition> conditions, ContainerComponentModifier<?> component, LootFunction modifier) {
/* 30 */     super(conditions);
/* 31 */     this.component = component;
/* 32 */     this.modifier = modifier;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<ModifyContentsLootFunction> getType() {
/* 37 */     return LootFunctionTypes.MODIFY_CONTENTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 42 */     if (stack.isEmpty()) {
/* 43 */       return stack;
/*    */     }
/* 45 */     this.component.apply(stack, content -> this.modifier.apply(content, lootContext));
/* 46 */     return stack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate(LootTableReporter reporter) {
/* 52 */     super.validate(reporter);
/* 53 */     this.modifier.validate(reporter.makeChild((ErrorReporter.Context)new ErrorReporter.MapElementContext("modifier")));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ModifyContentsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */