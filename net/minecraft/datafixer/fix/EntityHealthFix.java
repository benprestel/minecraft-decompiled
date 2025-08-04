/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Sets;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.datafixer.TypeReferences;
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
/*    */ public class EntityHealthFix
/*    */   extends DataFix
/*    */ {
/*    */   private static final Set<String> ENTITIES = Sets.newHashSet((Object[])new String[] { 
/*    */         "ArmorStand", "Bat", "Blaze", "CaveSpider", "Chicken", "Cow", "Creeper", "EnderDragon", "Enderman", "Endermite", 
/*    */         "EntityHorse", "Ghast", "Giant", "Guardian", "LavaSlime", "MushroomCow", "Ozelot", "Pig", "PigZombie", "Rabbit", 
/*    */         "Sheep", "Shulker", "Silverfish", "Skeleton", "Slime", "SnowMan", "Spider", "Squid", "Villager", "VillagerGolem", 
/*    */         "Witch", "WitherBoss", "Wolf", "Zombie" });
/*    */   
/*    */   public EntityHealthFix(Schema schema, boolean bl) {
/* 52 */     super(schema, bl);
/*    */   }
/*    */   public Dynamic<?> fixHealth(Dynamic<?> entityDynamic) {
/*    */     float f;
/* 56 */     Optional<Number> optional = entityDynamic.get("HealF").asNumber().result();
/* 57 */     Optional<Number> optional2 = entityDynamic.get("Health").asNumber().result();
/*    */     
/* 59 */     if (optional.isPresent()) {
/* 60 */       f = ((Number)optional.get()).floatValue();
/* 61 */       entityDynamic = entityDynamic.remove("HealF");
/*    */     }
/* 63 */     else if (optional2.isPresent()) {
/*    */ 
/*    */ 
/*    */       
/* 67 */       f = ((Number)optional2.get()).floatValue();
/*    */     } else {
/*    */       return entityDynamic;
/* 70 */     }  return entityDynamic.set("Health", entityDynamic.createFloat(f));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 76 */     return fixTypeEverywhereTyped("EntityHealthFix", getInputSchema().getType(TypeReferences.ENTITY), entityTyped -> entityTyped.update(DSL.remainderFinder(), this::fixHealth));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityHealthFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */