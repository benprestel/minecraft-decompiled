/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class BannerPatterns {
/*     */   public static final RegistryKey<BannerPattern> BASE = of("base");
/*     */   public static final RegistryKey<BannerPattern> SQUARE_BOTTOM_LEFT = of("square_bottom_left");
/*     */   public static final RegistryKey<BannerPattern> SQUARE_BOTTOM_RIGHT = of("square_bottom_right");
/*     */   public static final RegistryKey<BannerPattern> SQUARE_TOP_LEFT = of("square_top_left");
/*     */   public static final RegistryKey<BannerPattern> SQUARE_TOP_RIGHT = of("square_top_right");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_BOTTOM = of("stripe_bottom");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_TOP = of("stripe_top");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_LEFT = of("stripe_left");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_RIGHT = of("stripe_right");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_CENTER = of("stripe_center");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_MIDDLE = of("stripe_middle");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_DOWNRIGHT = of("stripe_downright");
/*     */   public static final RegistryKey<BannerPattern> STRIPE_DOWNLEFT = of("stripe_downleft");
/*     */   public static final RegistryKey<BannerPattern> SMALL_STRIPES = of("small_stripes");
/*     */   public static final RegistryKey<BannerPattern> CROSS = of("cross");
/*     */   public static final RegistryKey<BannerPattern> STRAIGHT_CROSS = of("straight_cross");
/*     */   public static final RegistryKey<BannerPattern> TRIANGLE_BOTTOM = of("triangle_bottom");
/*     */   public static final RegistryKey<BannerPattern> TRIANGLE_TOP = of("triangle_top");
/*     */   public static final RegistryKey<BannerPattern> TRIANGLES_BOTTOM = of("triangles_bottom");
/*     */   public static final RegistryKey<BannerPattern> TRIANGLES_TOP = of("triangles_top");
/*     */   public static final RegistryKey<BannerPattern> DIAGONAL_LEFT = of("diagonal_left");
/*     */   public static final RegistryKey<BannerPattern> DIAGONAL_UP_RIGHT = of("diagonal_up_right");
/*     */   public static final RegistryKey<BannerPattern> DIAGONAL_UP_LEFT = of("diagonal_up_left");
/*     */   public static final RegistryKey<BannerPattern> DIAGONAL_RIGHT = of("diagonal_right");
/*     */   public static final RegistryKey<BannerPattern> CIRCLE = of("circle");
/*     */   public static final RegistryKey<BannerPattern> RHOMBUS = of("rhombus");
/*     */   public static final RegistryKey<BannerPattern> HALF_VERTICAL = of("half_vertical");
/*     */   public static final RegistryKey<BannerPattern> HALF_HORIZONTAL = of("half_horizontal");
/*     */   public static final RegistryKey<BannerPattern> HALF_VERTICAL_RIGHT = of("half_vertical_right");
/*     */   public static final RegistryKey<BannerPattern> HALF_HORIZONTAL_BOTTOM = of("half_horizontal_bottom");
/*     */   public static final RegistryKey<BannerPattern> BORDER = of("border");
/*     */   public static final RegistryKey<BannerPattern> CURLY_BORDER = of("curly_border");
/*     */   public static final RegistryKey<BannerPattern> GRADIENT = of("gradient");
/*     */   public static final RegistryKey<BannerPattern> GRADIENT_UP = of("gradient_up");
/*     */   public static final RegistryKey<BannerPattern> BRICKS = of("bricks");
/*     */   public static final RegistryKey<BannerPattern> GLOBE = of("globe");
/*     */   public static final RegistryKey<BannerPattern> CREEPER = of("creeper");
/*     */   public static final RegistryKey<BannerPattern> SKULL = of("skull");
/*     */   public static final RegistryKey<BannerPattern> FLOWER = of("flower");
/*     */   public static final RegistryKey<BannerPattern> MOJANG = of("mojang");
/*     */   public static final RegistryKey<BannerPattern> PIGLIN = of("piglin");
/*     */   public static final RegistryKey<BannerPattern> FLOW = of("flow");
/*     */   public static final RegistryKey<BannerPattern> GUSTER = of("guster");
/*     */   
/*     */   private static RegistryKey<BannerPattern> of(String id) {
/*  54 */     return RegistryKey.of(RegistryKeys.BANNER_PATTERN, Identifier.ofVanilla(id));
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<BannerPattern> registry) {
/*  58 */     register(registry, BASE);
/*  59 */     register(registry, SQUARE_BOTTOM_LEFT);
/*  60 */     register(registry, SQUARE_BOTTOM_RIGHT);
/*  61 */     register(registry, SQUARE_TOP_LEFT);
/*  62 */     register(registry, SQUARE_TOP_RIGHT);
/*  63 */     register(registry, STRIPE_BOTTOM);
/*  64 */     register(registry, STRIPE_TOP);
/*  65 */     register(registry, STRIPE_LEFT);
/*  66 */     register(registry, STRIPE_RIGHT);
/*  67 */     register(registry, STRIPE_CENTER);
/*  68 */     register(registry, STRIPE_MIDDLE);
/*  69 */     register(registry, STRIPE_DOWNRIGHT);
/*  70 */     register(registry, STRIPE_DOWNLEFT);
/*  71 */     register(registry, SMALL_STRIPES);
/*  72 */     register(registry, CROSS);
/*  73 */     register(registry, STRAIGHT_CROSS);
/*  74 */     register(registry, TRIANGLE_BOTTOM);
/*  75 */     register(registry, TRIANGLE_TOP);
/*  76 */     register(registry, TRIANGLES_BOTTOM);
/*  77 */     register(registry, TRIANGLES_TOP);
/*  78 */     register(registry, DIAGONAL_LEFT);
/*  79 */     register(registry, DIAGONAL_UP_RIGHT);
/*  80 */     register(registry, DIAGONAL_UP_LEFT);
/*  81 */     register(registry, DIAGONAL_RIGHT);
/*  82 */     register(registry, CIRCLE);
/*  83 */     register(registry, RHOMBUS);
/*  84 */     register(registry, HALF_VERTICAL);
/*  85 */     register(registry, HALF_HORIZONTAL);
/*  86 */     register(registry, HALF_VERTICAL_RIGHT);
/*  87 */     register(registry, HALF_HORIZONTAL_BOTTOM);
/*  88 */     register(registry, BORDER);
/*  89 */     register(registry, GRADIENT);
/*  90 */     register(registry, GRADIENT_UP);
/*  91 */     register(registry, BRICKS);
/*  92 */     register(registry, CURLY_BORDER);
/*  93 */     register(registry, GLOBE);
/*  94 */     register(registry, CREEPER);
/*  95 */     register(registry, SKULL);
/*  96 */     register(registry, FLOWER);
/*  97 */     register(registry, MOJANG);
/*  98 */     register(registry, PIGLIN);
/*  99 */     register(registry, FLOW);
/* 100 */     register(registry, GUSTER);
/*     */   }
/*     */   
/*     */   public static void register(Registerable<BannerPattern> registry, RegistryKey<BannerPattern> key) {
/* 104 */     registry.register(key, new BannerPattern(key.getValue(), "block.minecraft.banner." + key.getValue().toShortTranslationKey()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BannerPatterns.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */