/*      */ package net.minecraft.block;
/*      */ 
/*      */ import com.mojang.serialization.MapCodec;
/*      */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.entity.BlockEntityTicker;
/*      */ import net.minecraft.block.entity.BlockEntityType;
/*      */ import net.minecraft.block.enums.NoteBlockInstrument;
/*      */ import net.minecraft.block.piston.PistonBehavior;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityCollisionHandler;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.ai.pathing.NavigationType;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.ItemPlacementContext;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.loot.context.LootWorldContext;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*      */ import net.minecraft.server.network.DebugInfoSender;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.state.State;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.BlockMirror;
/*      */ import net.minecraft.util.BlockRotation;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.hit.BlockHitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.EmptyBlockView;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.block.WireOrientation;
/*      */ import net.minecraft.world.explosion.Explosion;
/*      */ import net.minecraft.world.tick.ScheduledTickView;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class AbstractBlockState
/*      */   extends State<Block, BlockState>
/*      */ {
/* 1140 */   private static final Direction[] DIRECTIONS = Direction.values(); private static final VoxelShape[] EMPTY_CULLING_FACES; static { EMPTY_CULLING_FACES = (VoxelShape[])Util.make(new VoxelShape[DIRECTIONS.length], direction -> Arrays.fill((Object[])direction, VoxelShapes.empty()));
/*      */     
/* 1142 */     FULL_CULLING_FACES = (VoxelShape[])Util.make(new VoxelShape[DIRECTIONS.length], direction -> Arrays.fill((Object[])direction, VoxelShapes.fullCube())); }
/*      */   
/*      */   private static final VoxelShape[] FULL_CULLING_FACES; private final int luminance;
/*      */   private final boolean hasSidedTransparency;
/*      */   private final boolean isAir;
/*      */   private final boolean burnable;
/*      */   @Deprecated
/*      */   private final boolean liquid;
/*      */   @Deprecated
/*      */   private boolean solid;
/*      */   private final PistonBehavior pistonBehavior;
/*      */   private final MapColor mapColor;
/*      */   private final float hardness;
/*      */   private final boolean toolRequired;
/*      */   private final boolean opaque;
/*      */   private final AbstractBlock.ContextPredicate solidBlockPredicate;
/*      */   private final AbstractBlock.ContextPredicate suffocationPredicate;
/*      */   private final AbstractBlock.ContextPredicate blockVisionPredicate;
/*      */   private final AbstractBlock.ContextPredicate postProcessPredicate;
/*      */   private final AbstractBlock.ContextPredicate emissiveLightingPredicate;
/*      */   @Nullable
/*      */   private final AbstractBlock.Offsetter offsetter;
/*      */   private final boolean blockBreakParticles;
/*      */   private final NoteBlockInstrument instrument;
/*      */   private final boolean replaceable;
/*      */   @Nullable
/*      */   private ShapeCache shapeCache;
/*      */   private FluidState fluidState;
/*      */   private boolean ticksRandomly;
/*      */   private boolean opaqueFullCube;
/*      */   private VoxelShape cullingShape;
/*      */   private VoxelShape[] cullingFaces;
/*      */   private boolean transparent;
/*      */   private int opacity;
/*      */   
/*      */   protected AbstractBlockState(Block block, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<BlockState> codec) {
/* 1178 */     super(block, propertyMap, codec); this.fluidState = Fluids.EMPTY.getDefaultState();
/* 1179 */     AbstractBlock.Settings settings = block.settings;
/* 1180 */     this.luminance = settings.luminance.applyAsInt(asBlockState());
/* 1181 */     this.hasSidedTransparency = block.hasSidedTransparency(asBlockState());
/* 1182 */     this.isAir = settings.isAir;
/* 1183 */     this.burnable = settings.burnable;
/* 1184 */     this.liquid = settings.liquid;
/* 1185 */     this.pistonBehavior = settings.pistonBehavior;
/* 1186 */     this.mapColor = settings.mapColorProvider.apply(asBlockState());
/* 1187 */     this.hardness = settings.hardness;
/* 1188 */     this.toolRequired = settings.toolRequired;
/* 1189 */     this.opaque = settings.opaque;
/* 1190 */     this.solidBlockPredicate = settings.solidBlockPredicate;
/* 1191 */     this.suffocationPredicate = settings.suffocationPredicate;
/* 1192 */     this.blockVisionPredicate = settings.blockVisionPredicate;
/* 1193 */     this.postProcessPredicate = settings.postProcessPredicate;
/* 1194 */     this.emissiveLightingPredicate = settings.emissiveLightingPredicate;
/* 1195 */     this.offsetter = settings.offsetter;
/* 1196 */     this.blockBreakParticles = settings.blockBreakParticles;
/* 1197 */     this.instrument = settings.instrument;
/* 1198 */     this.replaceable = settings.replaceable;
/*      */   }
/*      */   
/*      */   private boolean shouldBeSolid() {
/* 1202 */     if (((Block)this.owner).settings.forceSolid)
/* 1203 */       return true; 
/* 1204 */     if (((Block)this.owner).settings.forceNotSolid)
/* 1205 */       return false; 
/* 1206 */     if (this.shapeCache == null) {
/* 1207 */       return false;
/*      */     }
/* 1209 */     VoxelShape voxelShape = this.shapeCache.collisionShape;
/* 1210 */     if (voxelShape.isEmpty()) {
/* 1211 */       return false;
/*      */     }
/* 1213 */     Box box = voxelShape.getBoundingBox();
/* 1214 */     return (box.getAverageSideLength() >= 0.7291666666666666D) ? true : ((box.getLengthY() >= 1.0D));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void initShapeCache() {
/* 1220 */     this.fluidState = ((Block)this.owner).getFluidState(asBlockState());
/* 1221 */     this.ticksRandomly = ((Block)this.owner).hasRandomTicks(asBlockState());
/* 1222 */     if (!getBlock().hasDynamicBounds()) {
/* 1223 */       this.shapeCache = new ShapeCache(asBlockState());
/*      */     }
/*      */     
/* 1226 */     this.solid = shouldBeSolid();
/* 1227 */     this.cullingShape = this.opaque ? ((Block)this.owner).getCullingShape(asBlockState()) : VoxelShapes.empty();
/* 1228 */     this.opaqueFullCube = Block.isShapeFullCube(this.cullingShape);
/* 1229 */     if (this.cullingShape.isEmpty()) {
/* 1230 */       this.cullingFaces = EMPTY_CULLING_FACES;
/* 1231 */     } else if (this.opaqueFullCube) {
/* 1232 */       this.cullingFaces = FULL_CULLING_FACES;
/*      */     } else {
/* 1234 */       this.cullingFaces = new VoxelShape[DIRECTIONS.length];
/*      */       
/* 1236 */       for (Direction direction : DIRECTIONS) {
/* 1237 */         this.cullingFaces[direction.ordinal()] = this.cullingShape.getFace(direction);
/*      */       }
/*      */     } 
/*      */     
/* 1241 */     this.transparent = ((Block)this.owner).isTransparent(asBlockState());
/* 1242 */     this.opacity = ((Block)this.owner).getOpacity(asBlockState());
/*      */   }
/*      */   
/*      */   public Block getBlock() {
/* 1246 */     return (Block)this.owner;
/*      */   }
/*      */   
/*      */   public RegistryEntry<Block> getRegistryEntry() {
/* 1250 */     return (RegistryEntry<Block>)((Block)this.owner).getRegistryEntry();
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public boolean blocksMovement() {
/* 1255 */     Block block = getBlock();
/* 1256 */     return (block != Blocks.COBWEB && block != Blocks.BAMBOO_SAPLING && isSolid());
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public boolean isSolid() {
/* 1261 */     return this.solid;
/*      */   }
/*      */   
/*      */   public boolean allowsSpawning(BlockView world, BlockPos pos, EntityType<?> type) {
/* 1265 */     return (getBlock()).settings.allowsSpawningPredicate.test(asBlockState(), world, pos, type);
/*      */   }
/*      */   
/*      */   public boolean isTransparent() {
/* 1269 */     return this.transparent;
/*      */   }
/*      */   
/*      */   public int getOpacity() {
/* 1273 */     return this.opacity;
/*      */   }
/*      */   
/*      */   public VoxelShape getCullingFace(Direction direction) {
/* 1277 */     return this.cullingFaces[direction.ordinal()];
/*      */   }
/*      */   
/*      */   public VoxelShape getCullingShape() {
/* 1281 */     return this.cullingShape;
/*      */   }
/*      */   
/*      */   public boolean exceedsCube() {
/* 1285 */     return (this.shapeCache == null || this.shapeCache.exceedsCube);
/*      */   }
/*      */   
/*      */   public boolean hasSidedTransparency() {
/* 1289 */     return this.hasSidedTransparency;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getLuminance() {
/* 1296 */     return this.luminance;
/*      */   }
/*      */   
/*      */   public boolean isAir() {
/* 1300 */     return this.isAir;
/*      */   }
/*      */   
/*      */   public boolean isBurnable() {
/* 1304 */     return this.burnable;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public boolean isLiquid() {
/* 1309 */     return this.liquid;
/*      */   }
/*      */   
/*      */   public MapColor getMapColor(BlockView world, BlockPos pos) {
/* 1313 */     return this.mapColor;
/*      */   }
/*      */   
/*      */   public BlockState rotate(BlockRotation rotation) {
/* 1317 */     return getBlock().rotate(asBlockState(), rotation);
/*      */   }
/*      */   
/*      */   public BlockState mirror(BlockMirror mirror) {
/* 1321 */     return getBlock().mirror(asBlockState(), mirror);
/*      */   }
/*      */   
/*      */   public BlockRenderType getRenderType() {
/* 1325 */     return getBlock().getRenderType(asBlockState());
/*      */   }
/*      */   
/*      */   public boolean hasEmissiveLighting(BlockView world, BlockPos pos) {
/* 1329 */     return this.emissiveLightingPredicate.test(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public float getAmbientOcclusionLightLevel(BlockView world, BlockPos pos) {
/* 1333 */     return getBlock().getAmbientOcclusionLightLevel(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public boolean isSolidBlock(BlockView world, BlockPos pos) {
/* 1337 */     return this.solidBlockPredicate.test(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public boolean emitsRedstonePower() {
/* 1341 */     return getBlock().emitsRedstonePower(asBlockState());
/*      */   }
/*      */   
/*      */   public int getWeakRedstonePower(BlockView world, BlockPos pos, Direction direction) {
/* 1345 */     return getBlock().getWeakRedstonePower(asBlockState(), world, pos, direction);
/*      */   }
/*      */   
/*      */   public boolean hasComparatorOutput() {
/* 1349 */     return getBlock().hasComparatorOutput(asBlockState());
/*      */   }
/*      */   
/*      */   public int getComparatorOutput(World world, BlockPos pos) {
/* 1353 */     return getBlock().getComparatorOutput(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public float getHardness(BlockView world, BlockPos pos) {
/* 1357 */     return this.hardness;
/*      */   }
/*      */   
/*      */   public float calcBlockBreakingDelta(PlayerEntity player, BlockView world, BlockPos pos) {
/* 1361 */     return getBlock().calcBlockBreakingDelta(asBlockState(), player, world, pos);
/*      */   }
/*      */   
/*      */   public int getStrongRedstonePower(BlockView world, BlockPos pos, Direction direction) {
/* 1365 */     return getBlock().getStrongRedstonePower(asBlockState(), world, pos, direction);
/*      */   }
/*      */   
/*      */   public PistonBehavior getPistonBehavior() {
/* 1369 */     return this.pistonBehavior;
/*      */   }
/*      */   
/*      */   public boolean isOpaqueFullCube() {
/* 1373 */     return this.opaqueFullCube;
/*      */   }
/*      */   
/*      */   public boolean isOpaque() {
/* 1377 */     return this.opaque;
/*      */   }
/*      */   
/*      */   public boolean isSideInvisible(BlockState state, Direction direction) {
/* 1381 */     return getBlock().isSideInvisible(asBlockState(), state, direction);
/*      */   }
/*      */   
/*      */   public VoxelShape getOutlineShape(BlockView world, BlockPos pos) {
/* 1385 */     return getOutlineShape(world, pos, ShapeContext.absent());
/*      */   }
/*      */   
/*      */   public VoxelShape getOutlineShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1389 */     return getBlock().getOutlineShape(asBlockState(), world, pos, context);
/*      */   }
/*      */   
/*      */   public VoxelShape getCollisionShape(BlockView world, BlockPos pos) {
/* 1393 */     return (this.shapeCache != null) ? this.shapeCache.collisionShape : getCollisionShape(world, pos, ShapeContext.absent());
/*      */   }
/*      */   
/*      */   public VoxelShape getCollisionShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1397 */     return getBlock().getCollisionShape(asBlockState(), world, pos, context);
/*      */   }
/*      */   
/*      */   public VoxelShape getInsideCollisionShape(BlockView blockView, BlockPos pos, Entity entity) {
/* 1401 */     return getBlock().getInsideCollisionShape(asBlockState(), blockView, pos, entity);
/*      */   }
/*      */   
/*      */   public VoxelShape getSidesShape(BlockView world, BlockPos pos) {
/* 1405 */     return getBlock().getSidesShape(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public VoxelShape getCameraCollisionShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1409 */     return getBlock().getCameraCollisionShape(asBlockState(), world, pos, context);
/*      */   }
/*      */   
/*      */   public VoxelShape getRaycastShape(BlockView world, BlockPos pos) {
/* 1413 */     return getBlock().getRaycastShape(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public final boolean hasSolidTopSurface(BlockView world, BlockPos pos, Entity entity) {
/* 1417 */     return isSolidSurface(world, pos, entity, Direction.UP);
/*      */   }
/*      */   
/*      */   public final boolean isSolidSurface(BlockView world, BlockPos pos, Entity entity, Direction direction) {
/* 1421 */     return Block.isFaceFullSquare(getCollisionShape(world, pos, ShapeContext.of(entity)), direction);
/*      */   }
/*      */   
/*      */   public Vec3d getModelOffset(BlockPos pos) {
/* 1425 */     AbstractBlock.Offsetter offsetter = this.offsetter;
/* 1426 */     return (offsetter != null) ? offsetter.evaluate(asBlockState(), pos) : Vec3d.ZERO;
/*      */   }
/*      */   
/*      */   public boolean hasModelOffset() {
/* 1430 */     return (this.offsetter != null);
/*      */   }
/*      */   
/*      */   public boolean onSyncedBlockEvent(World world, BlockPos pos, int type, int data) {
/* 1434 */     return getBlock().onSyncedBlockEvent(asBlockState(), world, pos, type, data);
/*      */   }
/*      */   
/*      */   public void neighborUpdate(World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 1438 */     DebugInfoSender.sendNeighborUpdate(world, pos);
/* 1439 */     getBlock().neighborUpdate(asBlockState(), world, pos, sourceBlock, wireOrientation, notify);
/*      */   }
/*      */   
/*      */   public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags) {
/* 1443 */     updateNeighbors(world, pos, flags, 512);
/*      */   }
/*      */   
/*      */   public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 1447 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*      */     
/* 1449 */     for (Direction direction : AbstractBlock.DIRECTIONS) {
/* 1450 */       mutable.set((Vec3i)pos, direction);
/* 1451 */       world.replaceWithStateForNeighborUpdate(direction.getOpposite(), (BlockPos)mutable, pos, asBlockState(), flags, maxUpdateDepth);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void prepare(WorldAccess world, BlockPos pos, int flags) {
/* 1456 */     prepare(world, pos, flags, 512);
/*      */   }
/*      */   
/*      */   public void prepare(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 1460 */     getBlock().prepare(asBlockState(), world, pos, flags, maxUpdateDepth);
/*      */   }
/*      */   
/*      */   public void onBlockAdded(World world, BlockPos pos, BlockState state, boolean notify) {
/* 1464 */     getBlock().onBlockAdded(asBlockState(), world, pos, state, notify);
/*      */   }
/*      */   
/*      */   public void onStateReplaced(ServerWorld world, BlockPos pos, boolean moved) {
/* 1468 */     getBlock().onStateReplaced(asBlockState(), world, pos, moved);
/*      */   }
/*      */   
/*      */   public void onExploded(ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 1472 */     getBlock().onExploded(asBlockState(), world, pos, explosion, stackMerger);
/*      */   }
/*      */   
/*      */   public void scheduledTick(ServerWorld world, BlockPos pos, Random random) {
/* 1476 */     getBlock().scheduledTick(asBlockState(), world, pos, random);
/*      */   }
/*      */   
/*      */   public void randomTick(ServerWorld world, BlockPos pos, Random random) {
/* 1480 */     getBlock().randomTick(asBlockState(), world, pos, random);
/*      */   }
/*      */   
/*      */   public void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler entityCollisionHandler) {
/* 1484 */     getBlock().onEntityCollision(asBlockState(), world, pos, entity, entityCollisionHandler);
/*      */   }
/*      */   
/*      */   public void onStacksDropped(ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 1488 */     getBlock().onStacksDropped(asBlockState(), world, pos, tool, dropExperience);
/*      */   }
/*      */   
/*      */   public List<ItemStack> getDroppedStacks(LootWorldContext.Builder builder) {
/* 1492 */     return getBlock().getDroppedStacks(asBlockState(), builder);
/*      */   }
/*      */   
/*      */   public ActionResult onUseWithItem(ItemStack stack, World world, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 1496 */     return getBlock().onUseWithItem(stack, asBlockState(), world, hit.getBlockPos(), player, hand, hit);
/*      */   }
/*      */   
/*      */   public ActionResult onUse(World world, PlayerEntity player, BlockHitResult hit) {
/* 1500 */     return getBlock().onUse(asBlockState(), world, hit.getBlockPos(), player, hit);
/*      */   }
/*      */   
/*      */   public void onBlockBreakStart(World world, BlockPos pos, PlayerEntity player) {
/* 1504 */     getBlock().onBlockBreakStart(asBlockState(), world, pos, player);
/*      */   }
/*      */   
/*      */   public boolean shouldSuffocate(BlockView world, BlockPos pos) {
/* 1508 */     return this.suffocationPredicate.test(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public boolean shouldBlockVision(BlockView world, BlockPos pos) {
/* 1512 */     return this.blockVisionPredicate.test(asBlockState(), world, pos);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BlockState getStateForNeighborUpdate(WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 1529 */     return getBlock().getStateForNeighborUpdate(asBlockState(), world, tickView, pos, direction, neighborPos, neighborState, random);
/*      */   }
/*      */   
/*      */   public boolean canPathfindThrough(NavigationType type) {
/* 1533 */     return getBlock().canPathfindThrough(asBlockState(), type);
/*      */   }
/*      */   
/*      */   public boolean canReplace(ItemPlacementContext context) {
/* 1537 */     return getBlock().canReplace(asBlockState(), context);
/*      */   }
/*      */   
/*      */   public boolean canBucketPlace(Fluid fluid) {
/* 1541 */     return getBlock().canBucketPlace(asBlockState(), fluid);
/*      */   }
/*      */   
/*      */   public boolean isReplaceable() {
/* 1545 */     return this.replaceable;
/*      */   }
/*      */   
/*      */   public boolean canPlaceAt(WorldView world, BlockPos pos) {
/* 1549 */     return getBlock().canPlaceAt(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public boolean shouldPostProcess(BlockView world, BlockPos pos) {
/* 1553 */     return this.postProcessPredicate.test(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public NamedScreenHandlerFactory createScreenHandlerFactory(World world, BlockPos pos) {
/* 1558 */     return getBlock().createScreenHandlerFactory(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public boolean isIn(TagKey<Block> tag) {
/* 1562 */     return getBlock().getRegistryEntry().isIn(tag);
/*      */   }
/*      */   
/*      */   public boolean isIn(TagKey<Block> tag, Predicate<AbstractBlockState> predicate) {
/* 1566 */     return (isIn(tag) && predicate.test(this));
/*      */   }
/*      */   
/*      */   public boolean isIn(RegistryEntryList<Block> blocks) {
/* 1570 */     return blocks.contains((RegistryEntry)getBlock().getRegistryEntry());
/*      */   }
/*      */   
/*      */   public boolean isOf(RegistryEntry<Block> blockEntry) {
/* 1574 */     return isOf((Block)blockEntry.value());
/*      */   }
/*      */   
/*      */   public Stream<TagKey<Block>> streamTags() {
/* 1578 */     return getBlock().getRegistryEntry().streamTags();
/*      */   }
/*      */   
/*      */   public boolean hasBlockEntity() {
/* 1582 */     return getBlock() instanceof BlockEntityProvider;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public <T extends net.minecraft.block.entity.BlockEntity> BlockEntityTicker<T> getBlockEntityTicker(World world, BlockEntityType<T> blockEntityType) {
/* 1587 */     return (getBlock() instanceof BlockEntityProvider) ? ((BlockEntityProvider)getBlock()).getTicker(world, asBlockState(), blockEntityType) : null;
/*      */   }
/*      */   
/*      */   public boolean isOf(Block block) {
/* 1591 */     return (getBlock() == block);
/*      */   }
/*      */   
/*      */   public boolean matchesKey(RegistryKey<Block> key) {
/* 1595 */     return getBlock().getRegistryEntry().matchesKey(key);
/*      */   }
/*      */   
/*      */   public FluidState getFluidState() {
/* 1599 */     return this.fluidState;
/*      */   }
/*      */   
/*      */   public boolean hasRandomTicks() {
/* 1603 */     return this.ticksRandomly;
/*      */   }
/*      */   
/*      */   public long getRenderingSeed(BlockPos pos) {
/* 1607 */     return getBlock().getRenderingSeed(asBlockState(), pos);
/*      */   }
/*      */   
/*      */   public BlockSoundGroup getSoundGroup() {
/* 1611 */     return getBlock().getSoundGroup(asBlockState());
/*      */   }
/*      */   
/*      */   public void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 1615 */     getBlock().onProjectileHit(world, state, hit, projectile);
/*      */   }
/*      */   
/*      */   public boolean isSideSolidFullSquare(BlockView world, BlockPos pos, Direction direction) {
/* 1619 */     return isSideSolid(world, pos, direction, SideShapeType.FULL);
/*      */   }
/*      */   
/*      */   public boolean isSideSolid(BlockView world, BlockPos pos, Direction direction, SideShapeType shapeType) {
/* 1623 */     return (this.shapeCache != null) ? this.shapeCache.isSideSolid(direction, shapeType) : shapeType.matches(asBlockState(), world, pos, direction);
/*      */   }
/*      */   
/*      */   public boolean isFullCube(BlockView world, BlockPos pos) {
/* 1627 */     return (this.shapeCache != null) ? this.shapeCache.isFullCube : getBlock().isShapeFullCube(asBlockState(), world, pos);
/*      */   }
/*      */   
/*      */   public ItemStack getPickStack(WorldView world, BlockPos pos, boolean includeData) {
/* 1631 */     return getBlock().getPickStack(world, pos, asBlockState(), includeData);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isToolRequired() {
/* 1637 */     return this.toolRequired;
/*      */   }
/*      */   
/*      */   public boolean hasBlockBreakParticles() {
/* 1641 */     return this.blockBreakParticles;
/*      */   }
/*      */   
/*      */   public NoteBlockInstrument getInstrument() {
/* 1645 */     return this.instrument;
/*      */   }
/*      */   protected abstract BlockState asBlockState();
/*      */   
/*      */   private static final class ShapeCache { private static final Direction[] DIRECTIONS = Direction.values();
/*      */     private static final int SHAPE_TYPE_LENGTH = (SideShapeType.values()).length;
/*      */     protected final VoxelShape collisionShape;
/*      */     protected final boolean exceedsCube;
/*      */     private final boolean[] solidSides;
/*      */     protected final boolean isFullCube;
/*      */     
/*      */     ShapeCache(BlockState state) {
/* 1657 */       Block block = state.getBlock();
/* 1658 */       this.collisionShape = block.getCollisionShape(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, ShapeContext.absent());
/* 1659 */       if (!this.collisionShape.isEmpty() && state.hasModelOffset())
/*      */       {
/*      */         
/* 1662 */         throw new IllegalStateException(String.format(Locale.ROOT, "%s has a collision shape and an offset type, but is not marked as dynamicShape in its properties.", new Object[] { Registries.BLOCK.getId(block) }));
/*      */       }
/*      */ 
/*      */ 
/*      */       
/* 1667 */       this.exceedsCube = Arrays.<Direction.Axis>stream(Direction.Axis.values()).anyMatch(axis -> (this.collisionShape.getMin(axis) < 0.0D || this.collisionShape.getMax(axis) > 1.0D));
/* 1668 */       this.solidSides = new boolean[DIRECTIONS.length * SHAPE_TYPE_LENGTH];
/*      */       
/* 1670 */       for (Direction direction : DIRECTIONS) {
/* 1671 */         for (SideShapeType sideShapeType : SideShapeType.values()) {
/* 1672 */           this.solidSides[indexSolidSide(direction, sideShapeType)] = sideShapeType.matches(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, direction);
/*      */         }
/*      */       } 
/*      */       
/* 1676 */       this.isFullCube = Block.isShapeFullCube(state.getCollisionShape((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean isSideSolid(Direction direction, SideShapeType shapeType) {
/* 1681 */       return this.solidSides[indexSolidSide(direction, shapeType)];
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private static int indexSolidSide(Direction direction, SideShapeType shapeType) {
/* 2051 */       return direction.ordinal() * SHAPE_TYPE_LENGTH + shapeType.ordinal();
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractBlock$AbstractBlockState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */