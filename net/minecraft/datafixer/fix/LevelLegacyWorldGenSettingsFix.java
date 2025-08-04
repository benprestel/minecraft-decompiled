/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class LevelLegacyWorldGenSettingsFix
/*    */   extends DataFix {
/*    */   private static final String WORLD_GEN_SETTINGS_KEY = "WorldGenSettings";
/*    */   private static final List<String> SETTINGS_TO_FIX = List.of("RandomSeed", "generatorName", "generatorOptions", "generatorVersion", "legacy_custom_options", "MapFeatures", "BonusChest");
/*    */   
/*    */   public LevelLegacyWorldGenSettingsFix(Schema outputSchema) {
/* 19 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 24 */     return fixTypeEverywhereTyped("LevelLegacyWorldGenSettingsFix", getInputSchema().getType(TypeReferences.LEVEL), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LevelLegacyWorldGenSettingsFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */