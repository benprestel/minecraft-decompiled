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
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class HangingEntityFix
/*    */   extends DataFix {
/*    */   public HangingEntityFix(Schema schema, boolean bl) {
/* 16 */     super(schema, bl);
/*    */   }
/*    */   private static final int[][] OFFSETS = new int[][] { { 0, 0, 1 }, { -1, 0, 0 }, { 0, 0, -1 }, { 1, 0, 0 } };
/*    */   private Dynamic<?> fixDecorationPosition(Dynamic<?> entityDynamic, boolean isPainting, boolean isItemFrame) {
/* 20 */     if ((isPainting || isItemFrame) && entityDynamic.get("Facing").asNumber().result().isEmpty()) {
/*    */       int i;
/* 22 */       if (entityDynamic.get("Direction").asNumber().result().isPresent()) {
/* 23 */         i = entityDynamic.get("Direction").asByte((byte)0) % OFFSETS.length;
/* 24 */         int[] is = OFFSETS[i];
/* 25 */         entityDynamic = entityDynamic.set("TileX", entityDynamic.createInt(entityDynamic.get("TileX").asInt(0) + is[0]));
/* 26 */         entityDynamic = entityDynamic.set("TileY", entityDynamic.createInt(entityDynamic.get("TileY").asInt(0) + is[1]));
/* 27 */         entityDynamic = entityDynamic.set("TileZ", entityDynamic.createInt(entityDynamic.get("TileZ").asInt(0) + is[2]));
/* 28 */         entityDynamic = entityDynamic.remove("Direction");
/* 29 */         if (isItemFrame && entityDynamic.get("ItemRotation").asNumber().result().isPresent()) {
/* 30 */           entityDynamic = entityDynamic.set("ItemRotation", entityDynamic.createByte((byte)(entityDynamic.get("ItemRotation").asByte((byte)0) * 2)));
/*    */         }
/*    */       } else {
/* 33 */         i = entityDynamic.get("Dir").asByte((byte)0) % OFFSETS.length;
/* 34 */         entityDynamic = entityDynamic.remove("Dir");
/*    */       } 
/*    */       
/* 37 */       entityDynamic = entityDynamic.set("Facing", entityDynamic.createByte((byte)i));
/*    */     } 
/*    */     
/* 40 */     return entityDynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 45 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, "Painting");
/* 46 */     OpticFinder<?> opticFinder = DSL.namedChoice("Painting", type);
/* 47 */     Type<?> type2 = getInputSchema().getChoiceType(TypeReferences.ENTITY, "ItemFrame");
/* 48 */     OpticFinder<?> opticFinder2 = DSL.namedChoice("ItemFrame", type2);
/* 49 */     Type<?> type3 = getInputSchema().getType(TypeReferences.ENTITY);
/* 50 */     TypeRewriteRule typeRewriteRule = fixTypeEverywhereTyped("EntityPaintingFix", type3, entityTyped -> entityTyped.updateTyped(opticFinder, type, ()));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 59 */     TypeRewriteRule typeRewriteRule2 = fixTypeEverywhereTyped("EntityItemFrameFix", type3, entityTyped -> entityTyped.updateTyped(opticFinder, type, ()));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 68 */     return TypeRewriteRule.seq(typeRewriteRule, typeRewriteRule2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\HangingEntityFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */