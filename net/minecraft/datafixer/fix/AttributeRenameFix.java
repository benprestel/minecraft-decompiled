/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.function.UnaryOperator;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class AttributeRenameFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public AttributeRenameFix(Schema outputSchema, String name, UnaryOperator<String> renamer) {
/* 19 */     super(outputSchema, false);
/* 20 */     this.name = name;
/* 21 */     this.renamer = renamer;
/*    */   }
/*    */   private final UnaryOperator<String> renamer;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 26 */     return TypeRewriteRule.seq(
/* 27 */         fixTypeEverywhereTyped(this.name + " (Components)", getInputSchema().getType(TypeReferences.DATA_COMPONENTS), this::applyToComponents), new TypeRewriteRule[] {
/* 28 */           fixTypeEverywhereTyped(this.name + " (Entity)", getInputSchema().getType(TypeReferences.ENTITY), this::applyToEntity), 
/* 29 */           fixTypeEverywhereTyped(this.name + " (Player)", getInputSchema().getType(TypeReferences.PLAYER), this::applyToEntity)
/*    */         });
/*    */   }
/*    */   
/*    */   private Typed<?> applyToComponents(Typed<?> typed) {
/* 34 */     return typed.update(DSL.remainderFinder(), dynamic -> dynamic.update("minecraft:attribute_modifiers", ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Typed<?> applyToEntity(Typed<?> typed) {
/* 47 */     return typed.update(DSL.remainderFinder(), dynamic -> dynamic.update("attributes", ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Dynamic<?> applyToIdField(Dynamic<?> dynamic) {
/* 57 */     return FixUtil.apply(dynamic, "id", this.renamer);
/*    */   }
/*    */   
/*    */   private Dynamic<?> applyToTypeField(Dynamic<?> dynamic) {
/* 61 */     return FixUtil.apply(dynamic, "type", this.renamer);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AttributeRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */