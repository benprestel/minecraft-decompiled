/*    */ package net.minecraft.structure.processor;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class GravityStructureProcessor extends StructureProcessor {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Heightmap.Type.CODEC.fieldOf("heightmap").orElse(Heightmap.Type.WORLD_SURFACE_WG).forGetter(()), (App)Codec.INT.fieldOf("offset").orElse(Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, GravityStructureProcessor::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<GravityStructureProcessor> CODEC;
/*    */   
/*    */   private final Heightmap.Type heightmap;
/*    */   private final int offset;
/*    */   
/*    */   public GravityStructureProcessor(Heightmap.Type heightmap, int offset) {
/* 26 */     this.heightmap = heightmap;
/* 27 */     this.offset = offset;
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
/*    */   @Nullable
/*    */   public StructureTemplate.StructureBlockInfo process(WorldView world, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo originalBlockInfo, StructureTemplate.StructureBlockInfo currentBlockInfo, StructurePlacementData data) {
/*    */     Heightmap.Type type;
/* 41 */     if (world instanceof net.minecraft.server.world.ServerWorld) {
/* 42 */       if (this.heightmap == Heightmap.Type.WORLD_SURFACE_WG) {
/* 43 */         type = Heightmap.Type.WORLD_SURFACE;
/* 44 */       } else if (this.heightmap == Heightmap.Type.OCEAN_FLOOR_WG) {
/* 45 */         type = Heightmap.Type.OCEAN_FLOOR;
/*    */       } else {
/* 47 */         type = this.heightmap;
/*    */       } 
/*    */     } else {
/* 50 */       type = this.heightmap;
/*    */     } 
/*    */     
/* 53 */     BlockPos blockPos = currentBlockInfo.pos();
/* 54 */     int i = world.getTopY(type, blockPos.getX(), blockPos.getZ()) + this.offset;
/* 55 */     int j = originalBlockInfo.pos().getY();
/* 56 */     return new StructureTemplate.StructureBlockInfo(new BlockPos(blockPos.getX(), i + j, blockPos.getZ()), currentBlockInfo.state(), currentBlockInfo.nbt());
/*    */   }
/*    */ 
/*    */   
/*    */   protected StructureProcessorType<?> getType() {
/* 61 */     return StructureProcessorType.GRAVITY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\processor\GravityStructureProcessor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */