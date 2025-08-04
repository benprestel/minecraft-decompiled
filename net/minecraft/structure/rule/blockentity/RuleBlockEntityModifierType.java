/*    */ package net.minecraft.structure.rule.blockentity;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface RuleBlockEntityModifierType<P extends RuleBlockEntityModifier> {
/*    */   public static final RuleBlockEntityModifierType<ClearRuleBlockEntityModifier> CLEAR = register("clear", ClearRuleBlockEntityModifier.CODEC);
/*    */   public static final RuleBlockEntityModifierType<PassthroughRuleBlockEntityModifier> PASSTHROUGH = register("passthrough", PassthroughRuleBlockEntityModifier.CODEC);
/*    */   public static final RuleBlockEntityModifierType<AppendStaticRuleBlockEntityModifier> APPEND_STATIC = register("append_static", AppendStaticRuleBlockEntityModifier.CODEC);
/*    */   public static final RuleBlockEntityModifierType<AppendLootRuleBlockEntityModifier> APPEND_LOOT = register("append_loot", AppendLootRuleBlockEntityModifier.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   private static <P extends RuleBlockEntityModifier> RuleBlockEntityModifierType<P> register(String id, MapCodec<P> codec) {
/* 16 */     return (RuleBlockEntityModifierType<P>)Registry.register(Registries.RULE_BLOCK_ENTITY_MODIFIER, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\blockentity\RuleBlockEntityModifierType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */