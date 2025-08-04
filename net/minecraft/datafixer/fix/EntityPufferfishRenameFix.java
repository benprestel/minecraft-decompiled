/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class EntityPufferfishRenameFix
/*    */   extends EntityRenameFix
/*    */ {
/*    */   public static final Map<String, String> RENAMED_FISH = (Map<String, String>)ImmutableMap.builder().put("minecraft:puffer_fish_spawn_egg", "minecraft:pufferfish_spawn_egg").build();
/*    */   
/*    */   public EntityPufferfishRenameFix(Schema schema, boolean bl) {
/* 14 */     super("EntityPufferfishRenameFix", schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected String rename(String oldName) {
/* 19 */     return Objects.equals("minecraft:puffer_fish", oldName) ? "minecraft:pufferfish" : oldName;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityPufferfishRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */