/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class ExplosionDecayLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).apply((Applicative)instance, ExplosionDecayLootFunction::new));
/*    */   }
/*    */   public static final MapCodec<ExplosionDecayLootFunction> CODEC;
/*    */   private ExplosionDecayLootFunction(List<LootCondition> conditions) {
/* 18 */     super(conditions);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<ExplosionDecayLootFunction> getType() {
/* 23 */     return LootFunctionTypes.EXPLOSION_DECAY;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 28 */     Float float_ = (Float)context.get(LootContextParameters.EXPLOSION_RADIUS);
/* 29 */     if (float_ != null) {
/* 30 */       Random random = context.getRandom();
/* 31 */       float f = 1.0F / float_.floatValue();
/* 32 */       int i = stack.getCount();
/* 33 */       int j = 0;
/*    */       
/* 35 */       for (int k = 0; k < i; k++) {
/* 36 */         if (random.nextFloat() <= f) {
/* 37 */           j++;
/*    */         }
/*    */       } 
/*    */       
/* 41 */       stack.setCount(j);
/*    */     } 
/*    */     
/* 44 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder() {
/* 48 */     return builder(ExplosionDecayLootFunction::new);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ExplosionDecayLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */