/*    */ package net.minecraft.entity.vehicle;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.spawner.MobSpawnerLogic;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SpawnerMinecartEntity
/*    */   extends AbstractMinecartEntity
/*    */ {
/*    */   private final MobSpawnerLogic logic;
/*    */   private final Runnable ticker;
/*    */   
/*    */   public SpawnerMinecartEntity(EntityType<? extends SpawnerMinecartEntity> entityType, World world) {
/* 26 */     super(entityType, world); this.logic = new MobSpawnerLogic(this) { public void sendStatus(World world, BlockPos pos, int status) { world.sendEntityStatus(this.field_7747, (byte)status); } }
/* 27 */       ; this.ticker = getTicker(world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item asItem() {
/* 32 */     return Items.MINECART;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getPickBlockStack() {
/* 37 */     return new ItemStack((ItemConvertible)Items.MINECART);
/*    */   }
/*    */   
/*    */   private Runnable getTicker(World world) {
/* 41 */     return (world instanceof ServerWorld) ? (() -> this.logic.serverTick((ServerWorld)world, getBlockPos())) : (() -> this.logic.clientTick(world, getBlockPos()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockState getDefaultContainedBlock() {
/* 48 */     return Blocks.SPAWNER.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 53 */     super.readCustomData(view);
/* 54 */     this.logic.readData(getWorld(), getBlockPos(), view);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 59 */     super.writeCustomData(view);
/* 60 */     this.logic.writeData(view);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handleStatus(byte status) {
/* 65 */     this.logic.handleStatus(getWorld(), status);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 70 */     super.tick();
/* 71 */     this.ticker.run();
/*    */   }
/*    */   
/*    */   public MobSpawnerLogic getLogic() {
/* 75 */     return this.logic;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\SpawnerMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */