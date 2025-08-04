/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ZombieVillagerXpRebuildFix extends ChoiceFix {
/*    */   public ZombieVillagerXpRebuildFix(Schema schema, boolean bl) {
/* 11 */     super(schema, bl, "Zombie Villager XP rebuild", TypeReferences.ENTITY, "minecraft:zombie_villager");
/*    */   }
/*    */ 
/*    */   
/*    */   protected Typed<?> transform(Typed<?> inputTyped) {
/* 16 */     return inputTyped.update(DSL.remainderFinder(), zombieVillagerDynamic -> {
/*    */           Optional<Number> optional = zombieVillagerDynamic.get("Xp").asNumber().result();
/*    */           if (optional.isEmpty()) {
/*    */             int i = zombieVillagerDynamic.get("VillagerData").get("level").asInt(1);
/*    */             return zombieVillagerDynamic.set("Xp", zombieVillagerDynamic.createInt(VillagerExperienceRebuildFix.levelToExperience(i)));
/*    */           } 
/*    */           return zombieVillagerDynamic;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ZombieVillagerXpRebuildFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */