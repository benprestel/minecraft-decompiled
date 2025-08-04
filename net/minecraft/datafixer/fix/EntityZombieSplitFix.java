/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.base.Suppliers;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class EntityZombieSplitFix extends EntityTransformFix {
/* 15 */   private final Supplier<Type<?>> ZOMBIE_VILLAGER_TYPE = (Supplier<Type<?>>)Suppliers.memoize(() -> getOutputSchema().getChoiceType(TypeReferences.ENTITY, "ZombieVillager"));
/*    */   
/*    */   public EntityZombieSplitFix(Schema outputSchema) {
/* 18 */     super("EntityZombieSplitFix", outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) {
/* 23 */     if (!choice.equals("Zombie")) {
/* 24 */       return Pair.of(choice, entityTyped);
/*    */     }
/* 26 */     Dynamic<?> dynamic = entityTyped.getOptional(DSL.remainderFinder()).orElseThrow();
/* 27 */     int i = dynamic.get("ZombieType").asInt(0);
/*    */ 
/*    */     
/* 30 */     switch (i)
/*    */     
/*    */     { 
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
/*    */       default:
/* 44 */         string = "Zombie";
/* 45 */         typed = entityTyped;
/*    */ 
/*    */         
/* 48 */         return Pair.of(string, typed.update(DSL.remainderFinder(), entityDynamic -> entityDynamic.remove("ZombieType")));case 1: case 2: case 3: case 4: case 5: string = "ZombieVillager"; typed = setZombieVillagerProfession(entityTyped, i - 1); return Pair.of(string, typed.update(DSL.remainderFinder(), entityDynamic -> entityDynamic.remove("ZombieType")));case 6: break; }  String string = "Husk"; Typed<?> typed = entityTyped; return Pair.of(string, typed.update(DSL.remainderFinder(), entityDynamic -> entityDynamic.remove("ZombieType")));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Typed<?> setZombieVillagerProfession(Typed<?> entityTyped, int variant) {
/* 56 */     return Util.apply(entityTyped, this.ZOMBIE_VILLAGER_TYPE.get(), zombieVillagerDynamic -> zombieVillagerDynamic.set("Profession", zombieVillagerDynamic.createInt(i)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityZombieSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */