/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RailPlacementHelper {
/*     */   private final World world;
/*     */   private final BlockPos pos;
/*     */   private final AbstractRailBlock block;
/*     */   private BlockState state;
/*     */   private final boolean forbidCurves;
/*     */   private final List<BlockPos> neighbors;
/*     */   
/*     */   public RailPlacementHelper(World world, BlockPos pos, BlockState state) {
/*  20 */     this.neighbors = Lists.newArrayList(); this.world = world;
/*  21 */     this.pos = pos;
/*  22 */     this.state = state;
/*  23 */     this.block = (AbstractRailBlock)state.getBlock();
/*  24 */     RailShape railShape = (RailShape)state.get(this.block.getShapeProperty());
/*  25 */     this.forbidCurves = this.block.cannotMakeCurves();
/*  26 */     computeNeighbors(railShape);
/*     */   }
/*     */   
/*     */   public List<BlockPos> getNeighbors() {
/*  30 */     return this.neighbors;
/*     */   }
/*     */   
/*     */   private void computeNeighbors(RailShape shape) {
/*  34 */     this.neighbors.clear();
/*  35 */     switch (null.field_11412[shape.ordinal()]) {
/*     */       case 1:
/*  37 */         this.neighbors.add(this.pos.north());
/*  38 */         this.neighbors.add(this.pos.south());
/*     */         break;
/*     */       case 2:
/*  41 */         this.neighbors.add(this.pos.west());
/*  42 */         this.neighbors.add(this.pos.east());
/*     */         break;
/*     */       case 3:
/*  45 */         this.neighbors.add(this.pos.west());
/*  46 */         this.neighbors.add(this.pos.east().up());
/*     */         break;
/*     */       case 4:
/*  49 */         this.neighbors.add(this.pos.west().up());
/*  50 */         this.neighbors.add(this.pos.east());
/*     */         break;
/*     */       case 5:
/*  53 */         this.neighbors.add(this.pos.north().up());
/*  54 */         this.neighbors.add(this.pos.south());
/*     */         break;
/*     */       case 6:
/*  57 */         this.neighbors.add(this.pos.north());
/*  58 */         this.neighbors.add(this.pos.south().up());
/*     */         break;
/*     */       case 7:
/*  61 */         this.neighbors.add(this.pos.east());
/*  62 */         this.neighbors.add(this.pos.south());
/*     */         break;
/*     */       case 8:
/*  65 */         this.neighbors.add(this.pos.west());
/*  66 */         this.neighbors.add(this.pos.south());
/*     */         break;
/*     */       case 9:
/*  69 */         this.neighbors.add(this.pos.west());
/*  70 */         this.neighbors.add(this.pos.north());
/*     */         break;
/*     */       case 10:
/*  73 */         this.neighbors.add(this.pos.east());
/*  74 */         this.neighbors.add(this.pos.north());
/*     */         break;
/*     */     } 
/*     */   }
/*     */   private void updateNeighborPositions() {
/*  79 */     for (int i = 0; i < this.neighbors.size(); i++) {
/*  80 */       RailPlacementHelper railPlacementHelper = getNeighboringRail(this.neighbors.get(i));
/*  81 */       if (railPlacementHelper == null || !railPlacementHelper.isNeighbor(this)) {
/*     */ 
/*     */         
/*  84 */         this.neighbors.remove(i--);
/*     */       } else {
/*     */         this.neighbors.set(i, railPlacementHelper.pos);
/*     */       } 
/*     */     } 
/*     */   } private boolean isVerticallyNearRail(BlockPos pos) {
/*  90 */     return (AbstractRailBlock.isRail(this.world, pos) || AbstractRailBlock.isRail(this.world, pos.up()) || AbstractRailBlock.isRail(this.world, pos.down()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private RailPlacementHelper getNeighboringRail(BlockPos pos) {
/*  95 */     BlockPos blockPos = pos; BlockState blockState = this.world.getBlockState(blockPos);
/*  96 */     if (AbstractRailBlock.isRail(blockState)) {
/*  97 */       return new RailPlacementHelper(this.world, blockPos, blockState);
/*     */     }
/*  99 */     blockPos = pos.up();
/* 100 */     blockState = this.world.getBlockState(blockPos);
/* 101 */     if (AbstractRailBlock.isRail(blockState)) {
/* 102 */       return new RailPlacementHelper(this.world, blockPos, blockState);
/*     */     }
/* 104 */     blockPos = pos.down();
/* 105 */     blockState = this.world.getBlockState(blockPos);
/* 106 */     return AbstractRailBlock.isRail(blockState) ? new RailPlacementHelper(this.world, blockPos, blockState) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isNeighbor(RailPlacementHelper other) {
/* 112 */     return isNeighbor(other.pos);
/*     */   }
/*     */   
/*     */   private boolean isNeighbor(BlockPos pos) {
/* 116 */     for (int i = 0; i < this.neighbors.size(); i++) {
/* 117 */       BlockPos blockPos = this.neighbors.get(i);
/* 118 */       if (blockPos.getX() == pos.getX() && blockPos.getZ() == pos.getZ()) {
/* 119 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 123 */     return false;
/*     */   }
/*     */   
/*     */   protected int getNeighborCount() {
/* 127 */     int i = 0;
/*     */     
/* 129 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 130 */       if (isVerticallyNearRail(this.pos.offset(direction))) {
/* 131 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 135 */     return i;
/*     */   }
/*     */   
/*     */   private boolean canConnect(RailPlacementHelper placementHelper) {
/* 139 */     return (isNeighbor(placementHelper) || this.neighbors.size() != 2);
/*     */   }
/*     */   
/*     */   private void computeRailShape(RailPlacementHelper placementHelper) {
/* 143 */     this.neighbors.add(placementHelper.pos);
/* 144 */     BlockPos blockPos = this.pos.north();
/* 145 */     BlockPos blockPos2 = this.pos.south();
/* 146 */     BlockPos blockPos3 = this.pos.west();
/* 147 */     BlockPos blockPos4 = this.pos.east();
/* 148 */     boolean bl = isNeighbor(blockPos);
/* 149 */     boolean bl2 = isNeighbor(blockPos2);
/* 150 */     boolean bl3 = isNeighbor(blockPos3);
/* 151 */     boolean bl4 = isNeighbor(blockPos4);
/* 152 */     RailShape railShape = null;
/* 153 */     if (bl || bl2) {
/* 154 */       railShape = RailShape.NORTH_SOUTH;
/*     */     }
/*     */     
/* 157 */     if (bl3 || bl4) {
/* 158 */       railShape = RailShape.EAST_WEST;
/*     */     }
/*     */     
/* 161 */     if (!this.forbidCurves) {
/* 162 */       if (bl2 && bl4 && !bl && !bl3) {
/* 163 */         railShape = RailShape.SOUTH_EAST;
/*     */       }
/*     */       
/* 166 */       if (bl2 && bl3 && !bl && !bl4) {
/* 167 */         railShape = RailShape.SOUTH_WEST;
/*     */       }
/*     */       
/* 170 */       if (bl && bl3 && !bl2 && !bl4) {
/* 171 */         railShape = RailShape.NORTH_WEST;
/*     */       }
/*     */       
/* 174 */       if (bl && bl4 && !bl2 && !bl3) {
/* 175 */         railShape = RailShape.NORTH_EAST;
/*     */       }
/*     */     } 
/*     */     
/* 179 */     if (railShape == RailShape.NORTH_SOUTH) {
/* 180 */       if (AbstractRailBlock.isRail(this.world, blockPos.up())) {
/* 181 */         railShape = RailShape.ASCENDING_NORTH;
/*     */       }
/*     */       
/* 184 */       if (AbstractRailBlock.isRail(this.world, blockPos2.up())) {
/* 185 */         railShape = RailShape.ASCENDING_SOUTH;
/*     */       }
/*     */     } 
/*     */     
/* 189 */     if (railShape == RailShape.EAST_WEST) {
/* 190 */       if (AbstractRailBlock.isRail(this.world, blockPos4.up())) {
/* 191 */         railShape = RailShape.ASCENDING_EAST;
/*     */       }
/*     */       
/* 194 */       if (AbstractRailBlock.isRail(this.world, blockPos3.up())) {
/* 195 */         railShape = RailShape.ASCENDING_WEST;
/*     */       }
/*     */     } 
/*     */     
/* 199 */     if (railShape == null) {
/* 200 */       railShape = RailShape.NORTH_SOUTH;
/*     */     }
/*     */     
/* 203 */     this.state = (BlockState)this.state.with(this.block.getShapeProperty(), (Comparable)railShape);
/* 204 */     this.world.setBlockState(this.pos, this.state, 3);
/*     */   }
/*     */   
/*     */   private boolean canConnect(BlockPos pos) {
/* 208 */     RailPlacementHelper railPlacementHelper = getNeighboringRail(pos);
/* 209 */     if (railPlacementHelper == null) {
/* 210 */       return false;
/*     */     }
/* 212 */     railPlacementHelper.updateNeighborPositions();
/* 213 */     return railPlacementHelper.canConnect(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public RailPlacementHelper updateBlockState(boolean powered, boolean forceUpdate, RailShape railShape) {
/* 218 */     BlockPos blockPos = this.pos.north();
/* 219 */     BlockPos blockPos2 = this.pos.south();
/* 220 */     BlockPos blockPos3 = this.pos.west();
/* 221 */     BlockPos blockPos4 = this.pos.east();
/* 222 */     boolean bl = canConnect(blockPos);
/* 223 */     boolean bl2 = canConnect(blockPos2);
/* 224 */     boolean bl3 = canConnect(blockPos3);
/* 225 */     boolean bl4 = canConnect(blockPos4);
/* 226 */     RailShape railShape2 = null;
/* 227 */     boolean bl5 = (bl || bl2);
/* 228 */     boolean bl6 = (bl3 || bl4);
/* 229 */     if (bl5 && !bl6) {
/* 230 */       railShape2 = RailShape.NORTH_SOUTH;
/*     */     }
/*     */     
/* 233 */     if (bl6 && !bl5) {
/* 234 */       railShape2 = RailShape.EAST_WEST;
/*     */     }
/*     */     
/* 237 */     boolean bl7 = (bl2 && bl4);
/* 238 */     boolean bl8 = (bl2 && bl3);
/* 239 */     boolean bl9 = (bl && bl4);
/* 240 */     boolean bl10 = (bl && bl3);
/* 241 */     if (!this.forbidCurves) {
/* 242 */       if (bl7 && !bl && !bl3) {
/* 243 */         railShape2 = RailShape.SOUTH_EAST;
/*     */       }
/*     */       
/* 246 */       if (bl8 && !bl && !bl4) {
/* 247 */         railShape2 = RailShape.SOUTH_WEST;
/*     */       }
/*     */       
/* 250 */       if (bl10 && !bl2 && !bl4) {
/* 251 */         railShape2 = RailShape.NORTH_WEST;
/*     */       }
/*     */       
/* 254 */       if (bl9 && !bl2 && !bl3) {
/* 255 */         railShape2 = RailShape.NORTH_EAST;
/*     */       }
/*     */     } 
/*     */     
/* 259 */     if (railShape2 == null) {
/* 260 */       if (bl5 && bl6) {
/* 261 */         railShape2 = railShape;
/* 262 */       } else if (bl5) {
/* 263 */         railShape2 = RailShape.NORTH_SOUTH;
/* 264 */       } else if (bl6) {
/* 265 */         railShape2 = RailShape.EAST_WEST;
/*     */       } 
/*     */       
/* 268 */       if (!this.forbidCurves) {
/* 269 */         if (powered) {
/* 270 */           if (bl7) {
/* 271 */             railShape2 = RailShape.SOUTH_EAST;
/*     */           }
/*     */           
/* 274 */           if (bl8) {
/* 275 */             railShape2 = RailShape.SOUTH_WEST;
/*     */           }
/*     */           
/* 278 */           if (bl9) {
/* 279 */             railShape2 = RailShape.NORTH_EAST;
/*     */           }
/*     */           
/* 282 */           if (bl10) {
/* 283 */             railShape2 = RailShape.NORTH_WEST;
/*     */           }
/*     */         } else {
/* 286 */           if (bl10) {
/* 287 */             railShape2 = RailShape.NORTH_WEST;
/*     */           }
/*     */           
/* 290 */           if (bl9) {
/* 291 */             railShape2 = RailShape.NORTH_EAST;
/*     */           }
/*     */           
/* 294 */           if (bl8) {
/* 295 */             railShape2 = RailShape.SOUTH_WEST;
/*     */           }
/*     */           
/* 298 */           if (bl7) {
/* 299 */             railShape2 = RailShape.SOUTH_EAST;
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 305 */     if (railShape2 == RailShape.NORTH_SOUTH) {
/* 306 */       if (AbstractRailBlock.isRail(this.world, blockPos.up())) {
/* 307 */         railShape2 = RailShape.ASCENDING_NORTH;
/*     */       }
/*     */       
/* 310 */       if (AbstractRailBlock.isRail(this.world, blockPos2.up())) {
/* 311 */         railShape2 = RailShape.ASCENDING_SOUTH;
/*     */       }
/*     */     } 
/*     */     
/* 315 */     if (railShape2 == RailShape.EAST_WEST) {
/* 316 */       if (AbstractRailBlock.isRail(this.world, blockPos4.up())) {
/* 317 */         railShape2 = RailShape.ASCENDING_EAST;
/*     */       }
/*     */       
/* 320 */       if (AbstractRailBlock.isRail(this.world, blockPos3.up())) {
/* 321 */         railShape2 = RailShape.ASCENDING_WEST;
/*     */       }
/*     */     } 
/*     */     
/* 325 */     if (railShape2 == null) {
/* 326 */       railShape2 = railShape;
/*     */     }
/*     */     
/* 329 */     computeNeighbors(railShape2);
/* 330 */     this.state = (BlockState)this.state.with(this.block.getShapeProperty(), (Comparable)railShape2);
/* 331 */     if (forceUpdate || this.world.getBlockState(this.pos) != this.state) {
/* 332 */       this.world.setBlockState(this.pos, this.state, 3);
/*     */       
/* 334 */       for (int i = 0; i < this.neighbors.size(); i++) {
/* 335 */         RailPlacementHelper railPlacementHelper = getNeighboringRail(this.neighbors.get(i));
/* 336 */         if (railPlacementHelper != null) {
/* 337 */           railPlacementHelper.updateNeighborPositions();
/* 338 */           if (railPlacementHelper.canConnect(this)) {
/* 339 */             railPlacementHelper.computeRailShape(this);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 345 */     return this;
/*     */   }
/*     */   
/*     */   public BlockState getBlockState() {
/* 349 */     return this.state;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RailPlacementHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */