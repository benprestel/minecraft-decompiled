/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RenameEntityNbtKeyFix
/*    */   extends ChoiceFix {
/*    */   private final Map<String, String> oldToNewKeyNames;
/*    */   
/*    */   public RenameEntityNbtKeyFix(Schema outputSchema, String name, String entityId, Map<String, String> oldToNewKeyNames) {
/* 15 */     super(outputSchema, false, name, TypeReferences.ENTITY, entityId);
/* 16 */     this.oldToNewKeyNames = oldToNewKeyNames;
/*    */   }
/*    */   
/*    */   public Dynamic<?> fix(Dynamic<?> dynamic) {
/* 20 */     for (Map.Entry<String, String> entry : this.oldToNewKeyNames.entrySet()) {
/* 21 */       dynamic = dynamic.renameField(entry.getKey(), entry.getValue());
/*    */     }
/*    */     
/* 24 */     return dynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 29 */     return inputTyped.update(DSL.remainderFinder(), this::fix);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RenameEntityNbtKeyFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */