/*    */ package net.minecraft.world.gen.structure;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.structure.NetherFossilGenerator;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesHolder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.chunk.VerticalBlockSample;
/*    */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*    */ 
/*    */ public class NetherFossilStructure extends Structure {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)configCodecBuilder(instance), (App)HeightProvider.CODEC.fieldOf("height").forGetter(())).apply((Applicative)instance, NetherFossilStructure::new));
/*    */   }
/*    */   public static final MapCodec<NetherFossilStructure> CODEC;
/*    */   public final HeightProvider height;
/*    */   
/*    */   public NetherFossilStructure(Structure.Config config, HeightProvider height) {
/* 25 */     super(config);
/* 26 */     this.height = height;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 31 */     ChunkRandom chunkRandom = context.random();
/* 32 */     int i = context.chunkPos().getStartX() + chunkRandom.nextInt(16);
/* 33 */     int j = context.chunkPos().getStartZ() + chunkRandom.nextInt(16);
/* 34 */     int k = context.chunkGenerator().getSeaLevel();
/* 35 */     HeightContext heightContext = new HeightContext(context.chunkGenerator(), context.world());
/* 36 */     int l = this.height.get((Random)chunkRandom, heightContext);
/* 37 */     VerticalBlockSample verticalBlockSample = context.chunkGenerator().getColumnSample(i, j, context.world(), context.noiseConfig());
/* 38 */     BlockPos.Mutable mutable = new BlockPos.Mutable(i, l, j);
/*    */     
/* 40 */     while (l > k) {
/* 41 */       BlockState blockState = verticalBlockSample.getState(l);
/* 42 */       BlockState blockState2 = verticalBlockSample.getState(--l);
/* 43 */       if (blockState.isAir() && (blockState2.isOf(Blocks.SOUL_SAND) || blockState2.isSideSolidFullSquare((BlockView)EmptyBlockView.INSTANCE, (BlockPos)mutable.setY(l), Direction.UP))) {
/*    */         break;
/*    */       }
/*    */     } 
/*    */     
/* 48 */     if (l <= k) {
/* 49 */       return Optional.empty();
/*    */     }
/* 51 */     BlockPos blockPos = new BlockPos(i, l, j);
/*    */     
/* 53 */     return Optional.of(new Structure.StructurePosition(blockPos, holder -> NetherFossilGenerator.addPieces(collector.structureTemplateManager(), (StructurePiecesHolder)holder, (Random)chunkRandom, blockPos)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 60 */     return StructureType.NETHER_FOSSIL;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\NetherFossilStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */