/*    */ package net.minecraft.world.gen.feature;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.WallTorchBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class EndPortalFeature extends Feature<DefaultFeatureConfig> {
/*    */   public static final int field_31503 = 4;
/*    */   public static final int field_31504 = 4;
/*    */   public static final int field_31505 = 1;
/*    */   
/*    */   public static BlockPos offsetOrigin(BlockPos pos) {
/* 20 */     return ORIGIN.add((Vec3i)pos);
/*    */   }
/*    */   public static final float field_31506 = 0.5F; private static final BlockPos ORIGIN = BlockPos.ORIGIN; private final boolean open;
/*    */   public EndPortalFeature(boolean open) {
/* 24 */     super(DefaultFeatureConfig.CODEC);
/* 25 */     this.open = open;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 30 */     BlockPos blockPos = context.getOrigin();
/* 31 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*    */     
/* 33 */     for (BlockPos blockPos2 : BlockPos.iterate(new BlockPos(blockPos.getX() - 4, blockPos.getY() - 1, blockPos.getZ() - 4), new BlockPos(blockPos.getX() + 4, blockPos.getY() + 32, blockPos.getZ() + 4))) {
/*    */ 
/*    */       
/* 36 */       boolean bl = blockPos2.isWithinDistance((Vec3i)blockPos, 2.5D);
/* 37 */       if (bl || blockPos2.isWithinDistance((Vec3i)blockPos, 3.5D)) {
/* 38 */         if (blockPos2.getY() < blockPos.getY()) {
/* 39 */           if (bl) {
/* 40 */             setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.BEDROCK.getDefaultState()); continue;
/* 41 */           }  if (blockPos2.getY() < blockPos.getY()) {
/* 42 */             if (this.open) {
/* 43 */               place(structureWorldAccess, blockPos2, Blocks.END_STONE); continue;
/*    */             } 
/* 45 */             setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.END_STONE.getDefaultState());
/*    */           }  continue;
/*    */         } 
/* 48 */         if (blockPos2.getY() > blockPos.getY()) {
/* 49 */           if (this.open) {
/* 50 */             place(structureWorldAccess, blockPos2, Blocks.AIR); continue;
/*    */           } 
/* 52 */           setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.AIR.getDefaultState()); continue;
/*    */         } 
/* 54 */         if (!bl) {
/* 55 */           setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.BEDROCK.getDefaultState()); continue;
/* 56 */         }  if (this.open) {
/* 57 */           place(structureWorldAccess, new BlockPos((Vec3i)blockPos2), Blocks.END_PORTAL); continue;
/*    */         } 
/* 59 */         setBlockState((ModifiableWorld)structureWorldAccess, new BlockPos((Vec3i)blockPos2), Blocks.AIR.getDefaultState());
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 64 */     for (int i = 0; i < 4; i++) {
/* 65 */       setBlockState((ModifiableWorld)structureWorldAccess, blockPos.up(i), Blocks.BEDROCK.getDefaultState());
/*    */     }
/*    */     
/* 68 */     BlockPos blockPos3 = blockPos.up(2);
/*    */     
/* 70 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 71 */       setBlockState((ModifiableWorld)structureWorldAccess, blockPos3.offset(direction), (BlockState)Blocks.WALL_TORCH.getDefaultState().with((Property)WallTorchBlock.FACING, (Comparable)direction));
/*    */     }
/*    */     
/* 74 */     return true;
/*    */   }
/*    */   
/*    */   private void place(StructureWorldAccess world, BlockPos pos, Block block) {
/* 78 */     if (!world.getBlockState(pos).isOf(block)) {
/* 79 */       world.breakBlock(pos, true, null);
/* 80 */       setBlockState((ModifiableWorld)world, pos, block.getDefaultState());
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndPortalFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */