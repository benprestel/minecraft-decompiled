/*    */ package net.minecraft.world.gen.feature;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.EndGatewayBlockEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class EndGatewayFeature extends Feature<EndGatewayFeatureConfig> {
/*    */   public EndGatewayFeature(Codec<EndGatewayFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<EndGatewayFeatureConfig> context) {
/* 17 */     BlockPos blockPos = context.getOrigin();
/* 18 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 19 */     EndGatewayFeatureConfig endGatewayFeatureConfig = (EndGatewayFeatureConfig)context.getConfig();
/*    */     
/* 21 */     for (Iterator<BlockPos> iterator = BlockPos.iterate(blockPos.add(-1, -2, -1), blockPos.add(1, 2, 1)).iterator(); iterator.hasNext(); ) { BlockPos blockPos2 = iterator.next();
/* 22 */       boolean bl = (blockPos2.getX() == blockPos.getX());
/* 23 */       boolean bl2 = (blockPos2.getY() == blockPos.getY());
/* 24 */       boolean bl3 = (blockPos2.getZ() == blockPos.getZ());
/* 25 */       boolean bl4 = (Math.abs(blockPos2.getY() - blockPos.getY()) == 2);
/* 26 */       if (bl && bl2 && bl3) {
/* 27 */         BlockPos blockPos3 = blockPos2.toImmutable();
/* 28 */         setBlockState((ModifiableWorld)structureWorldAccess, blockPos3, Blocks.END_GATEWAY.getDefaultState());
/* 29 */         endGatewayFeatureConfig.getExitPos().ifPresent(pos -> {
/*    */               BlockEntity blockEntity = structureWorldAccess.getBlockEntity(blockPos); if (blockEntity instanceof EndGatewayBlockEntity) {
/*    */                 EndGatewayBlockEntity endGatewayBlockEntity = (EndGatewayBlockEntity)blockEntity; endGatewayBlockEntity.setExitPortalPos(pos, endGatewayFeatureConfig.isExact());
/*    */               } 
/*    */             }); continue;
/* 34 */       }  if (bl2) {
/* 35 */         setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.AIR.getDefaultState()); continue;
/* 36 */       }  if (bl4 && bl && bl3) {
/* 37 */         setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.BEDROCK.getDefaultState()); continue;
/* 38 */       }  if ((!bl && !bl3) || bl4) {
/*    */ 
/*    */         
/* 41 */         setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.AIR.getDefaultState()); continue;
/*    */       } 
/*    */       setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.BEDROCK.getDefaultState()); }
/*    */     
/* 45 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndGatewayFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */