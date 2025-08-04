/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.SkullBlockEntity;
/*     */ import net.minecraft.block.pattern.BlockPattern;
/*     */ import net.minecraft.block.pattern.BlockPatternBuilder;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.boss.WitherEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.block.BlockStatePredicate;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WitherSkullBlock extends SkullBlock {
/*     */   public static final MapCodec<WitherSkullBlock> CODEC = createCodec(WitherSkullBlock::new);
/*     */   
/*     */   public MapCodec<WitherSkullBlock> getCodec() {
/*  33 */     return CODEC;
/*     */   } @Nullable
/*     */   private static BlockPattern witherBossPattern; @Nullable
/*     */   private static BlockPattern witherDispenserPattern; public WitherSkullBlock(AbstractBlock.Settings settings) {
/*  37 */     super(SkullBlock.Type.WITHER_SKELETON, settings);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/*  42 */     onPlaced(world, pos);
/*     */   }
/*     */   
/*     */   public static void onPlaced(World world, BlockPos pos) {
/*  46 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof SkullBlockEntity) { SkullBlockEntity skullBlockEntity = (SkullBlockEntity)blockEntity;
/*  47 */       onPlaced(world, pos, skullBlockEntity); }
/*     */   
/*     */   }
/*     */   
/*     */   public static void onPlaced(World world, BlockPos pos, SkullBlockEntity blockEntity) {
/*  52 */     if (world.isClient)
/*  53 */       return;  BlockState blockState = blockEntity.getCachedState();
/*  54 */     boolean bl = (blockState.isOf(Blocks.WITHER_SKELETON_SKULL) || blockState.isOf(Blocks.WITHER_SKELETON_WALL_SKULL));
/*  55 */     if (!bl || pos.getY() < world.getBottomY() || world.getDifficulty() == Difficulty.PEACEFUL)
/*  56 */       return;  BlockPattern.Result result = getWitherBossPattern().searchAround((WorldView)world, pos);
/*  57 */     if (result == null)
/*  58 */       return;  WitherEntity witherEntity = (WitherEntity)EntityType.WITHER.create(world, SpawnReason.TRIGGERED);
/*  59 */     if (witherEntity != null) {
/*  60 */       CarvedPumpkinBlock.breakPatternBlocks(world, result);
/*  61 */       BlockPos blockPos = result.translate(1, 2, 0).getBlockPos();
/*  62 */       witherEntity.refreshPositionAndAngles(blockPos.getX() + 0.5D, blockPos.getY() + 0.55D, blockPos.getZ() + 0.5D, (result.getForwards().getAxis() == Direction.Axis.X) ? 0.0F : 90.0F, 0.0F);
/*     */ 
/*     */       
/*  65 */       witherEntity.bodyYaw = (result.getForwards().getAxis() == Direction.Axis.X) ? 0.0F : 90.0F;
/*  66 */       witherEntity.onSummoned();
/*     */       
/*  68 */       for (ServerPlayerEntity serverPlayerEntity : world.getNonSpectatingEntities(ServerPlayerEntity.class, witherEntity.getBoundingBox().expand(50.0D))) {
/*  69 */         Criteria.SUMMONED_ENTITY.trigger(serverPlayerEntity, (Entity)witherEntity);
/*     */       }
/*     */       
/*  72 */       world.spawnEntity((Entity)witherEntity);
/*  73 */       CarvedPumpkinBlock.updatePatternBlocks(world, result);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canDispense(World world, BlockPos pos, ItemStack stack) {
/*  81 */     if (stack.isOf(Items.WITHER_SKELETON_SKULL) && pos.getY() >= world.getBottomY() + 2 && world.getDifficulty() != Difficulty.PEACEFUL && !world.isClient)
/*  82 */       return (getWitherDispenserPattern().searchAround((WorldView)world, pos) != null); 
/*  83 */     return false;
/*     */   }
/*     */   
/*     */   private static BlockPattern getWitherBossPattern() {
/*  87 */     if (witherBossPattern == null)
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
/*  98 */       witherBossPattern = BlockPatternBuilder.start().aisle(new String[] { "^^^", "###", "~#~" }).where('#', pos -> pos.getBlockState().isIn(BlockTags.WITHER_SUMMON_BASE_BLOCKS)).where('^', CachedBlockPosition.matchesBlockState(BlockStatePredicate.forBlock(Blocks.WITHER_SKELETON_SKULL).or((Predicate)BlockStatePredicate.forBlock(Blocks.WITHER_SKELETON_WALL_SKULL)))).where('~', pos -> pos.getBlockState().isAir()).build();
/*     */     }
/*     */     
/* 101 */     return witherBossPattern;
/*     */   }
/*     */   
/*     */   private static BlockPattern getWitherDispenserPattern() {
/* 105 */     if (witherDispenserPattern == null)
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 110 */       witherDispenserPattern = BlockPatternBuilder.start().aisle(new String[] { "   ", "###", "~#~" }).where('#', pos -> pos.getBlockState().isIn(BlockTags.WITHER_SUMMON_BASE_BLOCKS)).where('~', pos -> pos.getBlockState().isAir()).build();
/*     */     }
/*     */     
/* 113 */     return witherDispenserPattern;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WitherSkullBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */