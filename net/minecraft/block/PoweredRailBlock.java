/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class PoweredRailBlock extends AbstractRailBlock {
/*     */   public static final MapCodec<PoweredRailBlock> CODEC = createCodec(PoweredRailBlock::new);
/*     */   public static final EnumProperty<RailShape> SHAPE = Properties.STRAIGHT_RAIL_SHAPE;
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   
/*     */   public MapCodec<PoweredRailBlock> getCodec() {
/*  22 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PoweredRailBlock(AbstractBlock.Settings settings) {
/*  26 */     super(true, settings);
/*  27 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)SHAPE, (Comparable)RailShape.NORTH_SOUTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */   
/*     */   protected boolean isPoweredByOtherRails(World world, BlockPos pos, BlockState state, boolean bl, int distance) {
/*  31 */     if (distance >= 8) {
/*  32 */       return false;
/*     */     }
/*  34 */     int i = pos.getX();
/*  35 */     int j = pos.getY();
/*  36 */     int k = pos.getZ();
/*  37 */     boolean bl2 = true;
/*  38 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/*  39 */     switch (null.field_11368[railShape.ordinal()]) {
/*     */       case 1:
/*  41 */         if (bl) {
/*  42 */           k++; break;
/*     */         } 
/*  44 */         k--;
/*     */         break;
/*     */       
/*     */       case 2:
/*  48 */         if (bl) {
/*  49 */           i--; break;
/*     */         } 
/*  51 */         i++;
/*     */         break;
/*     */       
/*     */       case 3:
/*  55 */         if (bl) {
/*  56 */           i--;
/*     */         } else {
/*  58 */           i++;
/*  59 */           j++;
/*  60 */           bl2 = false;
/*     */         } 
/*     */         
/*  63 */         railShape = RailShape.EAST_WEST;
/*     */         break;
/*     */       case 4:
/*  66 */         if (bl) {
/*  67 */           i--;
/*  68 */           j++;
/*  69 */           bl2 = false;
/*     */         } else {
/*  71 */           i++;
/*     */         } 
/*     */         
/*  74 */         railShape = RailShape.EAST_WEST;
/*     */         break;
/*     */       case 5:
/*  77 */         if (bl) {
/*  78 */           k++;
/*     */         } else {
/*  80 */           k--;
/*  81 */           j++;
/*  82 */           bl2 = false;
/*     */         } 
/*     */         
/*  85 */         railShape = RailShape.NORTH_SOUTH;
/*     */         break;
/*     */       case 6:
/*  88 */         if (bl) {
/*  89 */           k++;
/*  90 */           j++;
/*  91 */           bl2 = false;
/*     */         } else {
/*  93 */           k--;
/*     */         } 
/*     */         
/*  96 */         railShape = RailShape.NORTH_SOUTH;
/*     */         break;
/*     */     } 
/*  99 */     if (isPoweredByOtherRails(world, new BlockPos(i, j, k), bl, distance, railShape))
/* 100 */       return true; 
/* 101 */     return (bl2 && isPoweredByOtherRails(world, new BlockPos(i, j - 1, k), bl, distance, railShape));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isPoweredByOtherRails(World world, BlockPos pos, boolean bl, int distance, RailShape shape) {
/* 106 */     BlockState blockState = world.getBlockState(pos);
/* 107 */     if (!blockState.isOf(this)) {
/* 108 */       return false;
/*     */     }
/* 110 */     RailShape railShape = (RailShape)blockState.get((Property)SHAPE);
/* 111 */     if (shape == RailShape.EAST_WEST && (railShape == RailShape.NORTH_SOUTH || railShape == RailShape.ASCENDING_NORTH || railShape == RailShape.ASCENDING_SOUTH))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       return false; } 
/*     */     if (shape == RailShape.NORTH_SOUTH && (railShape == RailShape.EAST_WEST || railShape == RailShape.ASCENDING_EAST || railShape == RailShape.ASCENDING_WEST))
/*     */       return false; 
/*     */     if (((Boolean)blockState.get((Property)POWERED)).booleanValue())
/*     */       return world.isReceivingRedstonePower(pos) ? true : isPoweredByOtherRails(world, pos, blockState, bl, distance + 1); 
/*     */     return false;
/*     */   } protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) {
/* 129 */     boolean bl = ((Boolean)state.get((Property)POWERED)).booleanValue();
/* 130 */     boolean bl2 = (world.isReceivingRedstonePower(pos) || isPoweredByOtherRails(world, pos, state, true, 0) || isPoweredByOtherRails(world, pos, state, false, 0));
/*     */ 
/*     */     
/* 133 */     if (bl2 != bl) {
/* 134 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl2)), 3);
/* 135 */       world.updateNeighbors(pos.down(), this);
/* 136 */       if (((RailShape)state.get((Property)SHAPE)).isAscending()) {
/* 137 */         world.updateNeighbors(pos.up(), this);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Property<RailShape> getShapeProperty() {
/* 144 */     return (Property<RailShape>)SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 149 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 150 */     RailShape railShape2 = rotateShape(railShape, rotation);
/* 151 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 156 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 157 */     RailShape railShape2 = mirrorShape(railShape, mirror);
/* 158 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 163 */     builder.add(new Property[] { (Property)SHAPE, (Property)POWERED, (Property)WATERLOGGED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PoweredRailBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */