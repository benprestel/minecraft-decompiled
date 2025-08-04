/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class DynamicEntry extends LeafEntry {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("name").forGetter(())).and(addLeafFields(instance)).apply((Applicative)instance, DynamicEntry::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<DynamicEntry> CODEC;
/*    */   private final Identifier name;
/*    */   
/*    */   private DynamicEntry(Identifier name, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/* 22 */     super(weight, quality, conditions, functions);
/* 23 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 28 */     return LootPoolEntryTypes.DYNAMIC;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {
/* 33 */     context.drop(this.name, lootConsumer);
/*    */   }
/*    */   
/*    */   public static LeafEntry.Builder<?> builder(Identifier name) {
/* 37 */     return builder((weight, quality, conditions, functions) -> new DynamicEntry(identifier, weight, quality, conditions, functions));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\DynamicEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */