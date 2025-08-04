/*    */ package net.minecraft.structure.processor;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.structure.rule.AlwaysTruePosRuleTest;
/*    */ import net.minecraft.structure.rule.PosRuleTest;
/*    */ import net.minecraft.structure.rule.RuleTest;
/*    */ import net.minecraft.structure.rule.blockentity.PassthroughRuleBlockEntityModifier;
/*    */ import net.minecraft.structure.rule.blockentity.RuleBlockEntityModifier;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class StructureProcessorRule {
/* 19 */   public static final PassthroughRuleBlockEntityModifier DEFAULT_BLOCK_ENTITY_MODIFIER = PassthroughRuleBlockEntityModifier.INSTANCE; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RuleTest.TYPE_CODEC.fieldOf("input_predicate").forGetter(()), (App)RuleTest.TYPE_CODEC.fieldOf("location_predicate").forGetter(()), (App)PosRuleTest.BASE_CODEC.lenientOptionalFieldOf("position_predicate", AlwaysTruePosRuleTest.INSTANCE).forGetter(()), (App)BlockState.CODEC.fieldOf("output_state").forGetter(()), (App)RuleBlockEntityModifier.TYPE_CODEC.lenientOptionalFieldOf("block_entity_modifier", DEFAULT_BLOCK_ENTITY_MODIFIER).forGetter(())).apply((Applicative)instance, StructureProcessorRule::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<StructureProcessorRule> CODEC;
/*    */   
/*    */   private final RuleTest inputPredicate;
/*    */   
/*    */   private final RuleTest locationPredicate;
/*    */   
/*    */   private final PosRuleTest positionPredicate;
/*    */   
/*    */   private final BlockState outputState;
/*    */   
/*    */   private final RuleBlockEntityModifier blockEntityModifier;
/*    */ 
/*    */   
/*    */   public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, BlockState state) {
/* 37 */     this(inputPredicate, locationPredicate, (PosRuleTest)AlwaysTruePosRuleTest.INSTANCE, state);
/*    */   }
/*    */   
/*    */   public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, PosRuleTest positionPredicate, BlockState state) {
/* 41 */     this(inputPredicate, locationPredicate, positionPredicate, state, (RuleBlockEntityModifier)DEFAULT_BLOCK_ENTITY_MODIFIER);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, PosRuleTest positionPredicate, BlockState outputState, RuleBlockEntityModifier blockEntityModifier) {
/* 47 */     this.inputPredicate = inputPredicate;
/* 48 */     this.locationPredicate = locationPredicate;
/* 49 */     this.positionPredicate = positionPredicate;
/* 50 */     this.outputState = outputState;
/* 51 */     this.blockEntityModifier = blockEntityModifier;
/*    */   }
/*    */   
/*    */   public boolean test(BlockState input, BlockState currentState, BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) {
/* 55 */     return (this.inputPredicate.test(input, random) && this.locationPredicate.test(currentState, random) && this.positionPredicate.test(originalPos, currentPos, pivot, random));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockState getOutputState() {
/* 61 */     return this.outputState;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public NbtCompound getOutputNbt(Random random, @Nullable NbtCompound nbt) {
/* 66 */     return this.blockEntityModifier.modifyBlockEntityNbt(random, nbt);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\StructureProcessorRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */