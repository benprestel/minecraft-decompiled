/*    */ package net.minecraft.data.loottable.rebalance;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.loottable.LootTableProvider;
/*    */ import net.minecraft.loot.context.LootContextTypes;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ 
/*    */ public class TradeRebalanceLootTableProviders {
/*    */   public static LootTableProvider createTradeRebalanceProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 13 */     return new LootTableProvider(output, 
/* 14 */         Set.of(), List.of(new LootTableProvider.LootTypeGenerator(TradeRebalanceChestLootTableGenerator::new, LootContextTypes.CHEST)), registriesFuture);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\rebalance\TradeRebalanceLootTableProviders.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */