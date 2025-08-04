/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.SculkCatalystBlockEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SculkCatalystBlock
/*    */   extends BlockWithEntity {
/*    */   public static final MapCodec<SculkCatalystBlock> CODEC = createCodec(SculkCatalystBlock::new);
/*    */   
/*    */   public MapCodec<SculkCatalystBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty BLOOM = Properties.BLOOM; private final IntProvider experience;
/*    */   public SculkCatalystBlock(AbstractBlock.Settings settings) {
/* 31 */     super(settings); this.experience = (IntProvider)ConstantIntProvider.create(5);
/* 32 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)BLOOM, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 37 */     builder.add(new Property[] { (Property)BLOOM });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 42 */     if (((Boolean)state.get((Property)BLOOM)).booleanValue()) {
/* 43 */       world.setBlockState(pos, (BlockState)state.with((Property)BLOOM, Boolean.valueOf(false)), 3);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 50 */     return (BlockEntity)new SculkCatalystBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 56 */     return world.isClient ? null : validateTicker(type, BlockEntityType.SCULK_CATALYST, SculkCatalystBlockEntity::tick);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 61 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 62 */     if (dropExperience)
/* 63 */       dropExperienceWhenMined(world, pos, tool, this.experience); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkCatalystBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */