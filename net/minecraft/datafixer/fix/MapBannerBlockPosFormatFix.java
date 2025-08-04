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
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class MapBannerBlockPosFormatFix extends DataFix {
/*    */   public MapBannerBlockPosFormatFix(Schema outputSchema) {
/* 15 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     Type<?> type = getInputSchema().getType(TypeReferences.SAVED_DATA_MAP_DATA);
/* 21 */     OpticFinder<?> opticFinder = type.findField("data");
/* 22 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("banners");
/* 23 */     OpticFinder<?> opticFinder3 = DSL.typeFinder(((List.ListType)opticFinder2.type()).getElement());
/* 24 */     return fixTypeEverywhereTyped("MapBannerBlockPosFormatFix", type, typed -> typed.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\MapBannerBlockPosFormatFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */