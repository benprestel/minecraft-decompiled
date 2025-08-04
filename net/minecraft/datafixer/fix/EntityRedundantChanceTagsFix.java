/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class EntityRedundantChanceTagsFix extends DataFix {
/*    */   public EntityRedundantChanceTagsFix(Schema schema, boolean bl) {
/* 16 */     super(schema, bl);
/*    */   }
/*    */   
/*    */   private static final Codec<List<Float>> FLOAT_LIST_CODEC = Codec.FLOAT.listOf();
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 22 */     return fixTypeEverywhereTyped("EntityRedundantChanceTagsFix", getInputSchema().getType(TypeReferences.ENTITY), typed -> typed.update(DSL.remainderFinder(), ()));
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
/*    */   private static boolean hasZeroDropChance(OptionalDynamic<?> listTag, int expectedLength) {
/* 38 */     Objects.requireNonNull(FLOAT_LIST_CODEC); return ((Boolean)listTag.flatMap(FLOAT_LIST_CODEC::parse).map(chances -> Boolean.valueOf((chances.size() == i && chances.stream().allMatch(())))).result().orElse(Boolean.valueOf(false))).booleanValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityRedundantChanceTagsFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */