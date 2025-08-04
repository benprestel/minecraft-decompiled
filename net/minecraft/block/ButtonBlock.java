/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.BlockFace;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ButtonBlock extends WallMountedBlock {
/*  40 */   public static final BooleanProperty POWERED = Properties.POWERED; public static final MapCodec<ButtonBlock> CODEC; private final BlockSetType blockSetType; private final int pressTicks; private final Function<BlockState, VoxelShape> shapeFunction; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockSetType.CODEC.fieldOf("block_set_type").forGetter(()), (App)Codec.intRange(1, 1024).fieldOf("ticks_to_stay_pressed").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ButtonBlock::new)); }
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
/*     */   public MapCodec<ButtonBlock> getCodec() {
/*  54 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ButtonBlock(BlockSetType blockSetType, int pressTicks, AbstractBlock.Settings settings) {
/*  58 */     super(settings.sounds(blockSetType.soundType()));
/*  59 */     this.blockSetType = blockSetType;
/*  60 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)FACE, (Comparable)BlockFace.WALL));
/*  61 */     this.pressTicks = pressTicks;
/*  62 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  66 */     VoxelShape voxelShape = Block.createCubeShape(14.0D);
/*  67 */     VoxelShape voxelShape2 = Block.createCubeShape(12.0D);
/*  68 */     Map<BlockFace, Map<Direction, VoxelShape>> map = VoxelShapes.createBlockFaceHorizontalFacingShapeMap(Block.createCuboidZShape(6.0D, 4.0D, 8.0D, 16.0D));
/*     */     
/*  70 */     return createShapeFunction(state -> VoxelShapes.combineAndSimplify((VoxelShape)((Map)map.get(state.get((Property)FACE))).get(state.get((Property)FACING)), ((Boolean)state.get((Property)POWERED)).booleanValue() ? voxelShape : voxelShape2, BooleanBiFunction.ONLY_FIRST));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  83 */     if (((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  84 */       return (ActionResult)ActionResult.CONSUME;
/*     */     }
/*  86 */     powerOn(state, world, pos, player);
/*  87 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/*  93 */     if (explosion.canTriggerBlocks() && !((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  94 */       powerOn(state, (World)world, pos, (PlayerEntity)null);
/*     */     }
/*     */     
/*  97 */     super.onExploded(state, world, pos, explosion, stackMerger);
/*     */   }
/*     */   
/*     */   public void powerOn(BlockState state, World world, BlockPos pos, @Nullable PlayerEntity player) {
/* 101 */     world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)), 3);
/* 102 */     updateNeighbors(state, world, pos);
/* 103 */     world.scheduleBlockTick(pos, this, this.pressTicks);
/* 104 */     playClickSound(player, (WorldAccess)world, pos, true);
/* 105 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_ACTIVATE, pos);
/*     */   }
/*     */   
/*     */   protected void playClickSound(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, boolean powered) {
/* 109 */     world.playSound(powered ? (Entity)player : null, pos, getClickSound(powered), SoundCategory.BLOCKS);
/*     */   }
/*     */   
/*     */   protected SoundEvent getClickSound(boolean powered) {
/* 113 */     return powered ? this.blockSetType.buttonClickOn() : this.blockSetType.buttonClickOff();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 118 */     if (!moved && ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 119 */       updateNeighbors(state, (World)world, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 125 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 130 */     return (((Boolean)state.get((Property)POWERED)).booleanValue() && getDirection(state) == direction) ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 135 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 140 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue())
/* 141 */       return;  tryPowerWithProjectiles(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 147 */     if (world.isClient || !this.blockSetType.canButtonBeActivatedByArrows() || ((Boolean)state.get((Property)POWERED)).booleanValue())
/* 148 */       return;  tryPowerWithProjectiles(state, world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tryPowerWithProjectiles(BlockState state, World world, BlockPos pos) {
/* 153 */     PersistentProjectileEntity persistentProjectileEntity = this.blockSetType.canButtonBeActivatedByArrows() ? world.getNonSpectatingEntities(PersistentProjectileEntity.class, state.getOutlineShape((BlockView)world, pos).getBoundingBox().offset(pos)).stream().findFirst().orElse(null) : null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     boolean bl = (persistentProjectileEntity != null);
/* 162 */     boolean bl2 = ((Boolean)state.get((Property)POWERED)).booleanValue();
/* 163 */     if (bl != bl2) {
/* 164 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl)), 3);
/* 165 */       updateNeighbors(state, world, pos);
/* 166 */       playClickSound((PlayerEntity)null, (WorldAccess)world, pos, bl);
/* 167 */       world.emitGameEvent((Entity)persistentProjectileEntity, bl ? (RegistryEntry)GameEvent.BLOCK_ACTIVATE : (RegistryEntry)GameEvent.BLOCK_DEACTIVATE, pos);
/*     */     } 
/*     */     
/* 170 */     if (bl) {
/* 171 */       world.scheduleBlockTick(new BlockPos((Vec3i)pos), this, this.pressTicks);
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateNeighbors(BlockState state, World world, BlockPos pos) {
/* 176 */     Direction direction = getDirection(state).getOpposite();
/*     */     
/* 178 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, direction, direction.getAxis().isHorizontal() ? Direction.UP : (Direction)state.get((Property)FACING));
/*     */     
/* 180 */     world.updateNeighborsAlways(pos, this, wireOrientation);
/* 181 */     world.updateNeighborsAlways(pos.offset(direction), this, wireOrientation);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 186 */     builder.add(new Property[] { (Property)FACING, (Property)POWERED, (Property)FACE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ButtonBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */