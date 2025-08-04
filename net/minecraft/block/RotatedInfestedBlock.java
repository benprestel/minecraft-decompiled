/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ 
/*    */ public class RotatedInfestedBlock extends InfestedBlock {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("host").forGetter(InfestedBlock::getRegularBlock), (App)createSettingsCodec()).apply((Applicative)instance, RotatedInfestedBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<RotatedInfestedBlock> CODEC;
/*    */   
/*    */   public MapCodec<RotatedInfestedBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RotatedInfestedBlock(Block block, AbstractBlock.Settings settings) {
/* 23 */     super(block, settings);
/* 24 */     setDefaultState((BlockState)getDefaultState().with((Property)PillarBlock.AXIS, (Comparable)Direction.Axis.Y));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 29 */     return PillarBlock.changeRotation(state, rotation);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 34 */     builder.add(new Property[] { (Property)PillarBlock.AXIS });
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 39 */     return (BlockState)getDefaultState().with((Property)PillarBlock.AXIS, (Comparable)ctx.getSide().getAxis());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RotatedInfestedBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */