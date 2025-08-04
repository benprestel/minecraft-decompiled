/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class JigsawPropertiesFix extends ChoiceFix {
/*    */   public JigsawPropertiesFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "JigsawPropertiesFix", TypeReferences.BLOCK_ENTITY, "minecraft:jigsaw");
/*    */   }
/*    */   
/*    */   private static Dynamic<?> renameProperties(Dynamic<?> blockEntityDynamic) {
/* 15 */     String string = blockEntityDynamic.get("attachement_type").asString("minecraft:empty");
/* 16 */     String string2 = blockEntityDynamic.get("target_pool").asString("minecraft:empty");
/* 17 */     return blockEntityDynamic.set("name", blockEntityDynamic.createString(string))
/* 18 */       .set("target", blockEntityDynamic.createString(string))
/* 19 */       .remove("attachement_type")
/* 20 */       .set("pool", blockEntityDynamic.createString(string2))
/* 21 */       .remove("target_pool");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 26 */     return inputTyped.update(DSL.remainderFinder(), JigsawPropertiesFix::renameProperties);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\JigsawPropertiesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */