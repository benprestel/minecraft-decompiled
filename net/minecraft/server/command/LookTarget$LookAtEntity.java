/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ 
/*    */ public final class LookAtEntity
/*    */   extends Record
/*    */   implements LookTarget
/*    */ {
/*    */   private final Entity entity;
/*    */   
/*    */   public void look(ServerCommandSource source, Entity entity) {
/* 15 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 16 */       serverPlayerEntity.lookAtEntity(source.getEntityAnchor(), this.entity, this.anchor); }
/*    */     else
/* 18 */     { entity.lookAt(source.getEntityAnchor(), this.anchor.positionAt(this.entity)); }
/*    */   
/*    */   }
/*    */   
/*    */   private final EntityAnchorArgumentType.EntityAnchor anchor;
/*    */   
/*    */   public LookAtEntity(Entity entity, EntityAnchorArgumentType.EntityAnchor entityAnchor) {
/*    */     this.entity = entity;
/*    */     this.anchor = entityAnchor;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/LookTarget$LookAtEntity;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/command/LookTarget$LookAtEntity;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/LookTarget$LookAtEntity;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/command/LookTarget$LookAtEntity;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/LookTarget$LookAtEntity;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/command/LookTarget$LookAtEntity;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Entity entity() {
/*    */     return this.entity;
/*    */   }
/*    */   
/*    */   public EntityAnchorArgumentType.EntityAnchor anchor() {
/*    */     return this.anchor;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\LookTarget$LookAtEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */