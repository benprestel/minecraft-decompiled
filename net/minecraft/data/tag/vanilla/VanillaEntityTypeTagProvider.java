/*     */ package net.minecraft.data.tag.vanilla;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.tag.ValueLookupTagProvider;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ 
/*     */ public class VanillaEntityTypeTagProvider extends ValueLookupTagProvider<EntityType<?>> {
/*     */   public VanillaEntityTypeTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  13 */     super(output, RegistryKeys.ENTITY_TYPE, registriesFuture, entityType -> entityType.getRegistryEntry().registryKey());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/*  18 */     builder(EntityTypeTags.SKELETONS).add((Object[])new EntityType[] { EntityType.SKELETON, EntityType.STRAY, EntityType.WITHER_SKELETON, EntityType.SKELETON_HORSE, EntityType.BOGGED });
/*  19 */     builder(EntityTypeTags.ZOMBIES).add((Object[])new EntityType[] { EntityType.ZOMBIE_HORSE, EntityType.ZOMBIE, EntityType.ZOMBIE_VILLAGER, EntityType.ZOMBIFIED_PIGLIN, EntityType.ZOGLIN, EntityType.DROWNED, EntityType.HUSK });
/*     */ 
/*     */ 
/*     */     
/*  23 */     builder(EntityTypeTags.RAIDERS).add((Object[])new EntityType[] { EntityType.EVOKER, EntityType.PILLAGER, EntityType.RAVAGER, EntityType.VINDICATOR, EntityType.ILLUSIONER, EntityType.WITCH });
/*     */     
/*  25 */     builder(EntityTypeTags.UNDEAD).addTag(EntityTypeTags.SKELETONS).addTag(EntityTypeTags.ZOMBIES).add(EntityType.WITHER).add(EntityType.PHANTOM);
/*  26 */     builder(EntityTypeTags.BEEHIVE_INHABITORS).add(EntityType.BEE);
/*  27 */     builder(EntityTypeTags.ARROWS).add((Object[])new EntityType[] { EntityType.ARROW, EntityType.SPECTRAL_ARROW });
/*  28 */     builder(EntityTypeTags.IMPACT_PROJECTILES).addTag(EntityTypeTags.ARROWS).add(EntityType.FIREWORK_ROCKET).add((Object[])new EntityType[] { EntityType.SNOWBALL, EntityType.FIREBALL, EntityType.SMALL_FIREBALL, EntityType.EGG, EntityType.TRIDENT, EntityType.DRAGON_FIREBALL, EntityType.WITHER_SKULL, EntityType.WIND_CHARGE, EntityType.BREEZE_WIND_CHARGE });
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
/*  42 */     builder(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS).add((Object[])new EntityType[] { EntityType.RABBIT, EntityType.ENDERMITE, EntityType.SILVERFISH, EntityType.FOX });
/*  43 */     builder(EntityTypeTags.AXOLOTL_HUNT_TARGETS).add((Object[])new EntityType[] { EntityType.TROPICAL_FISH, EntityType.PUFFERFISH, EntityType.SALMON, EntityType.COD, EntityType.SQUID, EntityType.GLOW_SQUID, EntityType.TADPOLE });
/*     */     
/*  45 */     builder(EntityTypeTags.AXOLOTL_ALWAYS_HOSTILES).add((Object[])new EntityType[] { EntityType.DROWNED, EntityType.GUARDIAN, EntityType.ELDER_GUARDIAN });
/*  46 */     builder(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).add((Object[])new EntityType[] { EntityType.STRAY, EntityType.POLAR_BEAR, EntityType.SNOW_GOLEM, EntityType.WITHER });
/*  47 */     builder(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES).add((Object[])new EntityType[] { EntityType.STRIDER, EntityType.BLAZE, EntityType.MAGMA_CUBE });
/*  48 */     builder(EntityTypeTags.CAN_BREATHE_UNDER_WATER).addTag(EntityTypeTags.UNDEAD).add((Object[])new EntityType[] { EntityType.AXOLOTL, EntityType.FROG, EntityType.GUARDIAN, EntityType.ELDER_GUARDIAN, EntityType.TURTLE, EntityType.GLOW_SQUID, EntityType.COD, EntityType.PUFFERFISH, EntityType.SALMON, EntityType.SQUID, EntityType.TROPICAL_FISH, EntityType.TADPOLE, EntityType.ARMOR_STAND });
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
/*  65 */     builder(EntityTypeTags.FROG_FOOD).add((Object[])new EntityType[] { EntityType.SLIME, EntityType.MAGMA_CUBE });
/*  66 */     builder(EntityTypeTags.FALL_DAMAGE_IMMUNE).add((Object[])new EntityType[] { EntityType.IRON_GOLEM, EntityType.SNOW_GOLEM, EntityType.SHULKER, EntityType.ALLAY, EntityType.BAT, EntityType.BEE, EntityType.BLAZE, EntityType.CAT, EntityType.CHICKEN, EntityType.GHAST, EntityType.HAPPY_GHAST, EntityType.PHANTOM, EntityType.MAGMA_CUBE, EntityType.OCELOT, EntityType.PARROT, EntityType.WITHER, EntityType.BREEZE });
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
/*  86 */     builder(EntityTypeTags.DISMOUNTS_UNDERWATER).add((Object[])new EntityType[] { EntityType.CAMEL, EntityType.CHICKEN, EntityType.DONKEY, EntityType.HAPPY_GHAST, EntityType.HORSE, EntityType.LLAMA, EntityType.MULE, EntityType.PIG, EntityType.RAVAGER, EntityType.SPIDER, EntityType.STRIDER, EntityType.TRADER_LLAMA, EntityType.ZOMBIE_HORSE });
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
/* 102 */     builder(EntityTypeTags.NON_CONTROLLING_RIDER).add((Object[])new EntityType[] { EntityType.SLIME, EntityType.MAGMA_CUBE });
/* 103 */     builder(EntityTypeTags.ILLAGER).add(EntityType.EVOKER).add(EntityType.ILLUSIONER).add(EntityType.PILLAGER).add(EntityType.VINDICATOR);
/* 104 */     builder(EntityTypeTags.AQUATIC).add(EntityType.TURTLE).add(EntityType.AXOLOTL).add(EntityType.GUARDIAN).add(EntityType.ELDER_GUARDIAN).add(EntityType.COD).add(EntityType.PUFFERFISH).add(EntityType.SALMON).add(EntityType.TROPICAL_FISH).add(EntityType.DOLPHIN).add(EntityType.SQUID).add(EntityType.GLOW_SQUID).add(EntityType.TADPOLE);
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
/* 117 */     builder(EntityTypeTags.ARTHROPOD).add(EntityType.BEE).add(EntityType.ENDERMITE).add(EntityType.SILVERFISH).add(EntityType.SPIDER).add(EntityType.CAVE_SPIDER);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     builder(EntityTypeTags.IGNORES_POISON_AND_REGEN).addTag(EntityTypeTags.UNDEAD);
/* 124 */     builder(EntityTypeTags.INVERTED_HEALING_AND_HARM).addTag(EntityTypeTags.UNDEAD);
/* 125 */     builder(EntityTypeTags.WITHER_FRIENDS).addTag(EntityTypeTags.UNDEAD);
/* 126 */     builder(EntityTypeTags.ILLAGER_FRIENDS).addTag(EntityTypeTags.ILLAGER);
/* 127 */     builder(EntityTypeTags.NOT_SCARY_FOR_PUFFERFISH).add(EntityType.TURTLE).add(EntityType.GUARDIAN).add(EntityType.ELDER_GUARDIAN).add(EntityType.COD).add(EntityType.PUFFERFISH).add(EntityType.SALMON).add(EntityType.TROPICAL_FISH).add(EntityType.DOLPHIN).add(EntityType.SQUID).add(EntityType.GLOW_SQUID).add(EntityType.TADPOLE);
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
/* 139 */     builder(EntityTypeTags.SENSITIVE_TO_IMPALING).addTag(EntityTypeTags.AQUATIC);
/* 140 */     builder(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS).addTag(EntityTypeTags.ARTHROPOD);
/* 141 */     builder(EntityTypeTags.SENSITIVE_TO_SMITE).addTag(EntityTypeTags.UNDEAD);
/* 142 */     builder(EntityTypeTags.REDIRECTABLE_PROJECTILE).add((Object[])new EntityType[] { EntityType.FIREBALL, EntityType.WIND_CHARGE, EntityType.BREEZE_WIND_CHARGE });
/* 143 */     builder(EntityTypeTags.DEFLECTS_PROJECTILES).add(EntityType.BREEZE);
/* 144 */     builder(EntityTypeTags.CAN_TURN_IN_BOATS).add(EntityType.BREEZE);
/* 145 */     builder(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE).add((Object[])new EntityType[] { EntityType.BREEZE, EntityType.SKELETON, EntityType.BOGGED, EntityType.STRAY, EntityType.ZOMBIE, EntityType.HUSK, EntityType.SPIDER, EntityType.CAVE_SPIDER, EntityType.SLIME });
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
/* 157 */     builder(EntityTypeTags.IMMUNE_TO_INFESTED).add(EntityType.SILVERFISH);
/* 158 */     builder(EntityTypeTags.IMMUNE_TO_OOZING).add(EntityType.SLIME);
/* 159 */     builder(EntityTypeTags.BOAT).add((Object[])new EntityType[] { EntityType.OAK_BOAT, EntityType.SPRUCE_BOAT, EntityType.BIRCH_BOAT, EntityType.JUNGLE_BOAT, EntityType.ACACIA_BOAT, EntityType.CHERRY_BOAT, EntityType.DARK_OAK_BOAT, EntityType.PALE_OAK_BOAT, EntityType.MANGROVE_BOAT, EntityType.BAMBOO_RAFT });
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
/* 172 */     builder(EntityTypeTags.CAN_EQUIP_SADDLE).add((Object[])new EntityType[] { EntityType.HORSE, EntityType.SKELETON_HORSE, EntityType.ZOMBIE_HORSE, EntityType.DONKEY, EntityType.MULE, EntityType.PIG, EntityType.STRIDER, EntityType.CAMEL });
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
/* 183 */     builder(EntityTypeTags.CAN_EQUIP_HARNESS).add(EntityType.HAPPY_GHAST);
/* 184 */     builder(EntityTypeTags.CAN_WEAR_HORSE_ARMOR).add(EntityType.HORSE);
/* 185 */     builder(EntityTypeTags.FOLLOWABLE_FRIENDLY_MOBS).add((Object[])new EntityType[] { EntityType.ARMADILLO, EntityType.BEE, EntityType.CAMEL, EntityType.CAT, EntityType.CHICKEN, EntityType.COW, EntityType.DONKEY, EntityType.FOX, EntityType.GOAT, EntityType.HAPPY_GHAST, EntityType.HORSE, EntityType.SKELETON_HORSE, EntityType.LLAMA, EntityType.MULE, EntityType.OCELOT, EntityType.PANDA, EntityType.PARROT, EntityType.PIG, EntityType.POLAR_BEAR, EntityType.RABBIT, EntityType.SHEEP, EntityType.SNIFFER, EntityType.STRIDER, EntityType.VILLAGER, EntityType.WOLF });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaEntityTypeTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */