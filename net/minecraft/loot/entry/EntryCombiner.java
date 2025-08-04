/*    */ package net.minecraft.loot.entry;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.loot.LootChoice;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ interface EntryCombiner
/*    */ {
/*    */   public static final EntryCombiner ALWAYS_FALSE = (context, choiceConsumer) -> false;
/*    */   public static final EntryCombiner ALWAYS_TRUE = (context, choiceConsumer) -> true;
/*    */   
/*    */   default EntryCombiner and(EntryCombiner other) {
/* 16 */     Objects.requireNonNull(other);
/* 17 */     return (context, lootChoiceExpander) -> (expand(context, lootChoiceExpander) && entryCombiner.expand(context, lootChoiceExpander));
/*    */   }
/*    */   
/*    */   default EntryCombiner or(EntryCombiner other) {
/* 21 */     Objects.requireNonNull(other);
/* 22 */     return (context, lootChoiceExpander) -> (expand(context, lootChoiceExpander) || entryCombiner.expand(context, lootChoiceExpander));
/*    */   }
/*    */   
/*    */   boolean expand(LootContext paramLootContext, Consumer<LootChoice> paramConsumer);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\entry\EntryCombiner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */