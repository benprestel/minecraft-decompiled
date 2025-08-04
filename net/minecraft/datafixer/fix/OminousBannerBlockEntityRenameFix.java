/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class OminousBannerBlockEntityRenameFix
/*    */   extends ChoiceFix {
/*    */   public OminousBannerBlockEntityRenameFix(Schema schema, boolean bl) {
/* 13 */     super(schema, bl, "OminousBannerBlockEntityRenameFix", TypeReferences.BLOCK_ENTITY, "minecraft:banner");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 18 */     OpticFinder<?> opticFinder = inputTyped.getType().findField("CustomName");
/* 19 */     OpticFinder<Pair<String, String>> opticFinder2 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/* 20 */     return inputTyped.updateTyped(opticFinder, typed -> typed.update(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OminousBannerBlockEntityRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */