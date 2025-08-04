/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class SetDamageLootFunction extends ConditionalLootFunction {
/* 21 */   private static final Logger LOGGER = LogUtils.getLogger(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("damage").forGetter(()), (App)Codec.BOOL.fieldOf("add").orElse(Boolean.valueOf(false)).forGetter(()))).apply((Applicative)instance, SetDamageLootFunction::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<SetDamageLootFunction> CODEC;
/*    */   
/*    */   private final LootNumberProvider durabilityRange;
/*    */   
/*    */   private final boolean add;
/*    */ 
/*    */   
/*    */   private SetDamageLootFunction(List<LootCondition> conditions, LootNumberProvider durabilityRange, boolean add) {
/* 34 */     super(conditions);
/* 35 */     this.durabilityRange = durabilityRange;
/* 36 */     this.add = add;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<SetDamageLootFunction> getType() {
/* 41 */     return LootFunctionTypes.SET_DAMAGE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 46 */     return this.durabilityRange.getAllowedParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 51 */     if (stack.isDamageable()) {
/* 52 */       int i = stack.getMaxDamage();
/* 53 */       float f = this.add ? (1.0F - stack.getDamage() / i) : 0.0F;
/* 54 */       float g = 1.0F - MathHelper.clamp(this.durabilityRange.nextFloat(context) + f, 0.0F, 1.0F);
/* 55 */       stack.setDamage(MathHelper.floor(g * i));
/*    */     } else {
/* 57 */       LOGGER.warn("Couldn't set damage of loot item {}", stack);
/*    */     } 
/*    */     
/* 60 */     return stack;
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider durabilityRange) {
/* 64 */     return builder(conditions -> new SetDamageLootFunction(conditions, lootNumberProvider, false));
/*    */   }
/*    */   
/*    */   public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider durabilityRange, boolean add) {
/* 68 */     return builder(conditions -> new SetDamageLootFunction(conditions, lootNumberProvider, bl));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetDamageLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */