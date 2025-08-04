/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MultifaceGrower
/*     */ {
/*     */   public static final GrowType[] GROW_TYPES = new GrowType[] { GrowType.SAME_POSITION, GrowType.SAME_PLANE, GrowType.WRAP_AROUND };
/*     */   private final GrowChecker growChecker;
/*     */   
/*     */   public MultifaceGrower(MultifaceBlock lichen) {
/*  19 */     this(new LichenGrowChecker(lichen));
/*     */   }
/*     */   
/*     */   public MultifaceGrower(GrowChecker growChecker) {
/*  23 */     this.growChecker = growChecker;
/*     */   }
/*     */   
/*     */   public boolean canGrow(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  27 */     return Direction.stream().anyMatch(direction2 -> {
/*     */           Objects.requireNonNull(this.growChecker);
/*     */           return getGrowPos(blockState, blockView, blockPos, direction, direction2, this.growChecker::canGrow).isPresent();
/*     */         }); } public Optional<GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Random random) {
/*  31 */     return Direction.shuffle(random).stream()
/*     */       
/*  33 */       .filter(direction -> this.growChecker.canGrow(blockState, direction))
/*  34 */       .map(direction -> grow(blockState, worldAccess, blockPos, direction, random, false))
/*  35 */       .filter(Optional::isPresent)
/*  36 */       .findFirst()
/*  37 */       .orElse(Optional.empty());
/*     */   }
/*     */   
/*     */   public long grow(BlockState state, WorldAccess world, BlockPos pos, boolean markForPostProcessing) {
/*  41 */     return ((Long)Direction.stream()
/*  42 */       .filter(direction -> this.growChecker.canGrow(blockState, direction))
/*  43 */       .map(direction -> Long.valueOf(grow(blockState, worldAccess, blockPos, direction, bl)))
/*  44 */       .reduce(Long.valueOf(0L), Long::sum)).longValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Direction direction, Random random, boolean markForPostProcessing) {
/*  50 */     return Direction.shuffle(random).stream()
/*     */       
/*  52 */       .map(direction2 -> grow(blockState, worldAccess, blockPos, direction, direction2, bl))
/*  53 */       .filter(Optional::isPresent)
/*  54 */       .findFirst()
/*  55 */       .orElse(Optional.empty());
/*     */   }
/*     */   
/*     */   private long grow(BlockState state, WorldAccess world, BlockPos pos, Direction direction, boolean markForPostProcessing) {
/*  59 */     return Direction.stream().map(direction2 -> grow(blockState, worldAccess, blockPos, direction, direction2, bl)).filter(Optional::isPresent).count();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public Optional<GrowPos> grow(BlockState state, WorldAccess world, BlockPos pos, Direction oldDirection, Direction newDirection, boolean markForPostProcessing) {
/*  66 */     Objects.requireNonNull(this.growChecker); return getGrowPos(state, (BlockView)world, pos, oldDirection, newDirection, this.growChecker::canGrow)
/*  67 */       .flatMap(growPos -> place(worldAccess, growPos, bl));
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<GrowPos> getGrowPos(BlockState state, BlockView world, BlockPos pos, Direction oldDirection, Direction newDirection, GrowPosPredicate predicate)
/*     */   {
/*  73 */     if (newDirection.getAxis() == oldDirection.getAxis())
/*  74 */       return Optional.empty(); 
/*  75 */     if (!this.growChecker.canGrow(state) && (!this.growChecker.hasDirection(state, oldDirection) || this.growChecker.hasDirection(state, newDirection)))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  85 */       return Optional.empty(); }  for (GrowType growType : this.growChecker.getGrowTypes()) {
/*     */       GrowPos growPos = growType.getGrowPos(pos, newDirection, oldDirection);
/*     */       if (predicate.test(world, pos, growPos))
/*     */         return Optional.of(growPos); 
/*     */     } 
/*  90 */     return Optional.empty(); } public Optional<GrowPos> place(WorldAccess world, GrowPos pos, boolean markForPostProcessing) { BlockState blockState = world.getBlockState(pos.pos());
/*  91 */     return this.growChecker.place(world, pos, blockState, markForPostProcessing) ? Optional.of(pos) : Optional.empty(); }
/*     */ 
/*     */   
/*     */   public static interface GrowChecker {
/*     */     @Nullable
/*     */     BlockState getStateWithDirection(BlockState param1BlockState, BlockView param1BlockView, BlockPos param1BlockPos, Direction param1Direction);
/*     */     
/*     */     boolean canGrow(BlockView param1BlockView, BlockPos param1BlockPos, MultifaceGrower.GrowPos param1GrowPos);
/*     */     
/*     */     default MultifaceGrower.GrowType[] getGrowTypes() {
/* 101 */       return MultifaceGrower.GROW_TYPES;
/*     */     }
/*     */     
/*     */     default boolean hasDirection(BlockState state, Direction direction) {
/* 105 */       return MultifaceBlock.hasDirection(state, direction);
/*     */     }
/*     */     
/*     */     default boolean canGrow(BlockState state) {
/* 109 */       return false;
/*     */     }
/*     */     
/*     */     default boolean canGrow(BlockState state, Direction direction) {
/* 113 */       return (canGrow(state) || hasDirection(state, direction));
/*     */     }
/*     */     
/*     */     default boolean place(WorldAccess world, MultifaceGrower.GrowPos growPos, BlockState state, boolean markForPostProcessing) {
/* 117 */       BlockState blockState = getStateWithDirection(state, (BlockView)world, growPos.pos(), growPos.face());
/* 118 */       if (blockState != null) {
/* 119 */         if (markForPostProcessing) {
/* 120 */           world.getChunk(growPos.pos()).markBlockForPostProcessing(growPos.pos());
/*     */         }
/*     */         
/* 123 */         return world.setBlockState(growPos.pos(), blockState, 2);
/*     */       } 
/* 125 */       return false;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum GrowType
/*     */   {
/*     */     SAME_POSITION
/*     */     {
/*     */       public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) {
/* 142 */         return new MultifaceGrower.GrowPos(pos, newDirection);
/*     */       }
/*     */     },
/*     */     SAME_PLANE
/*     */     {
/*     */       public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) {
/* 148 */         return new MultifaceGrower.GrowPos(pos.offset(newDirection), oldDirection);
/*     */       }
/*     */     },
/*     */     WRAP_AROUND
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection)
/*     */       {
/* 181 */         return new MultifaceGrower.GrowPos(pos.offset(newDirection).offset(oldDirection), newDirection.getOpposite()); } }; public abstract MultifaceGrower.GrowPos getGrowPos(BlockPos param1BlockPos, Direction param1Direction1, Direction param1Direction2); } enum null { public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) { return new MultifaceGrower.GrowPos(pos, newDirection); } } enum null { public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) { return new MultifaceGrower.GrowPos(pos.offset(newDirection), oldDirection); } } public static class LichenGrowChecker implements GrowChecker { protected MultifaceBlock lichen; public LichenGrowChecker(MultifaceBlock lichen) { this.lichen = lichen; } public boolean canGrow(BlockView world, BlockPos pos, MultifaceGrower.GrowPos growPos) { BlockState blockState = world.getBlockState(growPos.pos()); return (canGrow(world, pos, growPos.pos(), growPos.face(), blockState) && this.lichen.canGrowWithDirection(world, blockState, growPos.pos(), growPos.face())); } @Nullable public BlockState getStateWithDirection(BlockState state, BlockView world, BlockPos pos, Direction direction) { return this.lichen.withDirection(state, world, pos, direction); } protected boolean canGrow(BlockView world, BlockPos pos, BlockPos growPos, Direction direction, BlockState state) { return (state.isAir() || state.isOf(this.lichen) || (state.isOf(Blocks.WATER) && state.getFluidState().isStill())); } } enum null { public MultifaceGrower.GrowPos getGrowPos(BlockPos pos, Direction newDirection, Direction oldDirection) { return new MultifaceGrower.GrowPos(pos.offset(newDirection).offset(oldDirection), newDirection.getOpposite()); }
/*     */      }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface GrowPosPredicate {
/*     */     boolean test(BlockView param1BlockView, BlockPos param1BlockPos, MultifaceGrower.GrowPos param1GrowPos);
/*     */   }
/*     */   
/*     */   public static final class GrowPos extends Record {
/*     */     private final BlockPos pos;
/*     */     private final Direction face;
/*     */     
/*     */     public GrowPos(BlockPos blockPos, Direction direction) {
/*     */       this.pos = blockPos;
/*     */       this.face = direction;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/MultifaceGrower$GrowPos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/MultifaceGrower$GrowPos;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/MultifaceGrower$GrowPos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockPos pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public Direction face() {
/*     */       return this.face;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MultifaceGrower.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */