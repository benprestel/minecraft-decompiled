/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ 
/*    */ public class FixedPlacementModifier extends PlacementModifier {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockPos.CODEC.listOf().fieldOf("positions").forGetter(())).apply((Applicative)instance, FixedPlacementModifier::new));
/*    */   }
/*    */   public static final MapCodec<FixedPlacementModifier> CODEC;
/*    */   private final List<BlockPos> positions;
/*    */   
/*    */   public static FixedPlacementModifier of(BlockPos... positions) {
/* 20 */     return new FixedPlacementModifier(List.of(positions));
/*    */   }
/*    */   
/*    */   private FixedPlacementModifier(List<BlockPos> positions) {
/* 24 */     this.positions = positions;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 29 */     int i = ChunkSectionPos.getSectionCoord(pos.getX());
/* 30 */     int j = ChunkSectionPos.getSectionCoord(pos.getZ());
/* 31 */     boolean bl = false;
/*    */     
/* 33 */     for (BlockPos blockPos : this.positions) {
/* 34 */       if (chunkSectionMatchesPos(i, j, blockPos)) {
/* 35 */         bl = true;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 40 */     return !bl ? Stream.empty() : this.positions.stream().filter(posx -> chunkSectionMatchesPos(i, j, posx));
/*    */   }
/*    */   
/*    */   private static boolean chunkSectionMatchesPos(int chunkSectionX, int chunkSectionZ, BlockPos pos) {
/* 44 */     return (chunkSectionX == ChunkSectionPos.getSectionCoord(pos.getX()) && chunkSectionZ == ChunkSectionPos.getSectionCoord(pos.getZ()));
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 49 */     return PlacementModifierType.FIXED_PLACEMENT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\FixedPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */