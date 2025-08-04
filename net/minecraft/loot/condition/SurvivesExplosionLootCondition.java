/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Set;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SurvivesExplosionLootCondition
/*    */   implements LootCondition
/*    */ {
/*    */   private static final SurvivesExplosionLootCondition INSTANCE = new SurvivesExplosionLootCondition();
/*    */   public static final MapCodec<SurvivesExplosionLootCondition> CODEC = MapCodec.unit(INSTANCE);
/*    */   
/*    */   public LootConditionType getType() {
/* 19 */     return LootConditionTypes.SURVIVES_EXPLOSION;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 24 */     return Set.of(LootContextParameters.EXPLOSION_RADIUS);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 28 */     Float float_ = (Float)lootContext.get(LootContextParameters.EXPLOSION_RADIUS);
/* 29 */     if (float_ != null) {
/* 30 */       Random random = lootContext.getRandom();
/* 31 */       float f = 1.0F / float_.floatValue();
/* 32 */       return (random.nextFloat() <= f);
/*    */     } 
/* 34 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public static LootCondition.Builder builder() {
/* 39 */     return () -> INSTANCE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\SurvivesExplosionLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */