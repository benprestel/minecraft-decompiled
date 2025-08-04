/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*    */ import java.util.Map;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class Schema1451v3
/*    */   extends IdentifierNormalizingSchema {
/*    */   public Schema1451v3(int i, Schema schema) {
/* 13 */     super(i, schema);
/*    */   }
/*    */ 
/*    */   
/*    */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/* 18 */     Map<String, Supplier<TypeTemplate>> map = super.registerEntities(schema);
/* 19 */     schema.registerSimple(map, "minecraft:egg");
/* 20 */     schema.registerSimple(map, "minecraft:ender_pearl");
/* 21 */     schema.registerSimple(map, "minecraft:fireball");
/* 22 */     schema.register(map, "minecraft:potion", name -> DSL.optionalFields("Potion", TypeReferences.ITEM_STACK.in(schema)));
/* 23 */     schema.registerSimple(map, "minecraft:small_fireball");
/* 24 */     schema.registerSimple(map, "minecraft:snowball");
/* 25 */     schema.registerSimple(map, "minecraft:wither_skull");
/* 26 */     schema.registerSimple(map, "minecraft:xp_bottle");
/* 27 */     schema.register(map, "minecraft:arrow", () -> DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/* 28 */     schema.register(map, "minecraft:enderman", () -> DSL.optionalFields("carriedBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 32 */     schema.register(map, "minecraft:falling_block", () -> DSL.optionalFields("BlockState", TypeReferences.BLOCK_STATE.in(schema), "TileEntityData", TypeReferences.BLOCK_ENTITY.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 36 */     schema.register(map, "minecraft:spectral_arrow", () -> DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 40 */     schema.register(map, "minecraft:chest_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 47 */     schema.register(map, "minecraft:commandblock_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "LastOutput", TypeReferences.TEXT_COMPONENT.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 51 */     schema.register(map, "minecraft:furnace_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 55 */     schema.register(map, "minecraft:hopper_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*    */ 
/*    */ 
/*    */     
/* 59 */     schema.register(map, "minecraft:minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/*    */ 
/*    */ 
/*    */     
/* 63 */     schema.register(map, "minecraft:spawner_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), TypeReferences.UNTAGGED_SPAWNER.in(schema)));
/*    */     
/* 65 */     schema.register(map, "minecraft:tnt_minecart", () -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/* 66 */     return map;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1451v3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */