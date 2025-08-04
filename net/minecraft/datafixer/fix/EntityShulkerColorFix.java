/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityShulkerColorFix extends ChoiceFix {
/*    */   public EntityShulkerColorFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "EntityShulkerColorFix", TypeReferences.ENTITY, "minecraft:shulker");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixShulkerColor(Dynamic<?> shulkerDynamic) {
/* 15 */     if (shulkerDynamic.get("Color").map(Dynamic::asNumber).result().isEmpty())
/* 16 */       return shulkerDynamic.set("Color", shulkerDynamic.createByte((byte)10)); 
/* 17 */     return shulkerDynamic;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 22 */     return inputTyped.update(DSL.remainderFinder(), this::fixShulkerColor);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityShulkerColorFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */