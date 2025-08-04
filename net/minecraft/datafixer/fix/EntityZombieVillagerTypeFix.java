/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class EntityZombieVillagerTypeFix extends ChoiceFix {
/*    */   private static final int TYPE_COUNT = 6;
/*    */   
/*    */   public EntityZombieVillagerTypeFix(Schema schema, boolean bl) {
/* 14 */     super(schema, bl, "EntityZombieVillagerTypeFix", TypeReferences.ENTITY, "Zombie");
/*    */   }
/*    */   
/*    */   public Dynamic<?> fixZombieType(Dynamic<?> zombieDynamic) {
/* 18 */     if (zombieDynamic.get("IsVillager").asBoolean(false)) {
/* 19 */       if (zombieDynamic.get("ZombieType").result().isEmpty()) {
/* 20 */         int i = clampType(zombieDynamic.get("VillagerProfession").asInt(-1));
/* 21 */         if (i == -1) {
/* 22 */           i = clampType(Random.create().nextInt(6));
/*    */         }
/*    */         
/* 25 */         zombieDynamic = zombieDynamic.set("ZombieType", zombieDynamic.createInt(i));
/*    */       } 
/*    */       
/* 28 */       zombieDynamic = zombieDynamic.remove("IsVillager");
/*    */     } 
/*    */     
/* 31 */     return zombieDynamic;
/*    */   }
/*    */   
/*    */   private int clampType(int type) {
/* 35 */     return (type < 0 || type >= 6) ? -1 : type;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 40 */     return inputTyped.update(DSL.remainderFinder(), this::fixZombieType);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityZombieVillagerTypeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */