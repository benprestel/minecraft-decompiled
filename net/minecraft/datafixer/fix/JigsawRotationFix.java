/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JigsawRotationFix
/*    */   extends BlockPropertyRenameFix
/*    */ {
/*    */   private static final Map<String, String> ORIENTATION_UPDATES = (Map<String, String>)ImmutableMap.builder().put("down", "down_south").put("up", "up_north").put("north", "north_up").put("south", "south_up").put("west", "west_up").put("east", "east_up").build();
/*    */   
/*    */   public JigsawRotationFix(Schema outputSchema) {
/* 19 */     super(outputSchema, "jigsaw_rotation_fix");
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldFix(String id) {
/* 24 */     return id.equals("minecraft:jigsaw");
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> fix(String id, Dynamic<T> properties) {
/* 29 */     String string = properties.get("facing").asString("north");
/* 30 */     return properties.remove("facing").set("orientation", properties.createString(ORIENTATION_UPDATES.getOrDefault(string, string)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\JigsawRotationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */