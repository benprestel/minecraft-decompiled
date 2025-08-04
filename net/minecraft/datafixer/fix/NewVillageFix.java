/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.CompoundList;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class NewVillageFix extends DataFix {
/*    */   public NewVillageFix(Schema schema, boolean bl) {
/* 22 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     CompoundList.CompoundListType<String, ?> compoundListType = DSL.compoundList(DSL.string(), getInputSchema().getType(TypeReferences.STRUCTURE_FEATURE));
/* 28 */     OpticFinder<? extends List<? extends Pair<String, ?>>> opticFinder = compoundListType.finder();
/* 29 */     return fix(compoundListType);
/*    */   }
/*    */   
/*    */   private <SF> TypeRewriteRule fix(CompoundList.CompoundListType<String, SF> compoundListType) {
/* 33 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 34 */     Type<?> type2 = getInputSchema().getType(TypeReferences.STRUCTURE_FEATURE);
/* 35 */     OpticFinder<?> opticFinder = type.findField("Level");
/* 36 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Structures");
/* 37 */     OpticFinder<?> opticFinder3 = opticFinder2.type().findField("Starts");
/* 38 */     OpticFinder<List<Pair<String, SF>>> opticFinder4 = compoundListType.finder();
/* 39 */     return TypeRewriteRule.seq(
/* 40 */         fixTypeEverywhereTyped("NewVillageFix", type, typed -> typed.updateTyped(opticFinder, ())), 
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
/*    */ 
/*    */         
/* 67 */         fixTypeEverywhereTyped("NewVillageStartFix", type2, typed -> typed.update(DSL.remainderFinder(), ())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\NewVillageFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */