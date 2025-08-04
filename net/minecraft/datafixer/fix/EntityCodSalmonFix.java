/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EntityCodSalmonFix
/*    */   extends EntityRenameFix
/*    */ {
/*    */   public static final Map<String, String> ENTITIES = (Map<String, String>)ImmutableMap.builder().put("minecraft:salmon_mob", "minecraft:salmon").put("minecraft:cod_mob", "minecraft:cod").build();
/*    */   public static final Map<String, String> SPAWN_EGGS = (Map<String, String>)ImmutableMap.builder().put("minecraft:salmon_mob_spawn_egg", "minecraft:salmon_spawn_egg").put("minecraft:cod_mob_spawn_egg", "minecraft:cod_spawn_egg").build();
/*    */   
/*    */   public EntityCodSalmonFix(Schema schema, boolean bl) {
/* 18 */     super("EntityCodSalmonFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected String rename(String oldName) {
/* 23 */     return ENTITIES.getOrDefault(oldName, oldName);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityCodSalmonFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */