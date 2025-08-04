/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.StructureBlockBlockEntity;
/*    */ import net.minecraft.block.enums.StructureBlockMode;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class StructureBlock extends BlockWithEntity implements OperatorBlock {
/*    */   public static final MapCodec<StructureBlock> CODEC = createCodec(StructureBlock::new);
/*    */   public static final EnumProperty<StructureBlockMode> MODE = Properties.STRUCTURE_BLOCK_MODE;
/*    */   
/*    */   public MapCodec<StructureBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   
/*    */   public StructureBlock(AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)MODE, (Comparable)StructureBlockMode.LOAD));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 37 */     return (BlockEntity)new StructureBlockBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 42 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 43 */     if (blockEntity instanceof StructureBlockBlockEntity) {
/* 44 */       return ((StructureBlockBlockEntity)blockEntity).openScreen(player) ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.PASS;
/*    */     }
/* 46 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/* 52 */     if (world.isClient)
/* 53 */       return;  if (placer != null) {
/* 54 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/* 55 */       if (blockEntity instanceof StructureBlockBlockEntity) {
/* 56 */         ((StructureBlockBlockEntity)blockEntity).setAuthor(placer);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 64 */     builder.add(new Property[] { (Property)MODE });
/*    */   }
/*    */ 
/*    */   
/*    */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 69 */     if (!(world instanceof ServerWorld))
/* 70 */       return;  BlockEntity blockEntity = world.getBlockEntity(pos); if (!(blockEntity instanceof StructureBlockBlockEntity)) return;  StructureBlockBlockEntity structureBlockBlockEntity = (StructureBlockBlockEntity)blockEntity;
/* 71 */     boolean bl = world.isReceivingRedstonePower(pos);
/* 72 */     boolean bl2 = structureBlockBlockEntity.isPowered();
/* 73 */     if (bl && !bl2) {
/* 74 */       structureBlockBlockEntity.setPowered(true);
/* 75 */       doAction((ServerWorld)world, structureBlockBlockEntity);
/* 76 */     } else if (!bl && bl2) {
/* 77 */       structureBlockBlockEntity.setPowered(false);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private void doAction(ServerWorld world, StructureBlockBlockEntity blockEntity) {
/* 84 */     switch (null.field_11587[blockEntity.getMode().ordinal()]) {
/*    */       case 1:
/* 86 */         blockEntity.saveStructure(false);
/*    */         break;
/*    */       case 2:
/* 89 */         blockEntity.loadAndPlaceStructure(world);
/*    */         break;
/*    */       case 3:
/* 92 */         blockEntity.unloadStructure();
/*    */         break;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StructureBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */