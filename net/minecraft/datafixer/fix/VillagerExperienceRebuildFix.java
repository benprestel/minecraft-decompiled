/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.List;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class VillagerExperienceRebuildFix extends DataFix {
/*    */   private static final int TRADES_PER_LEVEL = 2;
/*    */   private static final int[] LEVEL_TO_EXPERIENCE = new int[] { 0, 10, 50, 100, 150 };
/*    */   
/*    */   public static int levelToExperience(int level) {
/* 21 */     return LEVEL_TO_EXPERIENCE[MathHelper.clamp(level - 1, 0, LEVEL_TO_EXPERIENCE.length - 1)];
/*    */   }
/*    */   
/*    */   public VillagerExperienceRebuildFix(Schema schema, boolean bl) {
/* 25 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 30 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, "minecraft:villager");
/* 31 */     OpticFinder<?> opticFinder = DSL.namedChoice("minecraft:villager", type);
/* 32 */     OpticFinder<?> opticFinder2 = type.findField("Offers");
/* 33 */     Type<?> type2 = opticFinder2.type();
/* 34 */     OpticFinder<?> opticFinder3 = type2.findField("Recipes");
/* 35 */     List.ListType<?> listType = (List.ListType)opticFinder3.type();
/* 36 */     OpticFinder<?> opticFinder4 = listType.getElement().finder();
/* 37 */     return fixTypeEverywhereTyped("Villager level and xp rebuild", getInputSchema().getType(TypeReferences.ENTITY), entityTyped -> entityTyped.updateTyped(opticFinder, type, ()));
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Typed<?> fixLevel(Typed<?> villagerTyped, int level) {
/* 70 */     return villagerTyped.update(DSL.remainderFinder(), villager -> villager.update("VillagerData", ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Typed<?> fixExperience(Typed<?> villagerTyped, int level) {
/* 77 */     int i = levelToExperience(level);
/* 78 */     return villagerTyped.update(DSL.remainderFinder(), villager -> villager.set("Xp", villager.createInt(i)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\VillagerExperienceRebuildFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */