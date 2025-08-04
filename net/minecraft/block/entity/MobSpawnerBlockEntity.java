/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.spawner.MobSpawnerEntry;
/*    */ import net.minecraft.block.spawner.MobSpawnerLogic;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ 
/*    */ public class MobSpawnerBlockEntity
/*    */   extends BlockEntity
/*    */   implements Spawner
/*    */ {
/*    */   private final MobSpawnerLogic logic;
/*    */   
/*    */   public MobSpawnerBlockEntity(BlockPos pos, BlockState state) {
/* 38 */     super(BlockEntityType.MOB_SPAWNER, pos, state); this.logic = new MobSpawnerLogic(this) { public void sendStatus(World world, BlockPos pos, int status) { world.addSyncedBlockEvent(pos, Blocks.SPAWNER, status, 0); } public void setSpawnEntry(@Nullable World world, BlockPos pos, MobSpawnerEntry spawnEntry) { super.setSpawnEntry(world, pos, spawnEntry); if (world != null) {
/*    */             BlockState blockState = world.getBlockState(pos);
/*    */             world.updateListeners(pos, blockState, blockState, 260);
/*    */           }  } }
/*    */       ;
/* 43 */   } protected void readData(ReadView view) { super.readData(view);
/* 44 */     this.logic.readData(this.world, this.pos, view); }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void writeData(WriteView view) {
/* 49 */     super.writeData(view);
/* 50 */     this.logic.writeData(view);
/*    */   }
/*    */   
/*    */   public static void clientTick(World world, BlockPos pos, BlockState state, MobSpawnerBlockEntity blockEntity) {
/* 54 */     blockEntity.logic.clientTick(world, pos);
/*    */   }
/*    */   
/*    */   public static void serverTick(World world, BlockPos pos, BlockState state, MobSpawnerBlockEntity blockEntity) {
/* 58 */     blockEntity.logic.serverTick((ServerWorld)world, pos);
/*    */   }
/*    */   
/*    */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 62 */     return BlockEntityUpdateS2CPacket.create(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 67 */     NbtCompound nbtCompound = createComponentlessNbt(registries);
/* 68 */     nbtCompound.remove("SpawnPotentials");
/* 69 */     return nbtCompound;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onSyncedBlockEvent(int type, int data) {
/* 74 */     return this.logic.handleStatus(this.world, type) ? true : super.onSyncedBlockEvent(type, data);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setEntityType(EntityType<?> type, Random random) {
/* 79 */     this.logic.setEntityId(type, this.world, random, this.pos);
/* 80 */     markDirty();
/*    */   }
/*    */   
/*    */   public MobSpawnerLogic getLogic() {
/* 84 */     return this.logic;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\MobSpawnerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */