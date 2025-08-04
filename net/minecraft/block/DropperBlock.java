/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.dispenser.DispenserBehavior;
/*    */ import net.minecraft.block.dispenser.ItemDispenserBehavior;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.DispenserBlockEntity;
/*    */ import net.minecraft.block.entity.DropperBlockEntity;
/*    */ import net.minecraft.block.entity.HopperBlockEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class DropperBlock extends DispenserBlock {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   public static final MapCodec<DropperBlock> CODEC = createCodec(DropperBlock::new);
/*    */   private static final DispenserBehavior BEHAVIOR = (DispenserBehavior)new ItemDispenserBehavior();
/*    */   
/*    */   public MapCodec<DropperBlock> getCodec() {
/* 29 */     return CODEC;
/*    */   }
/*    */   
/*    */   public DropperBlock(AbstractBlock.Settings settings) {
/* 33 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected DispenserBehavior getBehaviorForItem(World world, ItemStack stack) {
/* 38 */     return BEHAVIOR;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 43 */     return (BlockEntity)new DropperBlockEntity(pos, state);
/*    */   }
/*    */   
/*    */   protected void dispense(ServerWorld world, BlockState state, BlockPos pos) {
/*    */     ItemStack itemStack2;
/* 48 */     DispenserBlockEntity dispenserBlockEntity = world.getBlockEntity(pos, BlockEntityType.DROPPER).orElse(null);
/* 49 */     if (dispenserBlockEntity == null) {
/* 50 */       LOGGER.warn("Ignoring dispensing attempt for Dropper without matching block entity at {}", pos); return;
/*    */     } 
/* 52 */     BlockPointer blockPointer = new BlockPointer(world, pos, state, dispenserBlockEntity);
/* 53 */     int i = dispenserBlockEntity.chooseNonEmptySlot(world.random);
/* 54 */     if (i < 0) {
/* 55 */       world.syncWorldEvent(1001, pos, 0); return;
/*    */     } 
/* 57 */     ItemStack itemStack = dispenserBlockEntity.getStack(i);
/* 58 */     if (itemStack.isEmpty())
/* 59 */       return;  Direction direction = (Direction)world.getBlockState(pos).get((Property)FACING);
/* 60 */     Inventory inventory = HopperBlockEntity.getInventoryAt((World)world, pos.offset(direction));
/*    */     
/* 62 */     if (inventory == null) {
/* 63 */       itemStack2 = BEHAVIOR.dispense(blockPointer, itemStack);
/*    */     } else {
/* 65 */       itemStack2 = HopperBlockEntity.transfer((Inventory)dispenserBlockEntity, inventory, itemStack.copyWithCount(1), direction.getOpposite());
/* 66 */       if (itemStack2.isEmpty()) {
/* 67 */         itemStack2 = itemStack.copy();
/* 68 */         itemStack2.decrement(1);
/*    */       } else {
/* 70 */         itemStack2 = itemStack.copy();
/*    */       } 
/*    */     } 
/*    */     
/* 74 */     dispenserBlockEntity.setStack(i, itemStack2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DropperBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */