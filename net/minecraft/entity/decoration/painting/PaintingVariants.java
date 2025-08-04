/*     */ package net.minecraft.entity.decoration.painting;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class PaintingVariants {
/*     */   public static final RegistryKey<PaintingVariant> KEBAB = of("kebab");
/*     */   public static final RegistryKey<PaintingVariant> AZTEC = of("aztec");
/*     */   public static final RegistryKey<PaintingVariant> ALBAN = of("alban");
/*     */   public static final RegistryKey<PaintingVariant> AZTEC2 = of("aztec2");
/*     */   public static final RegistryKey<PaintingVariant> BOMB = of("bomb");
/*     */   public static final RegistryKey<PaintingVariant> PLANT = of("plant");
/*     */   public static final RegistryKey<PaintingVariant> WASTELAND = of("wasteland");
/*     */   public static final RegistryKey<PaintingVariant> POOL = of("pool");
/*     */   public static final RegistryKey<PaintingVariant> COURBET = of("courbet");
/*     */   public static final RegistryKey<PaintingVariant> SEA = of("sea");
/*     */   public static final RegistryKey<PaintingVariant> SUNSET = of("sunset");
/*     */   public static final RegistryKey<PaintingVariant> CREEBET = of("creebet");
/*     */   public static final RegistryKey<PaintingVariant> WANDERER = of("wanderer");
/*     */   public static final RegistryKey<PaintingVariant> GRAHAM = of("graham");
/*     */   public static final RegistryKey<PaintingVariant> MATCH = of("match");
/*     */   public static final RegistryKey<PaintingVariant> BUST = of("bust");
/*     */   public static final RegistryKey<PaintingVariant> STAGE = of("stage");
/*     */   public static final RegistryKey<PaintingVariant> VOID = of("void");
/*     */   public static final RegistryKey<PaintingVariant> SKULL_AND_ROSES = of("skull_and_roses");
/*     */   public static final RegistryKey<PaintingVariant> WITHER = of("wither");
/*     */   public static final RegistryKey<PaintingVariant> FIGHTERS = of("fighters");
/*     */   public static final RegistryKey<PaintingVariant> POINTER = of("pointer");
/*     */   public static final RegistryKey<PaintingVariant> PIGSCENE = of("pigscene");
/*     */   public static final RegistryKey<PaintingVariant> BURNING_SKULL = of("burning_skull");
/*     */   public static final RegistryKey<PaintingVariant> SKELETON = of("skeleton");
/*     */   public static final RegistryKey<PaintingVariant> DONKEY_KONG = of("donkey_kong");
/*     */   public static final RegistryKey<PaintingVariant> EARTH = of("earth");
/*     */   public static final RegistryKey<PaintingVariant> WIND = of("wind");
/*     */   public static final RegistryKey<PaintingVariant> WATER = of("water");
/*     */   public static final RegistryKey<PaintingVariant> FIRE = of("fire");
/*     */   public static final RegistryKey<PaintingVariant> BAROQUE = of("baroque");
/*     */   public static final RegistryKey<PaintingVariant> HUMBLE = of("humble");
/*     */   public static final RegistryKey<PaintingVariant> MEDITATIVE = of("meditative");
/*     */   public static final RegistryKey<PaintingVariant> PRAIRIE_RIDE = of("prairie_ride");
/*     */   public static final RegistryKey<PaintingVariant> UNPACKED = of("unpacked");
/*     */   public static final RegistryKey<PaintingVariant> BACKYARD = of("backyard");
/*     */   public static final RegistryKey<PaintingVariant> BOUQUET = of("bouquet");
/*     */   public static final RegistryKey<PaintingVariant> CAVEBIRD = of("cavebird");
/*     */   public static final RegistryKey<PaintingVariant> CHANGING = of("changing");
/*     */   public static final RegistryKey<PaintingVariant> COTAN = of("cotan");
/*     */   public static final RegistryKey<PaintingVariant> ENDBOSS = of("endboss");
/*     */   public static final RegistryKey<PaintingVariant> FERN = of("fern");
/*     */   public static final RegistryKey<PaintingVariant> FINDING = of("finding");
/*     */   public static final RegistryKey<PaintingVariant> LOWMIST = of("lowmist");
/*     */   public static final RegistryKey<PaintingVariant> ORB = of("orb");
/*     */   public static final RegistryKey<PaintingVariant> OWLEMONS = of("owlemons");
/*     */   public static final RegistryKey<PaintingVariant> PASSAGE = of("passage");
/*     */   public static final RegistryKey<PaintingVariant> POND = of("pond");
/*     */   public static final RegistryKey<PaintingVariant> SUNFLOWERS = of("sunflowers");
/*     */   public static final RegistryKey<PaintingVariant> TIDES = of("tides");
/*     */   public static final RegistryKey<PaintingVariant> DENNIS = of("dennis");
/*     */   
/*     */   public static void bootstrap(Registerable<PaintingVariant> registry) {
/*  65 */     register(registry, KEBAB, 1, 1);
/*  66 */     register(registry, AZTEC, 1, 1);
/*  67 */     register(registry, ALBAN, 1, 1);
/*  68 */     register(registry, AZTEC2, 1, 1);
/*  69 */     register(registry, BOMB, 1, 1);
/*  70 */     register(registry, PLANT, 1, 1);
/*  71 */     register(registry, WASTELAND, 1, 1);
/*  72 */     register(registry, POOL, 2, 1);
/*  73 */     register(registry, COURBET, 2, 1);
/*  74 */     register(registry, SEA, 2, 1);
/*  75 */     register(registry, SUNSET, 2, 1);
/*  76 */     register(registry, CREEBET, 2, 1);
/*  77 */     register(registry, WANDERER, 1, 2);
/*  78 */     register(registry, GRAHAM, 1, 2);
/*  79 */     register(registry, MATCH, 2, 2);
/*  80 */     register(registry, BUST, 2, 2);
/*  81 */     register(registry, STAGE, 2, 2);
/*  82 */     register(registry, VOID, 2, 2);
/*  83 */     register(registry, SKULL_AND_ROSES, 2, 2);
/*  84 */     register(registry, WITHER, 2, 2, false);
/*  85 */     register(registry, FIGHTERS, 4, 2);
/*  86 */     register(registry, POINTER, 4, 4);
/*  87 */     register(registry, PIGSCENE, 4, 4);
/*  88 */     register(registry, BURNING_SKULL, 4, 4);
/*  89 */     register(registry, SKELETON, 4, 3);
/*  90 */     register(registry, EARTH, 2, 2, false);
/*  91 */     register(registry, WIND, 2, 2, false);
/*  92 */     register(registry, WATER, 2, 2, false);
/*  93 */     register(registry, FIRE, 2, 2, false);
/*  94 */     register(registry, DONKEY_KONG, 4, 3);
/*  95 */     register(registry, BAROQUE, 2, 2);
/*  96 */     register(registry, HUMBLE, 2, 2);
/*  97 */     register(registry, MEDITATIVE, 1, 1);
/*  98 */     register(registry, PRAIRIE_RIDE, 1, 2);
/*  99 */     register(registry, UNPACKED, 4, 4);
/* 100 */     register(registry, BACKYARD, 3, 4);
/* 101 */     register(registry, BOUQUET, 3, 3);
/* 102 */     register(registry, CAVEBIRD, 3, 3);
/* 103 */     register(registry, CHANGING, 4, 2);
/* 104 */     register(registry, COTAN, 3, 3);
/* 105 */     register(registry, ENDBOSS, 3, 3);
/* 106 */     register(registry, FERN, 3, 3);
/* 107 */     register(registry, FINDING, 4, 2);
/* 108 */     register(registry, LOWMIST, 4, 2);
/* 109 */     register(registry, ORB, 4, 4);
/* 110 */     register(registry, OWLEMONS, 3, 3);
/* 111 */     register(registry, PASSAGE, 4, 2);
/* 112 */     register(registry, POND, 3, 4);
/* 113 */     register(registry, SUNFLOWERS, 3, 3);
/* 114 */     register(registry, TIDES, 3, 3);
/* 115 */     register(registry, DENNIS, 3, 3);
/*     */   }
/*     */   
/*     */   private static void register(Registerable<PaintingVariant> registry, RegistryKey<PaintingVariant> key, int width, int height) {
/* 119 */     register(registry, key, width, height, true);
/*     */   }
/*     */   
/*     */   private static void register(Registerable<PaintingVariant> registry, RegistryKey<PaintingVariant> key, int width, int height, boolean hasAuthor) {
/* 123 */     registry.register(key, new PaintingVariant(width, height, key
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 128 */           .getValue(), 
/* 129 */           (Optional)Optional.of(Text.translatable(key.getValue().toTranslationKey("painting", "title")).formatted(Formatting.YELLOW)), 
/* 130 */           hasAuthor ? (Optional)Optional.of(Text.translatable(key.getValue().toTranslationKey("painting", "author")).formatted(Formatting.GRAY)) : Optional.<Text>empty()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static RegistryKey<PaintingVariant> of(String id) {
/* 136 */     return RegistryKey.of(RegistryKeys.PAINTING_VARIANT, Identifier.ofVanilla(id));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\painting\PaintingVariants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */