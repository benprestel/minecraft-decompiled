/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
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
/*    */ public class SaddleEquipmentSlotFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> FULL_SADDLE_STACK_ENTITY_IDS = Set.of("minecraft:horse", "minecraft:skeleton_horse", "minecraft:zombie_horse", "minecraft:donkey", "minecraft:mule", "minecraft:camel", "minecraft:llama", "minecraft:trader_llama");
/*    */   private static final Set<String> BOOLEAN_SADDLE_ENTITY_IDS = Set.of("minecraft:pig", "minecraft:strider");
/*    */   private static final String OLD_NBT_KEY = "Saddle";
/*    */   private static final String NEW_NBT_KEY = "saddle";
/*    */   
/*    */   public SaddleEquipmentSlotFix(Schema outputSchema) {
/* 35 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 40 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.ENTITY);
/* 41 */     OpticFinder<Pair<String, ?>> opticFinder = DSL.typeFinder((Type)taggedChoiceType);
/* 42 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 43 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ENTITY);
/* 44 */     Type<?> type3 = FixUtil.withTypeChanged(type, type, type2);
/* 45 */     return fixTypeEverywhereTyped("SaddleEquipmentSlotFix", type, type2, typed -> {
/*    */           String string = typed.getOptional(opticFinder).map(Pair::getFirst).map(IdentifierNormalizingSchema::normalize).orElse("");
/*    */           Typed<?> typed2 = FixUtil.withType(type, typed);
/*    */           return FULL_SADDLE_STACK_ENTITY_IDS.contains(string) ? Util.apply(typed2, type2, SaddleEquipmentSlotFix::fixFullSaddleStackEntity) : (BOOLEAN_SADDLE_ENTITY_IDS.contains(string) ? Util.apply(typed2, type2, SaddleEquipmentSlotFix::fixBooleanSaddleEntity) : FixUtil.withType(type2, typed));
/*    */         });
/*    */   }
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
/*    */   private static Dynamic<?> fixFullSaddleStackEntity(Dynamic<?> nbt) {
/* 64 */     return nbt.get("SaddleItem").result().isEmpty() ? nbt : fixDropChances(nbt.renameField("SaddleItem", "saddle"));
/*    */   }
/*    */   
/*    */   private static Dynamic<?> fixBooleanSaddleEntity(Dynamic<?> nbt) {
/* 68 */     boolean bl = nbt.get("Saddle").asBoolean(false);
/* 69 */     nbt = nbt.remove("Saddle");
/* 70 */     if (!bl) {
/* 71 */       return nbt;
/*    */     }
/* 73 */     Dynamic<?> dynamic = nbt.emptyMap().set("id", nbt.createString("minecraft:saddle")).set("count", nbt.createInt(1));
/* 74 */     return fixDropChances(nbt.set("saddle", dynamic));
/*    */   }
/*    */ 
/*    */   
/*    */   private static Dynamic<?> fixDropChances(Dynamic<?> nbt) {
/* 79 */     Dynamic<?> dynamic = nbt.get("drop_chances").orElseEmptyMap().set("saddle", nbt.createFloat(2.0F));
/* 80 */     return nbt.set("drop_chances", dynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\SaddleEquipmentSlotFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */