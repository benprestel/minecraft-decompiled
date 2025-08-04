/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class ConcretePowderBlock extends FallingBlock {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("concrete").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ConcretePowderBlock::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<ConcretePowderBlock> CODEC;
/*    */   private final Block hardenedState;
/*    */   
/*    */   public MapCodec<ConcretePowderBlock> getCodec() {
/* 26 */     return CODEC;
/*    */   }
/*    */   
/*    */   public ConcretePowderBlock(Block hardened, AbstractBlock.Settings settings) {
/* 30 */     super(settings);
/* 31 */     this.hardenedState = hardened;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) {
/* 36 */     if (shouldHarden((BlockView)world, pos, currentStateInPos)) {
/* 37 */       world.setBlockState(pos, this.hardenedState.getDefaultState(), 3);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 43 */     World world = ctx.getWorld();
/* 44 */     BlockPos blockPos = ctx.getBlockPos();
/* 45 */     BlockState blockState = world.getBlockState(blockPos);
/* 46 */     return shouldHarden((BlockView)world, blockPos, blockState) ? this.hardenedState.getDefaultState() : super.getPlacementState(ctx);
/*    */   }
/*    */   
/*    */   private static boolean shouldHarden(BlockView world, BlockPos pos, BlockState state) {
/* 50 */     return (hardensIn(state) || hardensOnAnySide(world, pos));
/*    */   }
/*    */   
/*    */   private static boolean hardensOnAnySide(BlockView world, BlockPos pos) {
/* 54 */     boolean bl = false;
/* 55 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*    */     
/* 57 */     for (Direction direction : Direction.values()) {
/* 58 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 59 */       if (direction != Direction.DOWN || hardensIn(blockState)) {
/* 60 */         mutable.set((Vec3i)pos, direction);
/* 61 */         blockState = world.getBlockState((BlockPos)mutable);
/* 62 */         if (hardensIn(blockState) && !blockState.isSideSolidFullSquare(world, pos, direction.getOpposite())) {
/* 63 */           bl = true;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 69 */     return bl;
/*    */   }
/*    */   
/*    */   private static boolean hardensIn(BlockState state) {
/* 73 */     return state.getFluidState().isIn(FluidTags.WATER);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 87 */     if (hardensOnAnySide((BlockView)world, pos))
/* 88 */       return this.hardenedState.getDefaultState(); 
/* 89 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColor(BlockState state, BlockView world, BlockPos pos) {
/* 94 */     return (state.getMapColor(world, pos)).color;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ConcretePowderBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */