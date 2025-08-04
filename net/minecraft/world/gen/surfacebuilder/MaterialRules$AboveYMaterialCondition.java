/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.util.dynamic.CodecHolder;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class AboveYMaterialCondition
/*     */   extends Record
/*     */   implements MaterialRules.MaterialCondition
/*     */ {
/*     */   final YOffset anchor;
/*     */   final int surfaceDepthMultiplier;
/*     */   final boolean addStoneDepth;
/*     */   static final CodecHolder<AboveYMaterialCondition> CODEC;
/*     */   
/*     */   static {
/* 139 */     CODEC = CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("anchor").forGetter(AboveYMaterialCondition::anchor), (App)Codec.intRange(-20, 20).fieldOf("surface_depth_multiplier").forGetter(AboveYMaterialCondition::surfaceDepthMultiplier), (App)Codec.BOOL.fieldOf("add_stone_depth").forGetter(AboveYMaterialCondition::addStoneDepth)).apply((Applicative)instance, AboveYMaterialCondition::new)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CodecHolder<? extends MaterialRules.MaterialCondition> codec() {
/* 150 */     return (CodecHolder)CODEC;
/*     */   }
/*     */   
/*     */   class AboveYPredicate
/*     */     extends MaterialRules.FullLazyAbstractPredicate {
/*     */     AboveYPredicate(MaterialRules.AboveYMaterialCondition aboveYMaterialCondition, MaterialRules.MaterialRuleContext materialRuleContext) {
/* 156 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean test() {
/* 161 */       return (this.context.blockY + (this.field_35268.addStoneDepth ? this.context.stoneDepthAbove : 0) >= this.field_35268.anchor.getY(this.context.heightContext) + this.context.runDepth * this.field_35268.surfaceDepthMultiplier);
/*     */     }
/*     */   }
/*     */   
/*     */   public MaterialRules.BooleanSupplier apply(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 166 */     return new AboveYPredicate(this, materialRuleContext);
/*     */   }
/*     */   
/*     */   AboveYMaterialCondition(YOffset yOffset, int i, boolean bl) {
/*     */     this.anchor = yOffset;
/*     */     this.surfaceDepthMultiplier = i;
/*     */     this.addStoneDepth = bl;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/gen/surfacebuilder/MaterialRules$AboveYMaterialCondition;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public YOffset anchor() {
/*     */     return this.anchor;
/*     */   }
/*     */   
/*     */   public int surfaceDepthMultiplier() {
/*     */     return this.surfaceDepthMultiplier;
/*     */   }
/*     */   
/*     */   public boolean addStoneDepth() {
/*     */     return this.addStoneDepth;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\MaterialRules$AboveYMaterialCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */