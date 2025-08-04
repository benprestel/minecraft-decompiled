/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class IglooMetadataRemovalFix extends DataFix {
/*    */   public IglooMetadataRemovalFix(Schema schema, boolean bl) {
/* 13 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getType(TypeReferences.STRUCTURE_FEATURE);
/*    */     
/* 20 */     return fixTypeEverywhereTyped("IglooMetadataRemovalFix", type, structureFeatureTyped -> structureFeatureTyped.update(DSL.remainderFinder(), IglooMetadataRemovalFix::removeMetadata));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> removeMetadata(Dynamic<T> structureFeatureDynamic) {
/* 27 */     boolean bl = ((Boolean)structureFeatureDynamic.get("Children").asStreamOpt().map(stream -> Boolean.valueOf(stream.allMatch(IglooMetadataRemovalFix::isIgloo))).result().orElse(Boolean.valueOf(false))).booleanValue();
/*    */ 
/*    */     
/* 30 */     if (bl)
/* 31 */       return structureFeatureDynamic.set("id", structureFeatureDynamic.createString("Igloo")).remove("Children"); 
/* 32 */     return structureFeatureDynamic.update("Children", IglooMetadataRemovalFix::removeIgloos);
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> removeIgloos(Dynamic<T> structureFeatureDynamic) {
/* 37 */     Objects.requireNonNull(structureFeatureDynamic); return structureFeatureDynamic.asStreamOpt().map(stream -> stream.filter(())).map(structureFeatureDynamic::createList).result().orElse(structureFeatureDynamic);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean isIgloo(Dynamic<?> structureFeatureDynamic) {
/* 44 */     return structureFeatureDynamic.get("id").asString("").equals("Iglu");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\IglooMetadataRemovalFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */