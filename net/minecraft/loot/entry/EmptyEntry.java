/*    */ package net.minecraft.loot.entry;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ 
/*    */ public class EmptyEntry extends LeafEntry {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addLeafFields(instance).apply((Applicative)instance, EmptyEntry::new));
/*    */   } public static final MapCodec<EmptyEntry> CODEC;
/*    */   private EmptyEntry(int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) {
/* 16 */     super(weight, quality, conditions, functions);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootPoolEntryType getType() {
/* 21 */     return LootPoolEntryTypes.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) {}
/*    */ 
/*    */   
/*    */   public static LeafEntry.Builder<?> builder() {
/* 29 */     return builder(EmptyEntry::new);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\EmptyEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */