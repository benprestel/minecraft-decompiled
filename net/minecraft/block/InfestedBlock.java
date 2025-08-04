/*    */ package net.minecraft.block;
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.mob.SilverfishEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class InfestedBlock extends Block {
/*    */   public static final MapCodec<InfestedBlock> CODEC;
/* 22 */   private static final Map<Block, Block> REGULAR_TO_INFESTED_BLOCK = Maps.newIdentityHashMap(); private final Block regularBlock; private static final Map<BlockState, BlockState> REGULAR_TO_INFESTED_STATE = Maps.newIdentityHashMap(), INFESTED_TO_REGULAR_STATE = Maps.newIdentityHashMap(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("host").forGetter(InfestedBlock::getRegularBlock), (App)createSettingsCodec()).apply((Applicative)instance, InfestedBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<? extends InfestedBlock> getCodec() {
/* 32 */     return CODEC;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InfestedBlock(Block regularBlock, AbstractBlock.Settings settings) {
/* 42 */     super(settings.hardness(regularBlock.getHardness() / 2.0F).resistance(0.75F));
/* 43 */     this.regularBlock = regularBlock;
/* 44 */     REGULAR_TO_INFESTED_BLOCK.put(regularBlock, this);
/*    */   }
/*    */   
/*    */   public Block getRegularBlock() {
/* 48 */     return this.regularBlock;
/*    */   }
/*    */   
/*    */   public static boolean isInfestable(BlockState block) {
/* 52 */     return REGULAR_TO_INFESTED_BLOCK.containsKey(block.getBlock());
/*    */   }
/*    */   
/*    */   private void spawnSilverfish(ServerWorld world, BlockPos pos) {
/* 56 */     SilverfishEntity silverfishEntity = (SilverfishEntity)EntityType.SILVERFISH.create((World)world, SpawnReason.TRIGGERED);
/* 57 */     if (silverfishEntity != null) {
/* 58 */       silverfishEntity.refreshPositionAndAngles(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, 0.0F, 0.0F);
/* 59 */       world.spawnEntity((Entity)silverfishEntity);
/* 60 */       silverfishEntity.playSpawnEffects();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 66 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/* 67 */     if (world.getGameRules().getBoolean(GameRules.DO_TILE_DROPS) && !EnchantmentHelper.hasAnyEnchantmentsIn(tool, EnchantmentTags.PREVENTS_INFESTED_SPAWNS)) {
/* 68 */       spawnSilverfish(world, pos);
/*    */     }
/*    */   }
/*    */   
/*    */   public static BlockState fromRegularState(BlockState regularState) {
/* 73 */     return copyProperties(REGULAR_TO_INFESTED_STATE, regularState, () -> ((Block)REGULAR_TO_INFESTED_BLOCK.get(blockState.getBlock())).getDefaultState());
/*    */   }
/*    */   
/*    */   public BlockState toRegularState(BlockState infestedState) {
/* 77 */     return copyProperties(INFESTED_TO_REGULAR_STATE, infestedState, () -> getRegularBlock().getDefaultState());
/*    */   }
/*    */   
/*    */   private static BlockState copyProperties(Map<BlockState, BlockState> stateMap, BlockState fromState, Supplier<BlockState> toStateSupplier) {
/* 81 */     return stateMap.computeIfAbsent(fromState, infestedState -> {
/*    */           BlockState blockState = supplier.get();
/*    */           for (Property property : infestedState.getProperties())
/*    */             blockState = blockState.contains(property) ? (BlockState)blockState.with(property, infestedState.get(property)) : blockState; 
/*    */           return blockState;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\InfestedBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */