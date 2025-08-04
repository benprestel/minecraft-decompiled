/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlockEntityCustomNameToTextFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> NAMEABLE_BLOCK_ENTITY_IDS = Set.of(new String[] { 
/*    */         "minecraft:beacon", "minecraft:banner", "minecraft:brewing_stand", "minecraft:chest", "minecraft:trapped_chest", "minecraft:dispenser", "minecraft:dropper", "minecraft:enchanting_table", "minecraft:furnace", "minecraft:hopper", 
/*    */         "minecraft:shulker_box" });
/*    */   
/*    */   public BlockEntityCustomNameToTextFix(Schema outputSchema) {
/* 33 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 38 */     OpticFinder<String> opticFinder = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/* 39 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 40 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 41 */     Type<?> type3 = FixUtil.withTypeChanged(type, type, type2);
/* 42 */     return fixTypeEverywhereTyped("BlockEntityCustomNameToComponentFix", type, type2, typed -> {
/*    */           Optional<String> optional = typed.getOptional(opticFinder);
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 48 */           return (optional.isPresent() && !NAMEABLE_BLOCK_ENTITY_IDS.contains(optional.get())) ? FixUtil.withType(type, typed) : Util.apply(FixUtil.withType(type2, typed), type, BlockEntityCustomNameToTextFix::fixCustomName);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> Dynamic<T> fixCustomName(Dynamic<T> dynamic) {
/* 56 */     String string = dynamic.get("CustomName").asString("");
/* 57 */     return string.isEmpty() ? dynamic.remove("CustomName") : dynamic.set("CustomName", TextFixes.text(dynamic.getOps(), string));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockEntityCustomNameToTextFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */