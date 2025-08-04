/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.EnchantingTableBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.screen.EnchantmentScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandlerContext;
/*     */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EnchantingTableBlock extends BlockWithEntity {
/*  31 */   public static final MapCodec<EnchantingTableBlock> CODEC = createCodec(EnchantingTableBlock::new); public static final List<BlockPos> POWER_PROVIDER_OFFSETS; private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 12.0D); static { POWER_PROVIDER_OFFSETS = BlockPos.stream(-2, 0, -2, 2, 1, 2).filter(pos -> (Math.abs(pos.getX()) == 2 || Math.abs(pos.getZ()) == 2)).map(BlockPos::toImmutable).toList(); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<EnchantingTableBlock> getCodec() {
/*  38 */     return CODEC;
/*     */   }
/*     */   
/*     */   public EnchantingTableBlock(AbstractBlock.Settings settings) {
/*  42 */     super(settings);
/*     */   }
/*     */   
/*     */   public static boolean canAccessPowerProvider(World world, BlockPos tablePos, BlockPos providerOffset) {
/*  46 */     return (world.getBlockState(tablePos.add((Vec3i)providerOffset)).isIn(BlockTags.ENCHANTMENT_POWER_PROVIDER) && world.getBlockState(tablePos.add(providerOffset.getX() / 2, providerOffset.getY(), providerOffset.getZ() / 2)).isIn(BlockTags.ENCHANTMENT_POWER_TRANSMITTER));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  53 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  58 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  63 */     super.randomDisplayTick(state, world, pos, random);
/*     */     
/*  65 */     for (BlockPos blockPos : POWER_PROVIDER_OFFSETS) {
/*  66 */       if (random.nextInt(16) == 0 && canAccessPowerProvider(world, pos, blockPos)) {
/*  67 */         world.addParticleClient((ParticleEffect)ParticleTypes.ENCHANT, pos.getX() + 0.5D, pos.getY() + 2.0D, pos.getZ() + 0.5D, (blockPos.getX() + random.nextFloat()) - 0.5D, (blockPos.getY() - random.nextFloat() - 1.0F), (blockPos.getZ() + random.nextFloat()) - 0.5D);
/*     */       }
/*     */     } 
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
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  82 */     return (BlockEntity)new EnchantingTableBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  88 */     return world.isClient ? validateTicker(type, BlockEntityType.ENCHANTING_TABLE, EnchantingTableBlockEntity::tick) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  93 */     if (!world.isClient) {
/*  94 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/*     */     }
/*     */     
/*  97 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/* 103 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 104 */     if (blockEntity instanceof EnchantingTableBlockEntity) {
/* 105 */       Text text = ((Nameable)blockEntity).getDisplayName();
/*     */       
/* 107 */       return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new EnchantmentScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), text);
/*     */     } 
/*     */     
/* 110 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 116 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EnchantingTableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */