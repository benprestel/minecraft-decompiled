/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class BoatSplitFix extends DataFix {
/*    */   public BoatSplitFix(Schema outputSchema) {
/* 17 */     super(outputSchema, true);
/*    */   }
/*    */   
/*    */   private static boolean isBoat(String id) {
/* 21 */     return id.equals("minecraft:boat");
/*    */   }
/*    */   
/*    */   private static boolean isChestBoat(String id) {
/* 25 */     return id.equals("minecraft:chest_boat");
/*    */   }
/*    */   
/*    */   private static boolean isBoatOrChestBoat(String id) {
/* 29 */     return (isBoat(id) || isChestBoat(id));
/*    */   }
/*    */   
/*    */   private static String getNewBoatIdFromOldType(String type) {
/* 33 */     switch (type) { default: case "spruce": case "birch": case "jungle": case "acacia": case "cherry": case "dark_oak": case "mangrove": case "bamboo": break; }  return 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 41 */       "minecraft:bamboo_raft";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static String getNewChestBoatIdFromOldType(String type) {
/* 47 */     switch (type) { default: case "spruce": case "birch": case "jungle": case "acacia": case "cherry": case "dark_oak": case "mangrove": case "bamboo": break; }  return 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 55 */       "minecraft:bamboo_chest_raft";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 62 */     OpticFinder<String> opticFinder = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/* 63 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 64 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ENTITY);
/* 65 */     return fixTypeEverywhereTyped("BoatSplitFix", type, type2, typed -> {
/*    */           Optional<String> optional = typed.getOptional(opticFinder);
/*    */           if (optional.isPresent() && isBoatOrChestBoat(optional.get())) {
/*    */             String string;
/*    */             Dynamic<?> dynamic = (Dynamic)typed.getOrCreate(DSL.remainderFinder());
/*    */             Optional<String> optional2 = dynamic.get("Type").asString().result();
/*    */             if (isChestBoat(optional.get())) {
/*    */               string = optional2.<String>map(BoatSplitFix::getNewChestBoatIdFromOldType).orElse("minecraft:oak_chest_boat");
/*    */             } else {
/*    */               string = optional2.<String>map(BoatSplitFix::getNewBoatIdFromOldType).orElse("minecraft:oak_boat");
/*    */             } 
/*    */             return FixUtil.withType(type, typed).update(DSL.remainderFinder(), ()).set(opticFinder, string);
/*    */           } 
/*    */           return FixUtil.withType(type, typed);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BoatSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */