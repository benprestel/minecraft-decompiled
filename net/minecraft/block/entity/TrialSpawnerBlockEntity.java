/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.TrialSpawnerBlock;
/*    */ import net.minecraft.block.enums.TrialSpawnerState;
/*    */ import net.minecraft.block.spawner.EntityDetector;
/*    */ import net.minecraft.block.spawner.TrialSpawnerLogic;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class TrialSpawnerBlockEntity
/*    */   extends BlockEntity implements Spawner, TrialSpawnerLogic.TrialSpawner {
/*    */   public TrialSpawnerBlockEntity(BlockPos pos, BlockState state) {
/* 25 */     super(BlockEntityType.TRIAL_SPAWNER, pos, state); this.logic = createDefaultLogic();
/*    */   }
/*    */   private final TrialSpawnerLogic logic;
/*    */   private TrialSpawnerLogic createDefaultLogic() {
/* 29 */     EntityDetector entityDetector = EntityDetector.SURVIVAL_PLAYERS;
/* 30 */     EntityDetector.Selector selector = EntityDetector.Selector.IN_WORLD;
/* 31 */     return new TrialSpawnerLogic(TrialSpawnerLogic.FullConfig.DEFAULT, this, entityDetector, selector);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readData(ReadView view) {
/* 36 */     super.readData(view);
/* 37 */     this.logic.readData(view);
/* 38 */     if (this.world != null) {
/* 39 */       updateListeners();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeData(WriteView view) {
/* 45 */     super.writeData(view);
/* 46 */     this.logic.writeData(view);
/*    */   }
/*    */   
/*    */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 50 */     return BlockEntityUpdateS2CPacket.create(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 55 */     return this.logic.getData().getSpawnDataNbt((TrialSpawnerState)getCachedState().get((Property)TrialSpawnerBlock.TRIAL_SPAWNER_STATE));
/*    */   }
/*    */ 
/*    */   
/*    */   public void setEntityType(EntityType<?> type, Random random) {
/* 60 */     if (this.world == null) {
/* 61 */       Util.logErrorOrPause("Expected non-null level"); return;
/*    */     } 
/* 63 */     this.logic.setEntityType(type, this.world);
/* 64 */     markDirty();
/*    */   }
/*    */ 
/*    */   
/*    */   public TrialSpawnerLogic getSpawner() {
/* 69 */     return this.logic;
/*    */   }
/*    */ 
/*    */   
/*    */   public TrialSpawnerState getSpawnerState() {
/* 74 */     if (!getCachedState().contains((Property)Properties.TRIAL_SPAWNER_STATE))
/* 75 */       return TrialSpawnerState.INACTIVE; 
/* 76 */     return (TrialSpawnerState)getCachedState().get((Property)Properties.TRIAL_SPAWNER_STATE);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setSpawnerState(World world, TrialSpawnerState spawnerState) {
/* 81 */     markDirty();
/* 82 */     world.setBlockState(this.pos, (BlockState)getCachedState().with((Property)Properties.TRIAL_SPAWNER_STATE, (Comparable)spawnerState));
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateListeners() {
/* 87 */     markDirty();
/* 88 */     if (this.world != null)
/* 89 */       this.world.updateListeners(this.pos, getCachedState(), getCachedState(), 3); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\TrialSpawnerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */