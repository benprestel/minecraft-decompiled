/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.Vec3d;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum EntityAnchor
/*    */ {
/*    */   FEET, EYES;
/*    */   static final Map<String, EntityAnchor> ANCHORS;
/*    */   private final String id;
/*    */   private final BiFunction<Vec3d, Entity, Vec3d> offset;
/*    */   
/*    */   static {
/* 61 */     FEET = new EntityAnchor("FEET", 0, "feet", (pos, entity) -> pos);
/* 62 */     EYES = new EntityAnchor("EYES", 1, "eyes", (pos, entity) -> new Vec3d(pos.x, pos.y + entity.getStandingEyeHeight(), pos.z)); } static { ANCHORS = (Map<String, EntityAnchor>)Util.make(Maps.newHashMap(), map -> {
/*    */           for (EntityAnchor entityAnchor : values()) {
/*    */             map.put(entityAnchor.id, entityAnchor);
/*    */           }
/*    */         }); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   EntityAnchor(String id, BiFunction<Vec3d, Entity, Vec3d> offset) {
/* 75 */     this.id = id;
/* 76 */     this.offset = offset;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static EntityAnchor fromId(String id) {
/* 81 */     return ANCHORS.get(id);
/*    */   }
/*    */   
/*    */   public Vec3d positionAt(Entity entity) {
/* 85 */     return this.offset.apply(entity.getPos(), entity);
/*    */   }
/*    */   
/*    */   public Vec3d positionAt(ServerCommandSource source) {
/* 89 */     Entity entity = source.getEntity();
/* 90 */     return (entity == null) ? source.getPosition() : this.offset.apply(source.getPosition(), entity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\EntityAnchorArgumentType$EntityAnchor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */