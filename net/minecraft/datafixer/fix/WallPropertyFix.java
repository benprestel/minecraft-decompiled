/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.TypeReferences;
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
/*    */ public class WallPropertyFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> TARGET_BLOCK_IDS = (Set<String>)ImmutableSet.of("minecraft:andesite_wall", "minecraft:brick_wall", "minecraft:cobblestone_wall", "minecraft:diorite_wall", "minecraft:end_stone_brick_wall", "minecraft:granite_wall", (Object[])new String[] { "minecraft:mossy_cobblestone_wall", "minecraft:mossy_stone_brick_wall", "minecraft:nether_brick_wall", "minecraft:prismarine_wall", "minecraft:red_nether_brick_wall", "minecraft:red_sandstone_wall", "minecraft:sandstone_wall", "minecraft:stone_brick_wall" });
/*    */   
/*    */   public WallPropertyFix(Schema schema, boolean bl) {
/* 32 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 40 */     return fixTypeEverywhereTyped("WallPropertyFix", getInputSchema().getType(TypeReferences.BLOCK_STATE), blockStateTyped -> blockStateTyped.update(DSL.remainderFinder(), WallPropertyFix::updateWallProperties));
/*    */   }
/*    */ 
/*    */   
/*    */   private static String booleanToWallType(String value) {
/* 45 */     return "true".equals(value) ? "low" : "none";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> updateWallValueReference(Dynamic<T> propertiesDynamic, String propertyName) {
/* 52 */     return propertiesDynamic.update(propertyName, propertyValue -> {
/*    */           Objects.requireNonNull(propertyValue);
/*    */           return (Dynamic)DataFixUtils.orElse(propertyValue.asString().result().map(WallPropertyFix::booleanToWallType).map(propertyValue::createString), propertyValue);
/*    */         });
/*    */   }
/*    */   private static <T> Dynamic<T> updateWallProperties(Dynamic<T> blockStateDynamic) {
/* 58 */     Objects.requireNonNull(TARGET_BLOCK_IDS); boolean bl = blockStateDynamic.get("Name").asString().result().filter(TARGET_BLOCK_IDS::contains).isPresent();
/* 59 */     return !bl ? blockStateDynamic : blockStateDynamic.update("Properties", propertiesDynamic -> {
/*    */           Dynamic<?> dynamic = updateWallValueReference(propertiesDynamic, "east");
/*    */           dynamic = updateWallValueReference(dynamic, "west");
/*    */           dynamic = updateWallValueReference(dynamic, "north");
/*    */           return updateWallValueReference(dynamic, "south");
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\WallPropertyFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */