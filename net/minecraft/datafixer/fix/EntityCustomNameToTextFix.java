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
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class EntityCustomNameToTextFix extends DataFix {
/*    */   public EntityCustomNameToTextFix(Schema schema) {
/* 20 */     super(schema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 25 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 26 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ENTITY);
/* 27 */     OpticFinder<String> opticFinder = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/* 28 */     OpticFinder<String> opticFinder2 = type.findField("CustomName");
/* 29 */     Type<?> type3 = type2.findFieldType("CustomName");
/* 30 */     return fixTypeEverywhereTyped("EntityCustomNameToComponentFix", type, type2, typed -> method_66064(typed, type, opticFinder, opticFinder2, type2));
/*    */   }
/*    */   
/*    */   private static <T> Typed<?> method_66064(Typed<?> typed, Type<?> type, OpticFinder<String> opticFinder, OpticFinder<String> opticFinder2, Type<T> type2) {
/* 34 */     Optional<String> optional = typed.getOptional(opticFinder2);
/* 35 */     if (optional.isEmpty())
/* 36 */       return FixUtil.withType(type, typed); 
/* 37 */     if (((String)optional.get()).isEmpty()) {
/* 38 */       return Util.apply(typed, type, dynamic -> dynamic.remove("CustomName"));
/*    */     }
/* 40 */     String string = typed.getOptional(opticFinder).orElse("");
/* 41 */     Dynamic<?> dynamic = method_66066(typed.getOps(), optional.get(), string);
/* 42 */     return typed.set(opticFinder2, Util.readTyped(type2, dynamic));
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> method_66066(DynamicOps<T> dynamicOps, String string, String string2) {
/* 47 */     return "minecraft:commandblock_minecart".equals(string2) ? new Dynamic(dynamicOps, dynamicOps.createString(string)) : TextFixes.text(dynamicOps, string);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityCustomNameToTextFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */