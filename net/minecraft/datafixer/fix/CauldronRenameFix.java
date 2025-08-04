/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class CauldronRenameFix extends DataFix {
/*    */   public CauldronRenameFix(Schema schema, boolean bl) {
/* 13 */     super(schema, bl);
/*    */   }
/*    */   
/*    */   private static Dynamic<?> rename(Dynamic<?> cauldronDynamic) {
/* 17 */     Optional<String> optional = cauldronDynamic.get("Name").asString().result();
/* 18 */     if (optional.equals(Optional.of("minecraft:cauldron"))) {
/* 19 */       Dynamic<?> dynamic = cauldronDynamic.get("Properties").orElseEmptyMap();
/* 20 */       if (dynamic.get("level").asString("0").equals("0"))
/* 21 */         return cauldronDynamic.remove("Properties"); 
/* 22 */       return cauldronDynamic.set("Name", cauldronDynamic.createString("minecraft:water_cauldron"));
/*    */     } 
/* 24 */     return cauldronDynamic;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 31 */     return fixTypeEverywhereTyped("cauldron_rename_fix", getInputSchema().getType(TypeReferences.BLOCK_STATE), typed -> typed.update(DSL.remainderFinder(), CauldronRenameFix::rename));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\CauldronRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */