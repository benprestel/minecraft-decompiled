/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FlowerBlock extends PlantBlock implements SuspiciousStewIngredient {
/* 19 */   protected static final MapCodec<SuspiciousStewEffectsComponent> STEW_EFFECT_CODEC = SuspiciousStewEffectsComponent.CODEC.fieldOf("suspicious_stew_effects"); public static final MapCodec<FlowerBlock> CODEC; private static final VoxelShape SHAPE = Block.createColumnShape(6.0D, 0.0D, 10.0D); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)STEW_EFFECT_CODEC.forGetter(FlowerBlock::getStewEffects), (App)createSettingsCodec()).apply((Applicative)instance, FlowerBlock::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   private final SuspiciousStewEffectsComponent stewEffects;
/*    */   
/*    */   public MapCodec<? extends FlowerBlock> getCodec() {
/* 26 */     return CODEC;
/*    */   }
/*    */   
/*    */   public FlowerBlock(RegistryEntry<StatusEffect> stewEffect, float effectLengthInSeconds, AbstractBlock.Settings settings) {
/* 30 */     this(createStewEffectList(stewEffect, effectLengthInSeconds), settings);
/*    */   }
/*    */   
/*    */   public FlowerBlock(SuspiciousStewEffectsComponent stewEffects, AbstractBlock.Settings settings) {
/* 34 */     super(settings);
/* 35 */     this.stewEffects = stewEffects;
/*    */   }
/*    */   
/*    */   protected static SuspiciousStewEffectsComponent createStewEffectList(RegistryEntry<StatusEffect> effect, float effectLengthInSeconds) {
/* 39 */     return new SuspiciousStewEffectsComponent(List.of(new SuspiciousStewEffectsComponent.StewEffect(effect, MathHelper.floor(effectLengthInSeconds * 20.0F))));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 44 */     return SHAPE.offset(state.getModelOffset(pos));
/*    */   }
/*    */ 
/*    */   
/*    */   public SuspiciousStewEffectsComponent getStewEffects() {
/* 49 */     return this.stewEffects;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public StatusEffectInstance getContactEffect() {
/* 54 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FlowerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */