/*    */ package net.minecraft.entity;
/*    */ public final class EntityDimensions extends Record { private final float width;
/*    */   private final float height;
/*    */   private final float eyeHeight;
/*    */   private final EntityAttachments attachments;
/*    */   private final boolean fixed;
/*    */   
/*  8 */   private EntityDimensions(float width, float height, boolean fixed) { this(width, height, getDefaultEyeHeight(height), EntityAttachments.of(width, height), fixed); }
/*    */ 
/*    */   
/*    */   private static float getDefaultEyeHeight(float height) {
/* 12 */     return height * 0.85F;
/*    */   } public EntityDimensions(float f, float g, float h, EntityAttachments entityAttachments, boolean bl) { this.width = f; this.height = g;
/*    */     this.eyeHeight = h;
/*    */     this.attachments = entityAttachments;
/* 16 */     this.fixed = bl; } public Box getBoxAt(Vec3d pos) { return getBoxAt(pos.x, pos.y, pos.z); }
/*    */ 
/*    */   
/*    */   public Box getBoxAt(double x, double y, double z) {
/* 20 */     float f = this.width / 2.0F;
/* 21 */     float g = this.height;
/* 22 */     return new Box(x - f, y, z - f, x + f, y + g, z + f);
/*    */   }
/*    */   
/*    */   public EntityDimensions scaled(float ratio) {
/* 26 */     return scaled(ratio, ratio);
/*    */   }
/*    */   
/*    */   public EntityDimensions scaled(float widthRatio, float heightRatio) {
/* 30 */     if (this.fixed || (widthRatio == 1.0F && heightRatio == 1.0F))
/*    */     {
/*    */ 
/*    */       
/* 34 */       return this; } 
/*    */     return new EntityDimensions(this.width * widthRatio, this.height * heightRatio, this.eyeHeight * heightRatio, this.attachments.scale(widthRatio, heightRatio, widthRatio), false);
/*    */   }
/*    */   public static EntityDimensions changing(float width, float height) {
/* 38 */     return new EntityDimensions(width, height, false);
/*    */   }
/*    */   
/*    */   public static EntityDimensions fixed(float width, float height) {
/* 42 */     return new EntityDimensions(width, height, true);
/*    */   }
/*    */   
/*    */   public EntityDimensions withEyeHeight(float eyeHeight) {
/* 46 */     return new EntityDimensions(this.width, this.height, eyeHeight, this.attachments, this.fixed);
/*    */   }
/*    */   
/*    */   public EntityDimensions withAttachments(EntityAttachments.Builder attachments) {
/* 50 */     return new EntityDimensions(this.width, this.height, this.eyeHeight, attachments.build(this.width, this.height), this.fixed);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/EntityDimensions;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EntityDimensions;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/EntityDimensions;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EntityDimensions;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/EntityDimensions;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/EntityDimensions;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public float height() {
/*    */     return this.height;
/*    */   }
/*    */   
/*    */   public float eyeHeight() {
/*    */     return this.eyeHeight;
/*    */   }
/*    */   
/*    */   public EntityAttachments attachments() {
/*    */     return this.attachments;
/*    */   }
/*    */   
/*    */   public boolean fixed() {
/*    */     return this.fixed;
/*    */   } }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityDimensions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */