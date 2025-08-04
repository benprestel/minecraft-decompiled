/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.CommandBlockExecutor;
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
/*     */ 
/*     */ public class CommandExecutor
/*     */   extends CommandBlockExecutor
/*     */ {
/*     */   public CommandExecutor(CommandBlockMinecartEntity commandBlockMinecartEntity) {}
/*     */   
/*     */   public ServerWorld getWorld() {
/* 105 */     return (ServerWorld)this.field_7745.getWorld();
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/* 110 */     this.field_7745.getDataTracker().set(CommandBlockMinecartEntity.COMMAND, getCommand());
/* 111 */     this.field_7745.getDataTracker().set(CommandBlockMinecartEntity.LAST_OUTPUT, getLastOutput());
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getPos() {
/* 116 */     return this.field_7745.getPos();
/*     */   }
/*     */   
/*     */   public CommandBlockMinecartEntity getMinecart() {
/* 120 */     return this.field_7745;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ServerCommandSource getSource() {
/* 126 */     return new ServerCommandSource((CommandOutput)this, this.field_7745.getPos(), this.field_7745.getRotationClient(), getWorld(), 2, getName().getString(), this.field_7745.getDisplayName(), getWorld().getServer(), this.field_7745);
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
/*     */   
/*     */   public boolean isEditable() {
/* 140 */     return !this.field_7745.isRemoved();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\CommandBlockMinecartEntity$CommandExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */