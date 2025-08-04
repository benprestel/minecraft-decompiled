/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ 
/*    */ public class HeightRangePlacementModifier extends PlacementModifier {
/*    */   static {
/* 16 */     MODIFIER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)HeightProvider.CODEC.fieldOf("height").forGetter(())).apply((Applicative)instance, HeightRangePlacementModifier::new));
/*    */   }
/*    */   public static final MapCodec<HeightRangePlacementModifier> MODIFIER_CODEC;
/*    */   private final HeightProvider height;
/*    */   
/*    */   private HeightRangePlacementModifier(HeightProvider height) {
/* 22 */     this.height = height;
/*    */   }
/*    */   
/*    */   public static HeightRangePlacementModifier of(HeightProvider height) {
/* 26 */     return new HeightRangePlacementModifier(height);
/*    */   }
/*    */   
/*    */   public static HeightRangePlacementModifier uniform(YOffset minOffset, YOffset maxOffset) {
/* 30 */     return of((HeightProvider)UniformHeightProvider.create(minOffset, maxOffset));
/*    */   }
/*    */   
/*    */   public static HeightRangePlacementModifier trapezoid(YOffset minOffset, YOffset maxOffset) {
/* 34 */     return of((HeightProvider)TrapezoidHeightProvider.create(minOffset, maxOffset));
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 39 */     return Stream.of(pos.withY(this.height.get(random, (HeightContext)context)));
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 44 */     return PlacementModifierType.HEIGHT_RANGE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\HeightRangePlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */