/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import java.util.List;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class DropChancesFormatFix
/*    */   extends DataFix {
/*    */   private static final List<String> field_55634 = List.of("feet", "legs", "chest", "head");
/*    */   
/*    */   public DropChancesFormatFix(Schema outputSchema) {
/* 18 */     super(outputSchema, false);
/*    */   }
/*    */   private static final List<String> field_55635 = List.of("mainhand", "offhand");
/*    */   private static final float field_55636 = 0.085F;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 24 */     return fixTypeEverywhereTyped("DropChancesFormatFix", getInputSchema().getType(TypeReferences.ENTITY), typed -> typed.update(DSL.remainderFinder(), ()));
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
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> method_66057(Dynamic<?> dynamic, List<Float> list, List<String> list2) {
/* 42 */     for (int i = 0; i < list2.size() && i < list.size(); i++) {
/* 43 */       String string = list2.get(i);
/* 44 */       float f = ((Float)list.get(i)).floatValue();
/* 45 */       if (f != 0.085F) {
/* 46 */         dynamic = dynamic.set(string, dynamic.createFloat(f));
/*    */       }
/*    */     } 
/*    */     
/* 50 */     return dynamic;
/*    */   }
/*    */   
/*    */   private static List<Float> method_66058(OptionalDynamic<?> optionalDynamic) {
/* 54 */     return optionalDynamic.asStream().map(dynamic -> Float.valueOf(dynamic.asFloat(0.085F))).toList();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\DropChancesFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */