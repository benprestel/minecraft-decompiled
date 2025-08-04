/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema4070
/*    */   extends IdentifierNormalizingSchema {
/*    */   public Schema4070(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 18 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 19 */     schema.registerSimple(map, "minecraft:pale_oak_boat");
/*    */ 
/*    */ 
/*    */     
/* 23 */     schema.register(map, "minecraft:pale_oak_chest_boat", string -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*    */     
/* 25 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema4070.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */