/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema1906
/*    */   extends IdentifierNormalizingSchema {
/*    */   public Schema1906(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 18 */     Map<String, Supplier<TypeTemplate>> map = super.registerBlockEntities(schema);
/* 19 */     method_16052(schema, map, "minecraft:barrel");
/* 20 */     method_16052(schema, map, "minecraft:smoker");
/* 21 */     method_16052(schema, map, "minecraft:blast_furnace");
/* 22 */     schema.register(map, "minecraft:lectern", name -> DSL.optionalFields("Book", TypeReferences.ITEM_STACK.in(schema)));
/* 23 */     schema.registerSimple(map, "minecraft:bell");
/* 24 */     return map;
/*    */   }
/*    */   
/*    */   protected static void method_16052(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) {
/* 28 */     schema.register(map, name, () -> Schema1458.itemsAndCustomName(schema));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1906.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */