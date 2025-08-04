/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EntityUuidFix
/*     */   extends AbstractUuidFix
/*     */ {
/*     */   public EntityUuidFix(Schema outputSchema) {
/*  25 */     super(outputSchema, TypeReferences.ENTITY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  30 */     return fixTypeEverywhereTyped("EntityUUIDFixes", getInputSchema().getType(this.typeReference), typed -> {
/*     */           typed = typed.update(DSL.remainderFinder(), EntityUuidFix::updateSelfUuid);
/*     */           for (String string : RIDEABLE_TAMEABLES) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateTameable);
/*     */           }
/*     */           for (String string : TAMEABLE_PETS) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateTameable);
/*     */           }
/*     */           for (String string : BREEDABLES) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateBreedable);
/*     */           }
/*     */           for (String string : LEASHABLES) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateLeashable);
/*     */           }
/*     */           for (String string : OTHER_LIVINGS) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateLiving);
/*     */           }
/*     */           for (String string : PROJECTILES) {
/*     */             typed = updateTyped(typed, string, EntityUuidFix::updateProjectile);
/*     */           }
/*     */           typed = updateTyped(typed, "minecraft:bee", EntityUuidFix::updateZombifiedPiglin);
/*     */           typed = updateTyped(typed, "minecraft:zombified_piglin", EntityUuidFix::updateZombifiedPiglin);
/*     */           typed = updateTyped(typed, "minecraft:fox", EntityUuidFix::updateFox);
/*     */           typed = updateTyped(typed, "minecraft:item", EntityUuidFix::updateItemEntity);
/*     */           typed = updateTyped(typed, "minecraft:shulker_bullet", EntityUuidFix::updateShulkerBullet);
/*     */           typed = updateTyped(typed, "minecraft:area_effect_cloud", EntityUuidFix::updateAreaEffectCloud);
/*     */           typed = updateTyped(typed, "minecraft:zombie_villager", EntityUuidFix::updateZombieVillager);
/*     */           typed = updateTyped(typed, "minecraft:evoker_fangs", EntityUuidFix::updateEvokerFangs);
/*     */           return updateTyped(typed, "minecraft:piglin", EntityUuidFix::updateAngryAtMemory);
/*     */         });
/*     */   }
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
/*     */   private static Dynamic<?> updateAngryAtMemory(Dynamic<?> dynamic) {
/*  72 */     return dynamic.update("Brain", dynamic -> dynamic.update("memories", ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> updateEvokerFangs(Dynamic<?> dynamic) {
/*  82 */     return updateRegularMostLeast(dynamic, "OwnerUUID", "Owner").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateZombieVillager(Dynamic<?> dynamic) {
/*  86 */     return updateRegularMostLeast(dynamic, "ConversionPlayer", "ConversionPlayer").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateAreaEffectCloud(Dynamic<?> dynamic) {
/*  90 */     return updateRegularMostLeast(dynamic, "OwnerUUID", "Owner").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateShulkerBullet(Dynamic<?> dynamic) {
/*  94 */     dynamic = updateCompoundUuid(dynamic, "Owner", "Owner").orElse(dynamic);
/*  95 */     return updateCompoundUuid(dynamic, "Target", "Target").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateItemEntity(Dynamic<?> dynamic) {
/*  99 */     dynamic = updateCompoundUuid(dynamic, "Owner", "Owner").orElse(dynamic);
/* 100 */     return updateCompoundUuid(dynamic, "Thrower", "Thrower").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateFox(Dynamic<?> dynamic) {
/* 104 */     Optional<Dynamic<?>> optional = dynamic.get("TrustedUUIDs").result().map(dynamic2 -> dynamic.createList(dynamic2.asStream().map(())));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 110 */     return (Dynamic)DataFixUtils.orElse(optional.map(dynamic2 -> dynamic.remove("TrustedUUIDs").set("Trusted", dynamic2)), dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateZombifiedPiglin(Dynamic<?> dynamic) {
/* 114 */     return updateStringUuid(dynamic, "HurtBy", "HurtBy").orElse(dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateTameable(Dynamic<?> dynamic) {
/* 118 */     Dynamic<?> dynamic2 = updateBreedable(dynamic);
/* 119 */     return updateStringUuid(dynamic2, "OwnerUUID", "Owner").orElse(dynamic2);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateBreedable(Dynamic<?> dynamic) {
/* 123 */     Dynamic<?> dynamic2 = updateLeashable(dynamic);
/* 124 */     return updateRegularMostLeast(dynamic2, "LoveCause", "LoveCause").orElse(dynamic2);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> updateLeashable(Dynamic<?> dynamic) {
/* 128 */     return updateLiving(dynamic).update("Leash", dynamic -> (Dynamic)updateRegularMostLeast(dynamic, "UUID", "UUID").orElse(dynamic));
/*     */   }
/*     */   
/*     */   public static Dynamic<?> updateLiving(Dynamic<?> dynamic) {
/* 132 */     return dynamic.update("Attributes", dynamic2 -> dynamic.createList(dynamic2.asStream().map(())));
/*     */   }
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
/*     */   private static Dynamic<?> updateProjectile(Dynamic<?> dynamic) {
/* 149 */     return (Dynamic)DataFixUtils.orElse(dynamic.get("OwnerUUID").result().map(dynamic2 -> dynamic.remove("OwnerUUID").set("Owner", dynamic2)), dynamic);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 157 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final Set<String> RIDEABLE_TAMEABLES = Sets.newHashSet(), TAMEABLE_PETS = Sets.newHashSet(), BREEDABLES = Sets.newHashSet(), LEASHABLES = Sets.newHashSet(), OTHER_LIVINGS = Sets.newHashSet(), PROJECTILES = Sets.newHashSet(); static { RIDEABLE_TAMEABLES.add("minecraft:donkey");
/* 158 */     RIDEABLE_TAMEABLES.add("minecraft:horse");
/* 159 */     RIDEABLE_TAMEABLES.add("minecraft:llama");
/* 160 */     RIDEABLE_TAMEABLES.add("minecraft:mule");
/* 161 */     RIDEABLE_TAMEABLES.add("minecraft:skeleton_horse");
/* 162 */     RIDEABLE_TAMEABLES.add("minecraft:trader_llama");
/* 163 */     RIDEABLE_TAMEABLES.add("minecraft:zombie_horse");
/* 164 */     TAMEABLE_PETS.add("minecraft:cat");
/* 165 */     TAMEABLE_PETS.add("minecraft:parrot");
/* 166 */     TAMEABLE_PETS.add("minecraft:wolf");
/* 167 */     BREEDABLES.add("minecraft:bee");
/* 168 */     BREEDABLES.add("minecraft:chicken");
/* 169 */     BREEDABLES.add("minecraft:cow");
/* 170 */     BREEDABLES.add("minecraft:fox");
/* 171 */     BREEDABLES.add("minecraft:mooshroom");
/* 172 */     BREEDABLES.add("minecraft:ocelot");
/* 173 */     BREEDABLES.add("minecraft:panda");
/* 174 */     BREEDABLES.add("minecraft:pig");
/* 175 */     BREEDABLES.add("minecraft:polar_bear");
/* 176 */     BREEDABLES.add("minecraft:rabbit");
/* 177 */     BREEDABLES.add("minecraft:sheep");
/* 178 */     BREEDABLES.add("minecraft:turtle");
/* 179 */     BREEDABLES.add("minecraft:hoglin");
/* 180 */     LEASHABLES.add("minecraft:bat");
/* 181 */     LEASHABLES.add("minecraft:blaze");
/* 182 */     LEASHABLES.add("minecraft:cave_spider");
/* 183 */     LEASHABLES.add("minecraft:cod");
/* 184 */     LEASHABLES.add("minecraft:creeper");
/* 185 */     LEASHABLES.add("minecraft:dolphin");
/* 186 */     LEASHABLES.add("minecraft:drowned");
/* 187 */     LEASHABLES.add("minecraft:elder_guardian");
/* 188 */     LEASHABLES.add("minecraft:ender_dragon");
/* 189 */     LEASHABLES.add("minecraft:enderman");
/* 190 */     LEASHABLES.add("minecraft:endermite");
/* 191 */     LEASHABLES.add("minecraft:evoker");
/* 192 */     LEASHABLES.add("minecraft:ghast");
/* 193 */     LEASHABLES.add("minecraft:giant");
/* 194 */     LEASHABLES.add("minecraft:guardian");
/* 195 */     LEASHABLES.add("minecraft:husk");
/* 196 */     LEASHABLES.add("minecraft:illusioner");
/* 197 */     LEASHABLES.add("minecraft:magma_cube");
/* 198 */     LEASHABLES.add("minecraft:pufferfish");
/* 199 */     LEASHABLES.add("minecraft:zombified_piglin");
/* 200 */     LEASHABLES.add("minecraft:salmon");
/* 201 */     LEASHABLES.add("minecraft:shulker");
/* 202 */     LEASHABLES.add("minecraft:silverfish");
/* 203 */     LEASHABLES.add("minecraft:skeleton");
/* 204 */     LEASHABLES.add("minecraft:slime");
/* 205 */     LEASHABLES.add("minecraft:snow_golem");
/* 206 */     LEASHABLES.add("minecraft:spider");
/* 207 */     LEASHABLES.add("minecraft:squid");
/* 208 */     LEASHABLES.add("minecraft:stray");
/* 209 */     LEASHABLES.add("minecraft:tropical_fish");
/* 210 */     LEASHABLES.add("minecraft:vex");
/* 211 */     LEASHABLES.add("minecraft:villager");
/* 212 */     LEASHABLES.add("minecraft:iron_golem");
/* 213 */     LEASHABLES.add("minecraft:vindicator");
/* 214 */     LEASHABLES.add("minecraft:pillager");
/* 215 */     LEASHABLES.add("minecraft:wandering_trader");
/* 216 */     LEASHABLES.add("minecraft:witch");
/* 217 */     LEASHABLES.add("minecraft:wither");
/* 218 */     LEASHABLES.add("minecraft:wither_skeleton");
/* 219 */     LEASHABLES.add("minecraft:zombie");
/* 220 */     LEASHABLES.add("minecraft:zombie_villager");
/* 221 */     LEASHABLES.add("minecraft:phantom");
/* 222 */     LEASHABLES.add("minecraft:ravager");
/* 223 */     LEASHABLES.add("minecraft:piglin");
/* 224 */     OTHER_LIVINGS.add("minecraft:armor_stand");
/* 225 */     PROJECTILES.add("minecraft:arrow");
/* 226 */     PROJECTILES.add("minecraft:dragon_fireball");
/* 227 */     PROJECTILES.add("minecraft:firework_rocket");
/* 228 */     PROJECTILES.add("minecraft:fireball");
/* 229 */     PROJECTILES.add("minecraft:llama_spit");
/* 230 */     PROJECTILES.add("minecraft:small_fireball");
/* 231 */     PROJECTILES.add("minecraft:snowball");
/* 232 */     PROJECTILES.add("minecraft:spectral_arrow");
/* 233 */     PROJECTILES.add("minecraft:egg");
/* 234 */     PROJECTILES.add("minecraft:ender_pearl");
/* 235 */     PROJECTILES.add("minecraft:experience_bottle");
/* 236 */     PROJECTILES.add("minecraft:potion");
/* 237 */     PROJECTILES.add("minecraft:trident");
/* 238 */     PROJECTILES.add("minecraft:wither_skull"); } public static Dynamic<?> updateSelfUuid(Dynamic<?> entityDynamic) {
/* 239 */     return updateRegularMostLeast(entityDynamic, "UUID", "UUID").orElse(entityDynamic);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityUuidFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */