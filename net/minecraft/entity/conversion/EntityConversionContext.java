/*   */ package net.minecraft.entity.conversion;
/*   */ 
/*   */ import net.minecraft.entity.mob.MobEntity;
/*   */ import net.minecraft.scoreboard.Team;
/*   */ import org.jetbrains.annotations.Nullable;
/*   */ 
/*   */ public final class EntityConversionContext extends Record {
/*   */   public static EntityConversionContext create(MobEntity entity, boolean keepEquipment, boolean preserveCanPickUpLoot) {
/* 9 */     return new EntityConversionContext(EntityConversionType.SINGLE, keepEquipment, preserveCanPickUpLoot, entity.getScoreboardTeam());
/*   */   }
/*   */   
/*   */   private final EntityConversionType type;
/*   */   private final boolean keepEquipment;
/*   */   private final boolean preserveCanPickUpLoot;
/*   */   @Nullable
/*   */   private final Team team;
/*   */   
/*   */   public EntityConversionContext(EntityConversionType entityConversionType, boolean bl, boolean bl2, @Nullable Team team) {
/*   */     this.type = entityConversionType;
/*   */     this.keepEquipment = bl;
/*   */     this.preserveCanPickUpLoot = bl2;
/*   */     this.team = team;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/conversion/EntityConversionContext;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/entity/conversion/EntityConversionContext;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/conversion/EntityConversionContext;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/entity/conversion/EntityConversionContext;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/conversion/EntityConversionContext;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/entity/conversion/EntityConversionContext;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public EntityConversionType type() {
/*   */     return this.type;
/*   */   }
/*   */   
/*   */   public boolean keepEquipment() {
/*   */     return this.keepEquipment;
/*   */   }
/*   */   
/*   */   public boolean preserveCanPickUpLoot() {
/*   */     return this.preserveCanPickUpLoot;
/*   */   }
/*   */   
/*   */   @Nullable
/*   */   public Team team() {
/*   */     return this.team;
/*   */   }
/*   */   
/*   */   @FunctionalInterface
/*   */   public static interface Finalizer<T extends MobEntity> {
/*   */     void finalizeConversion(T param1T);
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\conversion\EntityConversionContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */