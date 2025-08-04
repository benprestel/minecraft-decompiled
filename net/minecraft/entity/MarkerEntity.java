/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.block.piston.PistonBehavior;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.server.network.EntityTrackerEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MarkerEntity extends Entity {
/*    */   public MarkerEntity(EntityType<?> entityType, World world) {
/* 16 */     super(entityType, world);
/* 17 */     this.noClip = true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void tick() {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initDataTracker(DataTracker.Builder builder) {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {}
/*    */ 
/*    */   
/*    */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 38 */     throw new IllegalStateException("Markers should never be sent");
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canAddPassenger(Entity passenger) {
/* 43 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean couldAcceptPassenger() {
/* 48 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void addPassenger(Entity passenger) {
/* 53 */     throw new IllegalStateException("Should never addPassenger without checking couldAcceptPassenger()");
/*    */   }
/*    */ 
/*    */   
/*    */   public PistonBehavior getPistonBehavior() {
/* 58 */     return PistonBehavior.IGNORE;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canAvoidTraps() {
/* 63 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 68 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\MarkerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */