/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.UnaryOperator;
/*    */ 
/*    */ public class SimpleBlockPropertyRenameFix
/*    */   extends BlockPropertyRenameFix
/*    */ {
/*    */   private final String targetId;
/*    */   private final String oldPropertyName;
/*    */   private final String newPropertyName;
/*    */   private final UnaryOperator<String> valueConverter;
/*    */   
/*    */   public SimpleBlockPropertyRenameFix(Schema outputSchema, String name, String targetId, String oldPropertyName, String newPropertyName, UnaryOperator<String> valueConverter) {
/* 16 */     super(outputSchema, name);
/* 17 */     this.targetId = targetId;
/* 18 */     this.oldPropertyName = oldPropertyName;
/* 19 */     this.newPropertyName = newPropertyName;
/* 20 */     this.valueConverter = valueConverter;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldFix(String id) {
/* 25 */     return id.equals(this.targetId);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> fix(String id, Dynamic<T> properties) {
/* 31 */     return properties.renameAndFixField(this.oldPropertyName, this.newPropertyName, value -> value.createString(this.valueConverter.apply(value.asString(""))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\SimpleBlockPropertyRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */