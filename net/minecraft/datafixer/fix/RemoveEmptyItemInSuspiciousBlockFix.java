/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class RemoveEmptyItemInSuspiciousBlockFix extends ChoiceWriteReadFix {
/*    */   public RemoveEmptyItemInSuspiciousBlockFix(Schema outputSchema) {
/* 11 */     super(outputSchema, false, "RemoveEmptyItemInSuspiciousBlockFix", TypeReferences.BLOCK_ENTITY, "minecraft:brushable_block");
/*    */   }
/*    */ 
/*    */   
/*    */   protected <T> Dynamic<T> transform(Dynamic<T> data) {
/* 16 */     Optional<Dynamic<T>> optional = data.get("item").result();
/* 17 */     return (optional.isPresent() && shouldRemoveItem(optional.get())) ? data.remove("item") : data;
/*    */   }
/*    */   
/*    */   private static boolean shouldRemoveItem(Dynamic<?> dynamic) {
/* 21 */     String string = IdentifierNormalizingSchema.normalize(dynamic.get("id").asString("minecraft:air"));
/* 22 */     int i = dynamic.get("count").asInt(0);
/* 23 */     return (string.equals("minecraft:air") || i == 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemoveEmptyItemInSuspiciousBlockFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */