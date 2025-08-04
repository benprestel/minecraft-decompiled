/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.entity.passive.SnifferEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.IntProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class SnifferEggBlock
/*    */   extends Block
/*    */ {
/*    */   public static final MapCodec<SnifferEggBlock> CODEC = createCodec(SnifferEggBlock::new);
/*    */   public static final int FINAL_HATCH_STAGE = 2;
/*    */   public static final IntProperty HATCH = Properties.HATCH;
/*    */   
/*    */   public MapCodec<SnifferEggBlock> getCodec() {
/* 36 */     return CODEC;
/*    */   }
/*    */   private static final int HATCHING_TIME = 24000; private static final int BOOSTED_HATCHING_TIME = 12000; private static final int MAX_RANDOM_CRACK_TIME_OFFSET = 300; private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 12.0D, 0.0D, 16.0D);
/*    */   public SnifferEggBlock(AbstractBlock.Settings settings) {
/* 40 */     super(settings);
/* 41 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HATCH, Integer.valueOf(0)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 46 */     builder.add(new Property[] { (Property)HATCH });
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 51 */     return SHAPE;
/*    */   }
/*    */   
/*    */   public int getHatchStage(BlockState state) {
/* 55 */     return ((Integer)state.get((Property)HATCH)).intValue();
/*    */   }
/*    */   
/*    */   private boolean isReadyToHatch(BlockState state) {
/* 59 */     return (getHatchStage(state) == 2);
/*    */   }
/*    */ 
/*    */   
/*    */   public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 64 */     if (!isReadyToHatch(state)) {
/* 65 */       world.playSound(null, pos, SoundEvents.BLOCK_SNIFFER_EGG_CRACK, SoundCategory.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F);
/* 66 */       world.setBlockState(pos, (BlockState)state.with((Property)HATCH, Integer.valueOf(getHatchStage(state) + 1)), 2); return;
/*    */     } 
/* 68 */     world.playSound(null, pos, SoundEvents.BLOCK_SNIFFER_EGG_HATCH, SoundCategory.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F);
/* 69 */     world.breakBlock(pos, false);
/* 70 */     SnifferEntity snifferEntity = (SnifferEntity)EntityType.SNIFFER.create((World)world, SpawnReason.BREEDING);
/* 71 */     if (snifferEntity != null) {
/* 72 */       Vec3d vec3d = pos.toCenterPos();
/* 73 */       snifferEntity.setBaby(true);
/* 74 */       snifferEntity.refreshPositionAndAngles(vec3d.getX(), vec3d.getY(), vec3d.getZ(), MathHelper.wrapDegrees(world.random.nextFloat() * 360.0F), 0.0F);
/* 75 */       world.spawnEntity((Entity)snifferEntity);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 82 */     boolean bl = isAboveHatchBooster((BlockView)world, pos);
/* 83 */     if (!world.isClient() && bl) {
/* 84 */       world.syncWorldEvent(3009, pos, 0);
/*    */     }
/*    */     
/* 87 */     int i = bl ? 12000 : 24000;
/* 88 */     int j = i / 3;
/* 89 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, pos, GameEvent.Emitter.of(state));
/* 90 */     world.scheduleBlockTick(pos, this, j + world.random.nextInt(300));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 95 */     return false;
/*    */   }
/*    */   
/*    */   public static boolean isAboveHatchBooster(BlockView world, BlockPos pos) {
/* 99 */     return world.getBlockState(pos.down()).isIn(BlockTags.SNIFFER_EGG_HATCH_BOOST);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SnifferEggBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */