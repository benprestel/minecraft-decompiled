/*     */ package net.minecraft.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayDeque;
/*     */ import java.util.Deque;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.RedstoneWireBlock;
/*     */ import net.minecraft.block.enums.WireConnection;
/*     */ import net.minecraft.network.packet.s2c.custom.DebugRedstoneUpdateOrderCustomPayload;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ExperimentalRedstoneController extends RedstoneController {
/*     */   private final Deque<BlockPos> powerIncreaseQueue;
/*     */   
/*     */   public ExperimentalRedstoneController(RedstoneWireBlock redstoneWireBlock) {
/*  25 */     super(redstoneWireBlock); this.powerIncreaseQueue = new ArrayDeque<>(); this.powerDecreaseQueue = new ArrayDeque<>(); this.wireOrientationsAndPowers = (Object2IntMap<BlockPos>)new Object2IntLinkedOpenHashMap();
/*     */   }
/*     */   private final Deque<BlockPos> powerDecreaseQueue; private final Object2IntMap<BlockPos> wireOrientationsAndPowers;
/*     */   
/*     */   public void update(World world, BlockPos pos, BlockState state, @Nullable WireOrientation orientation, boolean blockAdded) {
/*  30 */     WireOrientation wireOrientation = tweakOrientation(world, orientation);
/*  31 */     propagatePowerUpdates(world, pos, wireOrientation);
/*  32 */     ObjectIterator<Object2IntMap.Entry<BlockPos>> objectIterator = this.wireOrientationsAndPowers.object2IntEntrySet().iterator();
/*     */     boolean bl;
/*  34 */     for (bl = true; objectIterator.hasNext(); bl = false) {
/*  35 */       Object2IntMap.Entry<BlockPos> entry = (Object2IntMap.Entry<BlockPos>)objectIterator.next();
/*  36 */       BlockPos blockPos = (BlockPos)entry.getKey();
/*  37 */       int i = entry.getIntValue();
/*  38 */       int j = unpackPower(i);
/*  39 */       BlockState blockState = world.getBlockState(blockPos);
/*  40 */       if (blockState.isOf((Block)this.wire) && !((Integer)blockState.get((Property)RedstoneWireBlock.POWER)).equals(Integer.valueOf(j))) {
/*  41 */         int k = 2;
/*  42 */         if (!blockAdded || !bl) {
/*  43 */           k |= 0x80;
/*     */         }
/*     */         
/*  46 */         world.setBlockState(blockPos, (BlockState)blockState.with((Property)RedstoneWireBlock.POWER, Integer.valueOf(j)), k);
/*     */       } else {
/*  48 */         objectIterator.remove();
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     update(world);
/*     */   }
/*     */   
/*     */   private void update(World world) {
/*  56 */     this.wireOrientationsAndPowers.forEach((pos, orientationAndPower) -> {
/*     */           WireOrientation wireOrientation = unpackOrientation(orientationAndPower.intValue());
/*     */           BlockState blockState = world.getBlockState(pos);
/*     */           for (Direction direction : wireOrientation.getDirectionsByPriority()) {
/*     */             if (canProvidePowerTo(blockState, direction)) {
/*     */               BlockPos blockPos = pos.offset(direction);
/*     */               BlockState blockState2 = world.getBlockState(blockPos);
/*     */               WireOrientation wireOrientation2 = wireOrientation.withFrontIfNotUp(direction);
/*     */               world.updateNeighbor(blockState2, blockPos, (Block)this.wire, wireOrientation2, false);
/*     */               if (blockState2.isSolidBlock(world, blockPos)) {
/*     */                 for (Direction direction2 : wireOrientation2.getDirectionsByPriority()) {
/*     */                   if (direction2 != direction.getOpposite()) {
/*     */                     world.updateNeighbor(blockPos.offset(direction2), (Block)this.wire, wireOrientation2.withFrontIfNotUp(direction2));
/*     */                   }
/*     */                 } 
/*     */               }
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canProvidePowerTo(BlockState wireState, Direction direction) {
/*  79 */     EnumProperty<WireConnection> enumProperty = (EnumProperty<WireConnection>)RedstoneWireBlock.DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction);
/*  80 */     return (enumProperty == null) ? ((direction == Direction.DOWN)) : ((WireConnection)wireState.get((Property)enumProperty)).isConnected();
/*     */   }
/*     */   
/*     */   private static WireOrientation tweakOrientation(World world, @Nullable WireOrientation orientation) {
/*     */     WireOrientation wireOrientation;
/*  85 */     if (orientation != null) {
/*  86 */       wireOrientation = orientation;
/*     */     } else {
/*  88 */       wireOrientation = WireOrientation.random(world.random);
/*     */     } 
/*     */     
/*  91 */     return wireOrientation.withUp(Direction.UP).withSideBias(WireOrientation.SideBias.LEFT);
/*     */   }
/*     */   
/*     */   private void propagatePowerUpdates(World world, BlockPos pos, WireOrientation orientation) {
/*  95 */     BlockState blockState = world.getBlockState(pos);
/*  96 */     if (blockState.isOf((Block)this.wire)) {
/*  97 */       updatePowerAt(pos, ((Integer)blockState.get((Property)RedstoneWireBlock.POWER)).intValue(), orientation);
/*  98 */       this.powerIncreaseQueue.add(pos);
/*     */     } else {
/* 100 */       spreadPowerUpdateToNeighbors(world, pos, 0, orientation, true);
/*     */     } 
/*     */     
/* 103 */     while (!this.powerIncreaseQueue.isEmpty()) {
/* 104 */       int n; BlockPos blockPos = this.powerIncreaseQueue.removeFirst();
/* 105 */       int i = this.wireOrientationsAndPowers.getInt(blockPos);
/* 106 */       WireOrientation wireOrientation = unpackOrientation(i);
/* 107 */       int j = unpackPower(i);
/* 108 */       int k = getStrongPowerAt(world, blockPos);
/* 109 */       int l = calculateWirePowerAt(world, blockPos);
/* 110 */       int m = Math.max(k, l);
/*     */       
/* 112 */       if (m < j) {
/* 113 */         if (k > 0 && !this.powerDecreaseQueue.contains(blockPos)) {
/* 114 */           this.powerDecreaseQueue.add(blockPos);
/*     */         }
/*     */         
/* 117 */         n = 0;
/*     */       } else {
/* 119 */         n = m;
/*     */       } 
/*     */       
/* 122 */       if (n != j) {
/* 123 */         updatePowerAt(blockPos, n, wireOrientation);
/*     */       }
/*     */       
/* 126 */       spreadPowerUpdateToNeighbors(world, blockPos, n, wireOrientation, (j > m));
/*     */     } 
/*     */     
/* 129 */     while (!this.powerDecreaseQueue.isEmpty()) {
/* 130 */       BlockPos blockPos = this.powerDecreaseQueue.removeFirst();
/* 131 */       int i = this.wireOrientationsAndPowers.getInt(blockPos);
/* 132 */       int o = unpackPower(i);
/* 133 */       int j = getStrongPowerAt(world, blockPos);
/* 134 */       int k = calculateWirePowerAt(world, blockPos);
/* 135 */       int l = Math.max(j, k);
/* 136 */       WireOrientation wireOrientation2 = unpackOrientation(i);
/* 137 */       if (l > o) {
/* 138 */         updatePowerAt(blockPos, l, wireOrientation2);
/* 139 */       } else if (l < o) {
/* 140 */         throw new IllegalStateException("Turning off wire while trying to turn it on. Should not happen.");
/*     */       } 
/*     */       
/* 143 */       spreadPowerUpdateToNeighbors(world, blockPos, l, wireOrientation2, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int packOrientationAndPower(WireOrientation orientation, int power) {
/* 148 */     return orientation.ordinal() << 4 | power;
/*     */   }
/*     */   
/*     */   private static WireOrientation unpackOrientation(int packed) {
/* 152 */     return WireOrientation.fromOrdinal(packed >> 4);
/*     */   }
/*     */   
/*     */   private static int unpackPower(int packed) {
/* 156 */     return packed & 0xF;
/*     */   }
/*     */   
/*     */   private void updatePowerAt(BlockPos pos, int power, WireOrientation defaultOrientation) {
/* 160 */     this.wireOrientationsAndPowers.compute(pos, (pos2, orientationAndPower) -> (orientationAndPower == null) ? Integer.valueOf(packOrientationAndPower(wireOrientation, i)) : Integer.valueOf(packOrientationAndPower(unpackOrientation(orientationAndPower.intValue()), i)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void spreadPowerUpdateToNeighbors(World world, BlockPos pos, int power, WireOrientation orientation, boolean canIncreasePower) {
/* 170 */     for (Direction direction : orientation.getHorizontalDirections()) {
/* 171 */       BlockPos blockPos = pos.offset(direction);
/* 172 */       spreadPowerUpdateTo(world, blockPos, power, orientation.withFront(direction), canIncreasePower);
/*     */     } 
/*     */     
/* 175 */     for (Direction direction : orientation.getVerticalDirections()) {
/* 176 */       BlockPos blockPos = pos.offset(direction);
/* 177 */       boolean bl = world.getBlockState(blockPos).isSolidBlock(world, blockPos);
/*     */       
/* 179 */       for (Direction direction2 : orientation.getHorizontalDirections()) {
/* 180 */         BlockPos blockPos2 = pos.offset(direction2);
/* 181 */         if (direction == Direction.UP && !bl) {
/* 182 */           BlockPos blockPos3 = blockPos.offset(direction2);
/* 183 */           spreadPowerUpdateTo(world, blockPos3, power, orientation.withFront(direction2), canIncreasePower); continue;
/* 184 */         }  if (direction == Direction.DOWN && !world.getBlockState(blockPos2).isSolidBlock(world, blockPos2)) {
/* 185 */           BlockPos blockPos3 = blockPos.offset(direction2);
/* 186 */           spreadPowerUpdateTo(world, blockPos3, power, orientation.withFront(direction2), canIncreasePower);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void spreadPowerUpdateTo(World world, BlockPos neighborPos, int power, WireOrientation orientation, boolean canIncreasePower) {
/* 193 */     BlockState blockState = world.getBlockState(neighborPos);
/* 194 */     if (blockState.isOf((Block)this.wire)) {
/* 195 */       int i = getWirePowerAt(neighborPos, blockState);
/* 196 */       if (i < power - 1 && !this.powerDecreaseQueue.contains(neighborPos)) {
/* 197 */         this.powerDecreaseQueue.add(neighborPos);
/* 198 */         updatePowerAt(neighborPos, i, orientation);
/*     */       } 
/*     */       
/* 201 */       if (canIncreasePower && i > power && !this.powerIncreaseQueue.contains(neighborPos)) {
/* 202 */         this.powerIncreaseQueue.add(neighborPos);
/* 203 */         updatePowerAt(neighborPos, i, orientation);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWirePowerAt(BlockPos world, BlockState pos) {
/* 210 */     int i = this.wireOrientationsAndPowers.getOrDefault(world, -1);
/* 211 */     return (i != -1) ? unpackPower(i) : super.getWirePowerAt(world, pos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\ExperimentalRedstoneController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */