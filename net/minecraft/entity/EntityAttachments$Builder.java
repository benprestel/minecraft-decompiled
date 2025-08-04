/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.Vec3d;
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
/*     */ public class Builder
/*     */ {
/*  87 */   private final Map<EntityAttachmentType, List<Vec3d>> points = new EnumMap<>(EntityAttachmentType.class);
/*     */   
/*     */   public Builder add(EntityAttachmentType type, float x, float y, float z) {
/*  90 */     return add(type, new Vec3d(x, y, z));
/*     */   }
/*     */   
/*     */   public Builder add(EntityAttachmentType type, Vec3d point) {
/*  94 */     ((List<Vec3d>)this.points.computeIfAbsent(type, list -> new ArrayList(1))).add(point);
/*  95 */     return this;
/*     */   }
/*     */   
/*     */   public EntityAttachments build(float width, float height) {
/*  99 */     Map<EntityAttachmentType, List<Vec3d>> map = Util.mapEnum(EntityAttachmentType.class, type -> {
/*     */           List<Vec3d> list = this.points.get(type);
/*     */           return (list == null) ? type.createPoint(f, g) : List.<Vec3d>copyOf(list);
/*     */         });
/* 103 */     return new EntityAttachments(map);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityAttachments$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */