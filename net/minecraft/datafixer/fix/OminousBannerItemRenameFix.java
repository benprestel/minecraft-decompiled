/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class OminousBannerItemRenameFix extends ItemNbtFix {
/*    */   public OminousBannerItemRenameFix(Schema outputSchema) {
/* 11 */     super(outputSchema, "OminousBannerRenameFix", itemId -> itemId.equals("minecraft:white_banner"));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private <T> Dynamic<T> fixBannerNbt(Dynamic<T> nbt) {
/* 17 */     return nbt.update("display", display -> display.update("Name", ()));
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
/*    */ 
/*    */ 
/*    */   
/*    */   protected Typed<?> fix(Typed<?> typed) {
/* 33 */     return Util.apply(typed, typed.getType(), this::fixBannerNbt);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OminousBannerItemRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */