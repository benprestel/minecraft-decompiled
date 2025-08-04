/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Set;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KilledByPlayerLootCondition
/*    */   implements LootCondition
/*    */ {
/*    */   private static final KilledByPlayerLootCondition INSTANCE = new KilledByPlayerLootCondition();
/*    */   public static final MapCodec<KilledByPlayerLootCondition> CODEC = MapCodec.unit(INSTANCE);
/*    */   
/*    */   public LootConditionType getType() {
/* 18 */     return LootConditionTypes.KILLED_BY_PLAYER;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 23 */     return Set.of(LootContextParameters.LAST_DAMAGE_PLAYER);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 27 */     return lootContext.hasParameter(LootContextParameters.LAST_DAMAGE_PLAYER);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder() {
/* 31 */     return () -> INSTANCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\KilledByPlayerLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */