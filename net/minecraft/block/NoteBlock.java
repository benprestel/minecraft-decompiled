/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.SkullBlockEntity;
/*     */ import net.minecraft.block.enums.NoteBlockInstrument;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class NoteBlock extends Block {
/*     */   public static final MapCodec<NoteBlock> CODEC = createCodec(NoteBlock::new);
/*     */   public static final EnumProperty<NoteBlockInstrument> INSTRUMENT = Properties.INSTRUMENT;
/*     */   
/*     */   public MapCodec<NoteBlock> getCodec() {
/*  44 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty POWERED = Properties.POWERED; public static final IntProperty NOTE = Properties.NOTE; public static final int field_41678 = 3;
/*     */   public NoteBlock(AbstractBlock.Settings settings) {
/*  48 */     super(settings);
/*  49 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)INSTRUMENT, (Comparable)NoteBlockInstrument.HARP)).with((Property)NOTE, Integer.valueOf(0))).with((Property)POWERED, Boolean.valueOf(false)));
/*     */   }
/*     */   
/*     */   private BlockState getStateWithInstrument(WorldView world, BlockPos pos, BlockState state) {
/*  53 */     NoteBlockInstrument noteBlockInstrument = world.getBlockState(pos.up()).getInstrument();
/*  54 */     if (noteBlockInstrument.isNotBaseBlock()) {
/*  55 */       return (BlockState)state.with((Property)INSTRUMENT, (Comparable)noteBlockInstrument);
/*     */     }
/*  57 */     NoteBlockInstrument noteBlockInstrument2 = world.getBlockState(pos.down()).getInstrument();
/*  58 */     NoteBlockInstrument noteBlockInstrument3 = noteBlockInstrument2.isNotBaseBlock() ? NoteBlockInstrument.HARP : noteBlockInstrument2;
/*  59 */     return (BlockState)state.with((Property)INSTRUMENT, (Comparable)noteBlockInstrument3);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  65 */     return getStateWithInstrument((WorldView)ctx.getWorld(), ctx.getBlockPos(), getDefaultState());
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
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  79 */     boolean bl = (direction.getAxis() == Direction.Axis.Y);
/*  80 */     if (bl)
/*  81 */       return getStateWithInstrument(world, pos, state); 
/*  82 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  87 */     boolean bl = world.isReceivingRedstonePower(pos);
/*  88 */     if (bl != ((Boolean)state.get((Property)POWERED)).booleanValue()) {
/*  89 */       if (bl) {
/*  90 */         playNote((Entity)null, state, world, pos);
/*     */       }
/*     */       
/*  93 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(bl)), 3);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void playNote(@Nullable Entity entity, BlockState state, World world, BlockPos pos) {
/*  98 */     if (((NoteBlockInstrument)state.get((Property)INSTRUMENT)).isNotBaseBlock() || world.getBlockState(pos.up()).isAir()) {
/*  99 */       world.addSyncedBlockEvent(pos, this, 0, 0);
/* 100 */       world.emitGameEvent(entity, (RegistryEntry)GameEvent.NOTE_BLOCK_PLAY, pos);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 106 */     if (stack.isIn(ItemTags.NOTEBLOCK_TOP_INSTRUMENTS) && hit.getSide() == Direction.UP)
/* 107 */       return (ActionResult)ActionResult.PASS; 
/* 108 */     return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 113 */     if (!world.isClient) {
/* 114 */       state = (BlockState)state.cycle((Property)NOTE);
/* 115 */       world.setBlockState(pos, state, 3);
/* 116 */       playNote((Entity)player, state, world, pos);
/* 117 */       player.incrementStat(Stats.TUNE_NOTEBLOCK);
/*     */     } 
/*     */     
/* 120 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
/* 125 */     if (world.isClient)
/* 126 */       return;  playNote((Entity)player, state, world, pos);
/* 127 */     player.incrementStat(Stats.PLAY_NOTEBLOCK);
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getNotePitch(int note) {
/* 132 */     return (float)Math.pow(2.0D, (note - 12) / 12.0D);
/*     */   }
/*     */   protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) {
/*     */     float f;
/*     */     RegistryEntry<SoundEvent> registryEntry;
/* 137 */     NoteBlockInstrument noteBlockInstrument = (NoteBlockInstrument)state.get((Property)INSTRUMENT);
/*     */     
/* 139 */     if (noteBlockInstrument.canBePitched()) {
/* 140 */       int i = ((Integer)state.get((Property)NOTE)).intValue();
/* 141 */       f = getNotePitch(i);
/* 142 */       world.addParticleClient((ParticleEffect)ParticleTypes.NOTE, pos.getX() + 0.5D, pos.getY() + 1.2D, pos.getZ() + 0.5D, i / 24.0D, 0.0D, 0.0D);
/*     */     } else {
/* 144 */       f = 1.0F;
/*     */     } 
/*     */ 
/*     */     
/* 148 */     if (noteBlockInstrument.hasCustomSound()) {
/* 149 */       Identifier identifier = getCustomSound(world, pos);
/* 150 */       if (identifier == null) {
/* 151 */         return false;
/*     */       }
/*     */       
/* 154 */       registryEntry = RegistryEntry.of(SoundEvent.of(identifier));
/*     */     } else {
/* 156 */       registryEntry = noteBlockInstrument.getSound();
/*     */     } 
/*     */     
/* 159 */     world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, registryEntry, SoundCategory.RECORDS, 3.0F, f, world.random.nextLong());
/* 160 */     return true;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Identifier getCustomSound(World world, BlockPos pos) {
/* 165 */     BlockEntity blockEntity = world.getBlockEntity(pos.up()); if (blockEntity instanceof SkullBlockEntity) { SkullBlockEntity skullBlockEntity = (SkullBlockEntity)blockEntity; return skullBlockEntity.getNoteBlockSound(); }  return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 170 */     builder.add(new Property[] { (Property)INSTRUMENT, (Property)POWERED, (Property)NOTE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\NoteBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */