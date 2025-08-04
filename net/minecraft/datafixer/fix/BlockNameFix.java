/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public abstract class BlockNameFix extends DataFix {
/*    */   public BlockNameFix(Schema outputSchema, String name) {
/* 21 */     super(outputSchema, false);
/* 22 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 27 */     Type<?> type = getInputSchema().getType(TypeReferences.BLOCK_NAME);
/* 28 */     Type<Pair<String, String>> type2 = DSL.named(TypeReferences.BLOCK_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType());
/* 29 */     if (!Objects.equals(type, type2)) {
/* 30 */       throw new IllegalStateException("block type is not what was expected.");
/*    */     }
/* 32 */     TypeRewriteRule typeRewriteRule = fixTypeEverywhere(this.name + " for block", type2, dynamicOps -> ());
/*    */ 
/*    */ 
/*    */     
/* 36 */     TypeRewriteRule typeRewriteRule2 = fixTypeEverywhereTyped(this.name + " for block_state", getInputSchema().getType(TypeReferences.BLOCK_STATE), typed -> typed.update(DSL.remainderFinder(), this::fixBlockState));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 41 */     TypeRewriteRule typeRewriteRule3 = fixTypeEverywhereTyped(this.name + " for flat_block_state", getInputSchema().getType(TypeReferences.FLAT_BLOCK_STATE), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */ 
/*    */ 
/*    */     
/* 45 */     return TypeRewriteRule.seq(typeRewriteRule, new TypeRewriteRule[] { typeRewriteRule2, typeRewriteRule3 });
/*    */   }
/*    */   private final String name;
/*    */   
/*    */   private Dynamic<?> fixBlockState(Dynamic<?> blockStateDynamic) {
/* 50 */     Optional<String> optional = blockStateDynamic.get("Name").asString().result();
/* 51 */     return optional.isPresent() ? blockStateDynamic.set("Name", blockStateDynamic.createString(rename(optional.get()))) : blockStateDynamic;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private String fixFlatBlockState(String flatBlockState) {
/* 58 */     int i = flatBlockState.indexOf('[');
/* 59 */     int j = flatBlockState.indexOf('{');
/* 60 */     int k = flatBlockState.length();
/* 61 */     if (i > 0) {
/* 62 */       k = i;
/*    */     }
/*    */     
/* 65 */     if (j > 0) {
/* 66 */       k = Math.min(k, j);
/*    */     }
/*    */     
/* 69 */     String string = flatBlockState.substring(0, k);
/* 70 */     String string2 = rename(string);
/* 71 */     return string2 + string2;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static DataFix create(Schema outputSchema, String name, Function<String, String> rename) {
/* 77 */     return new BlockNameFix(outputSchema, name, rename)
/*    */       {
/*    */         protected String rename(String oldName) {
/* 80 */           return this.field_15829.apply(oldName);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   protected abstract String rename(String paramString);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\BlockNameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */