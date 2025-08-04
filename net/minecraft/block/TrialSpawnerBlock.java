/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.TrialSpawnerBlockEntity;
/*    */ import net.minecraft.block.enums.TrialSpawnerState;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TrialSpawnerBlock
/*    */   extends BlockWithEntity {
/*    */   public static final MapCodec<TrialSpawnerBlock> CODEC = createCodec(TrialSpawnerBlock::new);
/*    */   
/*    */   public MapCodec<TrialSpawnerBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<TrialSpawnerState> TRIAL_SPAWNER_STATE = Properties.TRIAL_SPAWNER_STATE; public static final BooleanProperty OMINOUS = Properties.OMINOUS;
/*    */   public TrialSpawnerBlock(AbstractBlock.Settings settings) {
/* 29 */     super(settings);
/* 30 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)TRIAL_SPAWNER_STATE, (Comparable)TrialSpawnerState.INACTIVE)).with((Property)OMINOUS, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 35 */     builder.add(new Property[] { (Property)TRIAL_SPAWNER_STATE, (Property)OMINOUS });
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 41 */     return (BlockEntity)new TrialSpawnerBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 47 */     ServerWorld serverWorld = (ServerWorld)world; return (world instanceof ServerWorld) ? 
/*    */ 
/*    */ 
/*    */       
/* 51 */       validateTicker(type, BlockEntityType.TRIAL_SPAWNER, (world, pos, state, blockEntity) -> blockEntity.getSpawner().tickServer(serverWorld, pos, ((Boolean)state.getOrEmpty((Property)Properties.OMINOUS).orElse(Boolean.valueOf(false))).booleanValue())) : 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 56 */       validateTicker(type, BlockEntityType.TRIAL_SPAWNER, (world, pos, state, blockEntity) -> blockEntity.getSpawner().tickClient(world, pos, ((Boolean)state.getOrEmpty((Property)Properties.OMINOUS).orElse(Boolean.valueOf(false))).booleanValue()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TrialSpawnerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */