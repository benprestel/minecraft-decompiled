/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import java.util.List;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class AttributeIdPrefixFix extends AttributeRenameFix {
/*    */   private static final List<String> PREFIXES = List.of("generic.", "horse.", "player.", "zombie.");
/*    */   
/*    */   public AttributeIdPrefixFix(Schema outputSchema) {
/* 11 */     super(outputSchema, "AttributeIdPrefixFix", AttributeIdPrefixFix::removePrefix);
/*    */   }
/*    */   
/*    */   private static String removePrefix(String id) {
/* 15 */     String string = IdentifierNormalizingSchema.normalize(id);
/*    */     
/* 17 */     for (String string2 : PREFIXES) {
/* 18 */       String string3 = IdentifierNormalizingSchema.normalize(string2);
/* 19 */       if (string.startsWith(string3)) {
/* 20 */         return "minecraft:" + string.substring(string3.length());
/*    */       }
/*    */     } 
/*    */     
/* 24 */     return id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AttributeIdPrefixFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */