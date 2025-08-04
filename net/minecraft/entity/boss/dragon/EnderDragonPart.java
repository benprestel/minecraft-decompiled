/*    */ package net.minecraft.entity.boss.dragon;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityDimensions;
/*    */ import net.minecraft.entity.EntityPose;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.server.network.EntityTrackerEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EnderDragonPart extends Entity {
/*    */   public final EnderDragonEntity owner;
/*    */   public final String name;
/*    */   private final EntityDimensions partDimensions;
/*    */   
/*    */   public EnderDragonPart(EnderDragonEntity owner, String name, float width, float height) {
/* 23 */     super(owner.getType(), owner.getWorld());
/* 24 */     this.partDimensions = EntityDimensions.changing(width, height);
/* 25 */     calculateDimensions();
/* 26 */     this.owner = owner;
/* 27 */     this.name = name;
/*    */   }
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
/*    */   public boolean canHit() {
/* 44 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public ItemStack getPickBlockStack() {
/* 50 */     return this.owner.getPickBlockStack();
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 55 */     return isAlwaysInvulnerableTo(source) ? false : this.owner.damagePart(world, this, source, amount);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isPartOf(Entity entity) {
/* 60 */     return (this == entity || this.owner == entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 65 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */   
/*    */   public EntityDimensions getDimensions(EntityPose pose) {
/* 70 */     return this.partDimensions;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldSave() {
/* 75 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\dragon\EnderDragonPart.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */