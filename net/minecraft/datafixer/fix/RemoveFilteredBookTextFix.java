/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class RemoveFilteredBookTextFix extends ItemNbtFix {
/*    */   public RemoveFilteredBookTextFix(Schema outputSchema) {
/*  9 */     super(outputSchema, "Remove filtered text from books", itemId -> (itemId.equals("minecraft:writable_book") || itemId.equals("minecraft:written_book")));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> fix(Typed<?> typed) {
/* 14 */     return Util.apply(typed, typed.getType(), nbt -> nbt.remove("filtered_title").remove("filtered_pages"));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RemoveFilteredBookTextFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */