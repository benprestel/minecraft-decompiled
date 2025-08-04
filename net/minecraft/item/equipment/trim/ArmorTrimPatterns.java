/*    */ package net.minecraft.item.equipment.trim;
/*    */ 
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class ArmorTrimPatterns {
/*    */   public static final RegistryKey<ArmorTrimPattern> SENTRY = of("sentry");
/*    */   public static final RegistryKey<ArmorTrimPattern> DUNE = of("dune");
/*    */   public static final RegistryKey<ArmorTrimPattern> COAST = of("coast");
/*    */   public static final RegistryKey<ArmorTrimPattern> WILD = of("wild");
/*    */   public static final RegistryKey<ArmorTrimPattern> WARD = of("ward");
/*    */   public static final RegistryKey<ArmorTrimPattern> EYE = of("eye");
/*    */   public static final RegistryKey<ArmorTrimPattern> VEX = of("vex");
/*    */   public static final RegistryKey<ArmorTrimPattern> TIDE = of("tide");
/*    */   public static final RegistryKey<ArmorTrimPattern> SNOUT = of("snout");
/*    */   public static final RegistryKey<ArmorTrimPattern> RIB = of("rib");
/*    */   public static final RegistryKey<ArmorTrimPattern> SPIRE = of("spire");
/*    */   public static final RegistryKey<ArmorTrimPattern> WAYFINDER = of("wayfinder");
/*    */   public static final RegistryKey<ArmorTrimPattern> SHAPER = of("shaper");
/*    */   public static final RegistryKey<ArmorTrimPattern> SILENCE = of("silence");
/*    */   public static final RegistryKey<ArmorTrimPattern> RAISER = of("raiser");
/*    */   public static final RegistryKey<ArmorTrimPattern> HOST = of("host");
/*    */   public static final RegistryKey<ArmorTrimPattern> FLOW = of("flow");
/*    */   public static final RegistryKey<ArmorTrimPattern> BOLT = of("bolt");
/*    */   
/*    */   public static void bootstrap(Registerable<ArmorTrimPattern> registry) {
/* 31 */     register(registry, SENTRY);
/* 32 */     register(registry, DUNE);
/* 33 */     register(registry, COAST);
/* 34 */     register(registry, WILD);
/* 35 */     register(registry, WARD);
/* 36 */     register(registry, EYE);
/* 37 */     register(registry, VEX);
/* 38 */     register(registry, TIDE);
/* 39 */     register(registry, SNOUT);
/* 40 */     register(registry, RIB);
/* 41 */     register(registry, SPIRE);
/* 42 */     register(registry, WAYFINDER);
/* 43 */     register(registry, SHAPER);
/* 44 */     register(registry, SILENCE);
/* 45 */     register(registry, RAISER);
/* 46 */     register(registry, HOST);
/* 47 */     register(registry, FLOW);
/* 48 */     register(registry, BOLT);
/*    */   }
/*    */   
/*    */   public static void register(Registerable<ArmorTrimPattern> registry, RegistryKey<ArmorTrimPattern> key) {
/* 52 */     ArmorTrimPattern armorTrimPattern = new ArmorTrimPattern(getId(key), (Text)Text.translatable(Util.createTranslationKey("trim_pattern", key.getValue())), false);
/* 53 */     registry.register(key, armorTrimPattern);
/*    */   }
/*    */   
/*    */   private static RegistryKey<ArmorTrimPattern> of(String id) {
/* 57 */     return RegistryKey.of(RegistryKeys.TRIM_PATTERN, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   public static Identifier getId(RegistryKey<ArmorTrimPattern> key) {
/* 61 */     return key.getValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\trim\ArmorTrimPatterns.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */