/*    */ package net.minecraft.structure.rule.blockentity;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PassthroughRuleBlockEntityModifier
/*    */   implements RuleBlockEntityModifier {
/*    */   public static final PassthroughRuleBlockEntityModifier INSTANCE = new PassthroughRuleBlockEntityModifier();
/*    */   public static final MapCodec<PassthroughRuleBlockEntityModifier> CODEC = MapCodec.unit(INSTANCE);
/*    */   
/*    */   @Nullable
/*    */   public NbtCompound modifyBlockEntityNbt(Random random, @Nullable NbtCompound nbt) {
/* 15 */     return nbt;
/*    */   }
/*    */ 
/*    */   
/*    */   public RuleBlockEntityModifierType<?> getType() {
/* 20 */     return RuleBlockEntityModifierType.PASSTHROUGH;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\blockentity\PassthroughRuleBlockEntityModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */