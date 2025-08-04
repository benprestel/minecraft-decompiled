/*    */ package net.minecraft.datafixer.schema;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.Const;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.codecs.PrimitiveCodec;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class IdentifierNormalizingSchema extends Schema {
/*    */   public static final PrimitiveCodec<String> CODEC = new PrimitiveCodec<String>() {
/*    */       public <T> DataResult<String> read(DynamicOps<T> ops, T input) {
/* 16 */         return ops.getStringValue(input).map(IdentifierNormalizingSchema::normalize);
/*    */       }
/*    */       
/*    */       public <T> T write(DynamicOps<T> dynamicOps, String string) {
/* 20 */         return (T)dynamicOps.createString(string);
/*    */       }
/*    */       
/*    */       public String toString() {
/* 24 */         return "NamespacedString";
/*    */       }
/*    */     };
/*    */ 
/*    */   
/*    */   public IdentifierNormalizingSchema(int versionKey, Schema parent) {
/* 30 */     super(versionKey, parent);
/*    */   }
/*    */   private static final Type<String> IDENTIFIER_TYPE = (Type<String>)new Const.PrimitiveType((Codec)CODEC);
/*    */   public static String normalize(String id) {
/* 34 */     Identifier identifier = Identifier.tryParse(id);
/* 35 */     return (identifier != null) ? identifier.toString() : id;
/*    */   }
/*    */   
/*    */   public static Type<String> getIdentifierType() {
/* 39 */     return IDENTIFIER_TYPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Type<?> getChoiceType(DSL.TypeReference type, String choiceName) {
/* 44 */     return super.getChoiceType(type, normalize(choiceName));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\IdentifierNormalizingSchema.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */