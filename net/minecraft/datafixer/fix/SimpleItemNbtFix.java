/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.Predicate;
/*    */ 
/*    */ public abstract class SimpleItemNbtFix extends ItemNbtFix {
/*    */   public SimpleItemNbtFix(Schema schema, String string, Predicate<String> predicate) {
/* 11 */     super(schema, string, predicate);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract <T> Dynamic<T> fixNbt(Dynamic<T> paramDynamic);
/*    */   
/*    */   protected final Typed<?> fix(Typed<?> typed) {
/* 18 */     return typed.update(DSL.remainderFinder(), this::fixNbt);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\SimpleItemNbtFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */