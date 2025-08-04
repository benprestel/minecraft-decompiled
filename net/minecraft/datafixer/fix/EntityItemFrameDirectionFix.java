/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityItemFrameDirectionFix extends ChoiceFix {
/*    */   public EntityItemFrameDirectionFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "EntityItemFrameDirectionFix", TypeReferences.ENTITY, "minecraft:item_frame");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixDirection(Dynamic<?> itemFrameDynamic) {
/* 15 */     return itemFrameDynamic.set("Facing", itemFrameDynamic.createByte(updateDirection(itemFrameDynamic.get("Facing").asByte((byte)0))));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 20 */     return inputTyped.update(DSL.remainderFinder(), this::fixDirection);
/*    */   }
/*    */   
/*    */   private static byte updateDirection(byte oldDirection) {
/* 24 */     switch (oldDirection)
/*    */     
/*    */     { 
/*    */ 
/*    */ 
/*    */       
/*    */       default:
/* 31 */         return 2;case 0: return 3;
/*    */       case 1: return 4;
/* 33 */       case 3: break; }  return 5;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityItemFrameDirectionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */