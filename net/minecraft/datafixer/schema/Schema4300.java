/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4300
/*    */   extends IdentifierNormalizingSchema {
/*    */   public Schema4300(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 18 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 19 */     schema.register(map, "minecraft:llama", string -> method_66634(schema));
/* 20 */     schema.register(map, "minecraft:trader_llama", string -> method_66634(schema));
/* 21 */     schema.register(map, "minecraft:donkey", string -> method_66634(schema));
/* 22 */     schema.register(map, "minecraft:mule", string -> method_66634(schema));
/* 23 */     schema.registerSimple(map, "minecraft:horse");
/* 24 */     schema.registerSimple(map, "minecraft:skeleton_horse");
/* 25 */     schema.registerSimple(map, "minecraft:zombie_horse");
/* 26 */     return map;
/*    */   }
/*    */   
/*    */   private static TypeTemplate method_66634(Schema schema) {
/* 30 */     return DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4300.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */