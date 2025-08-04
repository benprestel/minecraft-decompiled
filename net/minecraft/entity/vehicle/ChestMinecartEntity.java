/*    */ package net.minecraft.entity.vehicle;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.ChestBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.screen.GenericContainerScreenHandler;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class ChestMinecartEntity extends StorageMinecartEntity {
/*    */   public ChestMinecartEntity(EntityType<? extends ChestMinecartEntity> entityType, World world) {
/* 24 */     super(entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item asItem() {
/* 29 */     return Items.CHEST_MINECART;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getPickBlockStack() {
/* 34 */     return new ItemStack((ItemConvertible)Items.CHEST_MINECART);
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 39 */     return 27;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getDefaultContainedBlock() {
/* 44 */     return (BlockState)Blocks.CHEST.getDefaultState().with((Property)ChestBlock.FACING, (Comparable)Direction.NORTH);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getDefaultBlockOffset() {
/* 49 */     return 8;
/*    */   }
/*    */ 
/*    */   
/*    */   public ScreenHandler getScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 54 */     return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x3(syncId, playerInventory, this);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClose(PlayerEntity player) {
/* 59 */     getWorld().emitGameEvent((RegistryEntry)GameEvent.CONTAINER_CLOSE, getPos(), GameEvent.Emitter.of((Entity)player));
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 64 */     ActionResult actionResult = open(player);
/* 65 */     if (actionResult.isAccepted()) { World world = player.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 66 */         emitGameEvent((RegistryEntry)GameEvent.CONTAINER_OPEN, (Entity)player);
/* 67 */         PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true); }
/*    */        }
/*    */     
/* 70 */     return actionResult;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\ChestMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */