/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class TableBonusLootCondition extends Record implements LootCondition {
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Enchantment.ENTRY_CODEC.fieldOf("enchantment").forGetter(TableBonusLootCondition::enchantment), (App)Codecs.nonEmptyList(Codec.FLOAT.listOf()).fieldOf("chances").forGetter(TableBonusLootCondition::chances)).apply((Applicative)instance, TableBonusLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final RegistryEntry<Enchantment> enchantment;
/*    */   private final List<Float> chances;
/*    */   public static final MapCodec<TableBonusLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 29 */     return LootConditionTypes.TABLE_BONUS;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 34 */     return Set.of(LootContextParameters.TOOL);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 38 */     ItemStack itemStack = (ItemStack)lootContext.get(LootContextParameters.TOOL);
/* 39 */     int i = (itemStack != null) ? EnchantmentHelper.getLevel(this.enchantment, itemStack) : 0;
/* 40 */     float f = ((Float)this.chances.get(Math.min(i, this.chances.size() - 1))).floatValue();
/* 41 */     return (lootContext.getRandom().nextFloat() < f);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(RegistryEntry<Enchantment> enchantment, float... chances) {
/* 45 */     List<Float> list = new ArrayList<>(chances.length);
/*    */     
/* 47 */     for (float f : chances) {
/* 48 */       list.add(Float.valueOf(f));
/*    */     }
/*    */     
/* 51 */     return () -> new TableBonusLootCondition(registryEntry, list);
/*    */   }
/*    */   
/*    */   public TableBonusLootCondition(RegistryEntry<Enchantment> registryEntry, List<Float> list) {
/*    */     this.enchantment = registryEntry;
/*    */     this.chances = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/TableBonusLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/TableBonusLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/TableBonusLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/TableBonusLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/TableBonusLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/TableBonusLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Enchantment> enchantment() {
/*    */     return this.enchantment;
/*    */   }
/*    */   
/*    */   public List<Float> chances() {
/*    */     return this.chances;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\TableBonusLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */