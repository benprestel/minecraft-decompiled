/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public abstract class ItemNameFix
/*    */   extends DataFix {
/*    */   public ItemNameFix(Schema outputSchema, String name) {
/* 18 */     super(outputSchema, false);
/* 19 */     this.name = name;
/*    */   }
/*    */   private final String name;
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 24 */     Type<Pair<String, String>> type = DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType());
/* 25 */     if (!Objects.equals(getInputSchema().getType(TypeReferences.ITEM_NAME), type)) {
/* 26 */       throw new IllegalStateException("item name type is not what was expected.");
/*    */     }
/* 28 */     return fixTypeEverywhere(this.name, type, dynamicOps -> ());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DataFix create(Schema outputSchema, String name, Function<String, String> rename) {
/* 35 */     return new ItemNameFix(outputSchema, name, rename)
/*    */       {
/*    */         protected String rename(String input) {
/* 38 */           return this.field_5677.apply(input);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   protected abstract String rename(String paramString);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemNameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */