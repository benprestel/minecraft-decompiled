/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityIdFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final Map<String, String> RENAMED_ENTITIES;
/*     */   
/*     */   public EntityIdFix(Schema schema, boolean bl) {
/*  93 */     super(schema, bl);
/*     */   }
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/*  98 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.ENTITY);
/*  99 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType2 = getOutputSchema().findChoiceType(TypeReferences.ENTITY);
/* 100 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 101 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ITEM_STACK);
/* 102 */     return TypeRewriteRule.seq(
/* 103 */         convertUnchecked("item stack entity name hook converter", type, type2), 
/*     */         
/* 105 */         fixTypeEverywhere("EntityIdFix", (Type)taggedChoiceType, (Type)taggedChoiceType2, dynamicOps -> ()));
/*     */   }
/*     */   
/*     */   static {
/*     */     RENAMED_ENTITIES = (Map<String, String>)DataFixUtils.make(Maps.newHashMap(), map -> {
/*     */           map.put("AreaEffectCloud", "minecraft:area_effect_cloud");
/*     */           map.put("ArmorStand", "minecraft:armor_stand");
/*     */           map.put("Arrow", "minecraft:arrow");
/*     */           map.put("Bat", "minecraft:bat");
/*     */           map.put("Blaze", "minecraft:blaze");
/*     */           map.put("Boat", "minecraft:boat");
/*     */           map.put("CaveSpider", "minecraft:cave_spider");
/*     */           map.put("Chicken", "minecraft:chicken");
/*     */           map.put("Cow", "minecraft:cow");
/*     */           map.put("Creeper", "minecraft:creeper");
/*     */           map.put("Donkey", "minecraft:donkey");
/*     */           map.put("DragonFireball", "minecraft:dragon_fireball");
/*     */           map.put("ElderGuardian", "minecraft:elder_guardian");
/*     */           map.put("EnderCrystal", "minecraft:ender_crystal");
/*     */           map.put("EnderDragon", "minecraft:ender_dragon");
/*     */           map.put("Enderman", "minecraft:enderman");
/*     */           map.put("Endermite", "minecraft:endermite");
/*     */           map.put("EyeOfEnderSignal", "minecraft:eye_of_ender_signal");
/*     */           map.put("FallingSand", "minecraft:falling_block");
/*     */           map.put("Fireball", "minecraft:fireball");
/*     */           map.put("FireworksRocketEntity", "minecraft:fireworks_rocket");
/*     */           map.put("Ghast", "minecraft:ghast");
/*     */           map.put("Giant", "minecraft:giant");
/*     */           map.put("Guardian", "minecraft:guardian");
/*     */           map.put("Horse", "minecraft:horse");
/*     */           map.put("Husk", "minecraft:husk");
/*     */           map.put("Item", "minecraft:item");
/*     */           map.put("ItemFrame", "minecraft:item_frame");
/*     */           map.put("LavaSlime", "minecraft:magma_cube");
/*     */           map.put("LeashKnot", "minecraft:leash_knot");
/*     */           map.put("MinecartChest", "minecraft:chest_minecart");
/*     */           map.put("MinecartCommandBlock", "minecraft:commandblock_minecart");
/*     */           map.put("MinecartFurnace", "minecraft:furnace_minecart");
/*     */           map.put("MinecartHopper", "minecraft:hopper_minecart");
/*     */           map.put("MinecartRideable", "minecraft:minecart");
/*     */           map.put("MinecartSpawner", "minecraft:spawner_minecart");
/*     */           map.put("MinecartTNT", "minecraft:tnt_minecart");
/*     */           map.put("Mule", "minecraft:mule");
/*     */           map.put("MushroomCow", "minecraft:mooshroom");
/*     */           map.put("Ozelot", "minecraft:ocelot");
/*     */           map.put("Painting", "minecraft:painting");
/*     */           map.put("Pig", "minecraft:pig");
/*     */           map.put("PigZombie", "minecraft:zombie_pigman");
/*     */           map.put("PolarBear", "minecraft:polar_bear");
/*     */           map.put("PrimedTnt", "minecraft:tnt");
/*     */           map.put("Rabbit", "minecraft:rabbit");
/*     */           map.put("Sheep", "minecraft:sheep");
/*     */           map.put("Shulker", "minecraft:shulker");
/*     */           map.put("ShulkerBullet", "minecraft:shulker_bullet");
/*     */           map.put("Silverfish", "minecraft:silverfish");
/*     */           map.put("Skeleton", "minecraft:skeleton");
/*     */           map.put("SkeletonHorse", "minecraft:skeleton_horse");
/*     */           map.put("Slime", "minecraft:slime");
/*     */           map.put("SmallFireball", "minecraft:small_fireball");
/*     */           map.put("SnowMan", "minecraft:snowman");
/*     */           map.put("Snowball", "minecraft:snowball");
/*     */           map.put("SpectralArrow", "minecraft:spectral_arrow");
/*     */           map.put("Spider", "minecraft:spider");
/*     */           map.put("Squid", "minecraft:squid");
/*     */           map.put("Stray", "minecraft:stray");
/*     */           map.put("ThrownEgg", "minecraft:egg");
/*     */           map.put("ThrownEnderpearl", "minecraft:ender_pearl");
/*     */           map.put("ThrownExpBottle", "minecraft:xp_bottle");
/*     */           map.put("ThrownPotion", "minecraft:potion");
/*     */           map.put("Villager", "minecraft:villager");
/*     */           map.put("VillagerGolem", "minecraft:villager_golem");
/*     */           map.put("Witch", "minecraft:witch");
/*     */           map.put("WitherBoss", "minecraft:wither");
/*     */           map.put("WitherSkeleton", "minecraft:wither_skeleton");
/*     */           map.put("WitherSkull", "minecraft:wither_skull");
/*     */           map.put("Wolf", "minecraft:wolf");
/*     */           map.put("XPOrb", "minecraft:xp_orb");
/*     */           map.put("Zombie", "minecraft:zombie");
/*     */           map.put("ZombieHorse", "minecraft:zombie_horse");
/*     */           map.put("ZombieVillager", "minecraft:zombie_villager");
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityIdFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */