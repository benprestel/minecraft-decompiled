/*    */ package net.minecraft.world.gen.blockpredicate;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ class MatchingFluidsBlockPredicate extends OffsetPredicate {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> registerOffsetField(instance).and((App)RegistryCodecs.entryList(RegistryKeys.FLUID).fieldOf("fluids").forGetter(())).apply((Applicative)instance, MatchingFluidsBlockPredicate::new));
/*    */   }
/*    */   private final RegistryEntryList<Fluid> fluids;
/*    */   public static final MapCodec<MatchingFluidsBlockPredicate> CODEC;
/*    */   
/*    */   public MatchingFluidsBlockPredicate(Vec3i offset, RegistryEntryList<Fluid> fluids) {
/* 21 */     super(offset);
/* 22 */     this.fluids = fluids;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean test(BlockState state) {
/* 27 */     return state.getFluidState().isIn(this.fluids);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPredicateType<?> getType() {
/* 32 */     return BlockPredicateType.MATCHING_FLUIDS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\blockpredicate\MatchingFluidsBlockPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */