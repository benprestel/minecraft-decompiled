/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.List;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class BeehiveFieldRenameFix extends DataFix {
/*    */   public BeehiveFieldRenameFix(Schema outputSchema) {
/* 16 */     super(outputSchema, true);
/*    */   }
/*    */   
/*    */   private Dynamic<?> removeBeesField(Dynamic<?> dynamic) {
/* 20 */     return dynamic.remove("Bees");
/*    */   }
/*    */   
/*    */   private Dynamic<?> renameFields(Dynamic<?> dynamic) {
/* 24 */     dynamic = dynamic.remove("EntityData");
/* 25 */     dynamic = dynamic.renameField("TicksInHive", "ticks_in_hive");
/* 26 */     return dynamic.renameField("MinOccupationTicks", "min_ticks_in_hive");
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 31 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:beehive");
/* 32 */     OpticFinder<?> opticFinder = DSL.namedChoice("minecraft:beehive", type);
/* 33 */     List.ListType<?> listType = (List.ListType)type.findFieldType("Bees");
/* 34 */     Type<?> type2 = listType.getElement();
/* 35 */     OpticFinder<?> opticFinder2 = DSL.fieldFinder("Bees", (Type)listType);
/* 36 */     OpticFinder<?> opticFinder3 = DSL.typeFinder(type2);
/* 37 */     Type<?> type3 = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 38 */     Type<?> type4 = getOutputSchema().getType(TypeReferences.BLOCK_ENTITY);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 43 */     return fixTypeEverywhereTyped("BeehiveFieldRenameFix", type3, type4, typed -> FixUtil.withType(type, typed.updateTyped(opticFinder, ())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BeehiveFieldRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */