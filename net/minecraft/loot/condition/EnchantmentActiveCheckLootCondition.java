/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ 
/*    */ public final class EnchantmentActiveCheckLootCondition extends Record implements LootCondition {
/*    */   private final boolean active;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("active").forGetter(EnchantmentActiveCheckLootCondition::active)).apply((Applicative)instance, EnchantmentActiveCheckLootCondition::new));
/*    */   }
/*    */   public static final MapCodec<EnchantmentActiveCheckLootCondition> CODEC;
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 18 */     return (((Boolean)lootContext.getOrThrow(LootContextParameters.ENCHANTMENT_ACTIVE)).booleanValue() == this.active);
/*    */   }
/*    */ 
/*    */   
/*    */   public LootConditionType getType() {
/* 23 */     return LootConditionTypes.ENCHANTMENT_ACTIVE_CHECK;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 28 */     return Set.of(LootContextParameters.ENCHANTMENT_ACTIVE);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder requireActive() {
/* 32 */     return () -> new EnchantmentActiveCheckLootCondition(true);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder requireInactive() {
/* 36 */     return () -> new EnchantmentActiveCheckLootCondition(false);
/*    */   }
/*    */   
/*    */   public EnchantmentActiveCheckLootCondition(boolean bl) {
/*    */     this.active = bl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/EnchantmentActiveCheckLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean active() {
/*    */     return this.active;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\EnchantmentActiveCheckLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */