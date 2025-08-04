/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ 
/*    */ public abstract class EntitySimpleTransformFix extends EntityTransformFix {
/*    */   public EntitySimpleTransformFix(String string, Schema schema, boolean bl) {
/* 11 */     super(string, schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) {
/* 16 */     Pair<String, Dynamic<?>> pair = transform(choice, (Dynamic)entityTyped.getOrCreate(DSL.remainderFinder()));
/* 17 */     return Pair.of(pair.getFirst(), entityTyped.set(DSL.remainderFinder(), pair.getSecond()));
/*    */   }
/*    */   
/*    */   protected abstract Pair<String, Dynamic<?>> transform(String paramString, Dynamic<?> paramDynamic);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntitySimpleTransformFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */