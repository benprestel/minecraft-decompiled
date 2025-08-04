/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class EntityRavagerRenameFix
/*    */   extends EntityRenameFix
/*    */ {
/*    */   public static final Map<String, String> ITEMS = (Map<String, String>)ImmutableMap.builder().put("minecraft:illager_beast_spawn_egg", "minecraft:ravager_spawn_egg").build();
/*    */   
/*    */   public EntityRavagerRenameFix(Schema schema, boolean bl) {
/* 14 */     super("EntityRavagerRenameFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected String rename(String oldName) {
/* 19 */     return Objects.equals("minecraft:illager_beast", oldName) ? "minecraft:ravager" : oldName;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityRavagerRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */