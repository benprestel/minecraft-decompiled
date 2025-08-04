/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.MobSpawnerBlockEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SpawnerBlock extends BlockWithEntity {
/*    */   public static final MapCodec<SpawnerBlock> CODEC = createCodec(SpawnerBlock::new);
/*    */   
/*    */   public MapCodec<SpawnerBlock> getCodec() {
/* 19 */     return CODEC;
/*    */   }
/*    */   
/*    */   public SpawnerBlock(AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 28 */     return (BlockEntity)new MobSpawnerBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 34 */     return validateTicker(type, BlockEntityType.MOB_SPAWNER, world.isClient ? MobSpawnerBlockEntity::clientTick : MobSpawnerBlockEntity::serverTick);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 39 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 40 */     if (dropExperience) {
/* 41 */       int i = 15 + world.random.nextInt(15) + world.random.nextInt(15);
/* 42 */       dropExperience(world, pos, i);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SpawnerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */