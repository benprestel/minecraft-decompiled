/*    */ package net.minecraft.structure.rule.blockentity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ 
/*    */ public class AppendStaticRuleBlockEntityModifier implements RuleBlockEntityModifier {
/*    */   public static final MapCodec<AppendStaticRuleBlockEntityModifier> CODEC;
/*    */   
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)NbtCompound.CODEC.fieldOf("data").forGetter(())).apply((Applicative)instance, AppendStaticRuleBlockEntityModifier::new));
/*    */   }
/*    */   private final NbtCompound nbt;
/*    */   
/*    */   public AppendStaticRuleBlockEntityModifier(NbtCompound nbt) {
/* 16 */     this.nbt = nbt;
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtCompound modifyBlockEntityNbt(Random random, @Nullable NbtCompound nbt) {
/* 21 */     return (nbt == null) ? this.nbt.copy() : nbt.copyFrom(this.nbt);
/*    */   }
/*    */ 
/*    */   
/*    */   public RuleBlockEntityModifierType<?> getType() {
/* 26 */     return RuleBlockEntityModifierType.APPEND_STATIC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\rule\blockentity\AppendStaticRuleBlockEntityModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */