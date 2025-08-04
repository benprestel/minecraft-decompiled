/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.EnumMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EntityAttachments {
/*     */   private final Map<EntityAttachmentType, List<Vec3d>> points;
/*     */   
/*     */   EntityAttachments(Map<EntityAttachmentType, List<Vec3d>> points) {
/*  16 */     this.points = points;
/*     */   }
/*     */   
/*     */   public static EntityAttachments of(float width, float height) {
/*  20 */     return builder().build(width, height);
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  24 */     return new Builder();
/*     */   }
/*     */   
/*     */   public EntityAttachments scale(float xScale, float yScale, float zScale) {
/*  28 */     return new EntityAttachments(Util.mapEnum(EntityAttachmentType.class, type -> {
/*     */             List<Vec3d> list = new ArrayList<>();
/*     */             for (Vec3d vec3d : this.points.get(type)) {
/*     */               list.add(vec3d.multiply(f, g, h));
/*     */             }
/*     */             return list;
/*     */           }));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getPointNullable(EntityAttachmentType type, int index, float yaw) {
/*  41 */     List<Vec3d> list = this.points.get(type);
/*  42 */     return (index < 0 || index >= list.size()) ? null : rotatePoint(list.get(index), yaw);
/*     */   }
/*     */   
/*     */   public Vec3d getPoint(EntityAttachmentType type, int index, float yaw) {
/*  46 */     Vec3d vec3d = getPointNullable(type, index, yaw);
/*  47 */     if (vec3d == null) {
/*  48 */       throw new IllegalStateException("Had no attachment point of type: " + String.valueOf(type) + " for index: " + index);
/*     */     }
/*  50 */     return vec3d;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getPointOrDefault(EntityAttachmentType type) {
/*  55 */     List<Vec3d> list = this.points.get(type);
/*  56 */     if (list == null || list.isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  65 */       throw new IllegalStateException("No attachment points of type: PASSENGER"); } 
/*     */     Vec3d vec3d = Vec3d.ZERO;
/*     */     for (Vec3d vec3d2 : list)
/*     */       vec3d = vec3d.add(vec3d2); 
/*     */     return vec3d.multiply((1.0F / list.size())); } public Vec3d getPointOrDefault(EntityAttachmentType type, int index, float yaw) {
/*  70 */     List<Vec3d> list = this.points.get(type);
/*  71 */     if (list.isEmpty()) {
/*  72 */       throw new IllegalStateException("Had no attachment points of type: " + String.valueOf(type));
/*     */     }
/*  74 */     Vec3d vec3d = list.get(MathHelper.clamp(index, 0, list.size() - 1));
/*  75 */     return rotatePoint(vec3d, yaw);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vec3d rotatePoint(Vec3d point, float yaw) {
/*  80 */     return point.rotateY(-yaw * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */   {
/*  87 */     private final Map<EntityAttachmentType, List<Vec3d>> points = new EnumMap<>(EntityAttachmentType.class);
/*     */     
/*     */     public Builder add(EntityAttachmentType type, float x, float y, float z) {
/*  90 */       return add(type, new Vec3d(x, y, z));
/*     */     }
/*     */     
/*     */     public Builder add(EntityAttachmentType type, Vec3d point) {
/*  94 */       ((List<Vec3d>)this.points.computeIfAbsent(type, list -> new ArrayList(1))).add(point);
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public EntityAttachments build(float width, float height) {
/*  99 */       Map<EntityAttachmentType, List<Vec3d>> map = Util.mapEnum(EntityAttachmentType.class, type -> {
/*     */             List<Vec3d> list = this.points.get(type);
/*     */             return (list == null) ? type.createPoint(f, g) : List.<Vec3d>copyOf(list);
/*     */           });
/* 103 */       return new EntityAttachments(map);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityAttachments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */