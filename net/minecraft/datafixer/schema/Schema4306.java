/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4306 extends IdentifierNormalizingSchema {
/*    */   public Schema4306(int i, Schema schema) {
/* 12 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 17 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 18 */     map.remove("minecraft:potion");
/* 19 */     schema.register(map, "minecraft:splash_potion", () -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/* 20 */     schema.register(map, "minecraft:lingering_potion", () -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/* 21 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4306.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */