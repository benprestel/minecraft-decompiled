/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.MultifaceBlock;
/*     */ import net.minecraft.block.SculkSpreadable;
/*     */ import net.minecraft.block.SculkVeinBlock;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class Cursor
/*     */ {
/*     */   private static final ObjectArrayList<Vec3i> OFFSETS;
/*     */   public static final int field_37622 = 1;
/*     */   private BlockPos pos;
/*     */   int charge;
/*     */   private int update;
/*     */   private int decay;
/*     */   @Nullable
/*     */   private Set<Direction> faces;
/*     */   private static final Codec<Set<Direction>> DIRECTION_SET_CODEC;
/*     */   public static final Codec<Cursor> CODEC;
/*     */   
/*     */   static {
/* 191 */     OFFSETS = (ObjectArrayList<Vec3i>)Util.make(new ObjectArrayList(18), list -> { Objects.requireNonNull(list); BlockPos.stream(new BlockPos(-1, -1, -1), new BlockPos(1, 1, 1)).filter(()).map(BlockPos::toImmutable).forEach(list::add); }); DIRECTION_SET_CODEC = Direction.CODEC.listOf().xmap(directions -> Sets.newEnumSet(directions, Direction.class), Lists::newArrayList);
/*     */     
/* 193 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(Cursor::getPos), (App)Codec.intRange(0, 1000).fieldOf("charge").orElse(Integer.valueOf(0)).forGetter(Cursor::getCharge), (App)Codec.intRange(0, 1).fieldOf("decay_delay").orElse(Integer.valueOf(1)).forGetter(Cursor::getDecay), (App)Codec.intRange(0, 2147483647).fieldOf("update_delay").orElse(Integer.valueOf(0)).forGetter(()), (App)DIRECTION_SET_CODEC.lenientOptionalFieldOf("facings").forGetter(())).apply((Applicative)instance, Cursor::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Cursor(BlockPos pos, int charge, int decay, int update, Optional<Set<Direction>> faces) {
/* 204 */     this.pos = pos;
/* 205 */     this.charge = charge;
/* 206 */     this.decay = decay;
/* 207 */     this.update = update;
/* 208 */     this.faces = faces.orElse(null);
/*     */   }
/*     */   
/*     */   public Cursor(BlockPos pos, int charge) {
/* 212 */     this(pos, charge, 1, 0, Optional.empty());
/*     */   }
/*     */   
/*     */   public BlockPos getPos() {
/* 216 */     return this.pos;
/*     */   }
/*     */   
/*     */   boolean isTooFarFrom(BlockPos pos) {
/* 220 */     return (this.pos.getChebyshevDistance((Vec3i)pos) > 1024);
/*     */   }
/*     */   
/*     */   public int getCharge() {
/* 224 */     return this.charge;
/*     */   }
/*     */   
/*     */   public int getDecay() {
/* 228 */     return this.decay;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Set<Direction> getFaces() {
/* 233 */     return this.faces;
/*     */   }
/*     */   
/*     */   private boolean canSpread(WorldAccess world, BlockPos pos, boolean worldGen) {
/* 237 */     if (this.charge <= 0)
/* 238 */       return false; 
/* 239 */     if (worldGen) {
/* 240 */       return true;
/*     */     }
/* 242 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; return serverWorld.shouldTickBlockPos(pos); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void spread(WorldAccess world, BlockPos pos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) {
/* 247 */     if (!canSpread(world, pos, spreadManager.worldGen))
/* 248 */       return;  if (this.update > 0) {
/* 249 */       this.update--; return;
/*     */     } 
/* 251 */     BlockState blockState = world.getBlockState(this.pos);
/* 252 */     SculkSpreadable sculkSpreadable = getSpreadable(blockState);
/* 253 */     if (shouldConvertToBlock && sculkSpreadable.spread(world, this.pos, blockState, this.faces, spreadManager.isWorldGen())) {
/* 254 */       if (sculkSpreadable.shouldConvertToSpreadable()) {
/* 255 */         blockState = world.getBlockState(this.pos);
/* 256 */         sculkSpreadable = getSpreadable(blockState);
/*     */       } 
/*     */       
/* 259 */       world.playSound(null, this.pos, SoundEvents.BLOCK_SCULK_SPREAD, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 262 */     this.charge = sculkSpreadable.spread(this, world, pos, random, spreadManager, shouldConvertToBlock);
/* 263 */     if (this.charge <= 0) {
/* 264 */       sculkSpreadable.spreadAtSamePosition(world, blockState, this.pos, random); return;
/*     */     } 
/* 266 */     BlockPos blockPos = getSpreadPos(world, this.pos, random);
/* 267 */     if (blockPos != null) {
/* 268 */       sculkSpreadable.spreadAtSamePosition(world, blockState, this.pos, random);
/* 269 */       this.pos = blockPos.toImmutable();
/* 270 */       if (spreadManager.isWorldGen() && !this.pos.isWithinDistance(new Vec3i(pos.getX(), this.pos.getY(), pos.getZ()), 15.0D)) {
/* 271 */         this.charge = 0;
/*     */         
/*     */         return;
/*     */       } 
/* 275 */       blockState = world.getBlockState(blockPos);
/*     */     } 
/*     */     
/* 278 */     if (blockState.getBlock() instanceof SculkSpreadable) {
/* 279 */       this.faces = MultifaceBlock.collectDirections(blockState);
/*     */     }
/*     */     
/* 282 */     this.decay = sculkSpreadable.getDecay(this.decay);
/* 283 */     this.update = sculkSpreadable.getUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void merge(Cursor cursor) {
/* 290 */     this.charge += cursor.charge;
/* 291 */     cursor.charge = 0;
/* 292 */     this.update = Math.min(this.update, cursor.update);
/*     */   }
/*     */   
/*     */   private static SculkSpreadable getSpreadable(BlockState state) {
/* 296 */     Block block = state.getBlock(); SculkSpreadable sculkSpreadable = (SculkSpreadable)block; return (block instanceof SculkSpreadable) ? sculkSpreadable : SculkSpreadable.VEIN_ONLY_SPREADER;
/*     */   }
/*     */   
/*     */   private static List<Vec3i> shuffleOffsets(Random random) {
/* 300 */     return Util.copyShuffled(OFFSETS, random);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos getSpreadPos(WorldAccess world, BlockPos pos, Random random) {
/* 305 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 306 */     BlockPos.Mutable mutable2 = pos.mutableCopy();
/*     */     
/* 308 */     for (Vec3i vec3i : shuffleOffsets(random)) {
/* 309 */       mutable2.set((Vec3i)pos, vec3i);
/* 310 */       BlockState blockState = world.getBlockState((BlockPos)mutable2);
/* 311 */       if (blockState.getBlock() instanceof SculkSpreadable && canSpread(world, pos, (BlockPos)mutable2)) {
/* 312 */         mutable.set((Vec3i)mutable2);
/* 313 */         if (SculkVeinBlock.veinCoversSculkReplaceable(world, blockState, (BlockPos)mutable2)) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 319 */     return mutable.equals(pos) ? null : (BlockPos)mutable;
/*     */   }
/*     */   
/*     */   private static boolean canSpread(WorldAccess world, BlockPos sourcePos, BlockPos targetPos) {
/* 323 */     if (sourcePos.getManhattanDistance((Vec3i)targetPos) == 1) {
/* 324 */       return true;
/*     */     }
/* 326 */     BlockPos blockPos = targetPos.subtract((Vec3i)sourcePos);
/* 327 */     Direction direction = Direction.from(Direction.Axis.X, (blockPos.getX() < 0) ? Direction.AxisDirection.NEGATIVE : Direction.AxisDirection.POSITIVE);
/* 328 */     Direction direction2 = Direction.from(Direction.Axis.Y, (blockPos.getY() < 0) ? Direction.AxisDirection.NEGATIVE : Direction.AxisDirection.POSITIVE);
/* 329 */     Direction direction3 = Direction.from(Direction.Axis.Z, (blockPos.getZ() < 0) ? Direction.AxisDirection.NEGATIVE : Direction.AxisDirection.POSITIVE);
/* 330 */     if (blockPos.getX() == 0) {
/* 331 */       return (canSpread(world, sourcePos, direction2) || canSpread(world, sourcePos, direction3));
/*     */     }
/* 333 */     if (blockPos.getY() == 0)
/* 334 */       return (canSpread(world, sourcePos, direction) || canSpread(world, sourcePos, direction3)); 
/* 335 */     return (canSpread(world, sourcePos, direction) || canSpread(world, sourcePos, direction2));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canSpread(WorldAccess world, BlockPos pos, Direction direction) {
/* 341 */     BlockPos blockPos = pos.offset(direction);
/* 342 */     return !world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, direction.getOpposite());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SculkSpreadManager$Cursor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */