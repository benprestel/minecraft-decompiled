/*    */ package net.minecraft.structure.pool;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Collections;
/*    */ import java.util.List;
/*    */ import net.minecraft.structure.StructureLiquidSettings;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.structure.StructureTemplateManager;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class EmptyPoolElement
/*    */   extends StructurePoolElement {
/* 20 */   public static final MapCodec<EmptyPoolElement> CODEC = MapCodec.unit(() -> INSTANCE); public static final EmptyPoolElement INSTANCE = new EmptyPoolElement();
/*    */ 
/*    */   
/*    */   private EmptyPoolElement() {
/* 24 */     super(StructurePool.Projection.TERRAIN_MATCHING);
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3i getStart(StructureTemplateManager structureTemplateManager, BlockRotation rotation) {
/* 29 */     return Vec3i.ZERO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<StructureTemplate.JigsawBlockInfo> getStructureBlockInfos(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, Random random) {
/* 36 */     return Collections.emptyList();
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation) {
/* 41 */     throw new IllegalStateException("Invalid call to EmtyPoolElement.getBoundingBox, filter me!");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean generate(StructureTemplateManager structureTemplateManager, StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, BlockPos pos, BlockPos pivot, BlockRotation rotation, BlockBox box, Random random, StructureLiquidSettings liquidSettings, boolean keepJigsaws) {
/* 58 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public StructurePoolElementType<?> getType() {
/* 63 */     return StructurePoolElementType.EMPTY_POOL_ELEMENT;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 67 */     return "Empty";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\EmptyPoolElement.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */