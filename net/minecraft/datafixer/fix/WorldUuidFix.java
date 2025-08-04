/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class WorldUuidFix extends AbstractUuidFix {
/*    */   public WorldUuidFix(Schema outputSchema) {
/* 17 */     super(outputSchema, TypeReferences.LEVEL);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 22 */     Type<?> type = getInputSchema().getType(this.typeReference);
/* 23 */     OpticFinder<?> opticFinder = type.findField("CustomBossEvents");
/*    */     
/* 25 */     OpticFinder<?> opticFinder2 = DSL.typeFinder(DSL.and(DSL.optional((Type)DSL.field("Name", getInputSchema().getTypeRaw(TypeReferences.TEXT_COMPONENT))), DSL.remainderType()));
/*    */     
/* 27 */     return fixTypeEverywhereTyped("LevelUUIDFix", type, typed -> typed.update(DSL.remainderFinder(), ()).updateTyped(opticFinder, ()));
/*    */   }
/*    */ 
/*    */   
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   private Dynamic<?> fixWanderingTraderId(Dynamic<?> levelDynamic) {
/* 34 */     return updateStringUuid(levelDynamic, "WanderingTraderId", "WanderingTraderId").orElse(levelDynamic);
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixDragonUuid(Dynamic<?> levelDynamic) {
/* 38 */     return levelDynamic.update("DimensionData", dimensionDataDynamic -> dimensionDataDynamic.updateMapValues(()));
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
/*    */   private Dynamic<?> fixCustomBossEvents(Dynamic<?> levelDynamic) {
/* 51 */     return levelDynamic.update("Players", dynamic2 -> dynamic.createList(dynamic2.asStream().map(())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\WorldUuidFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */