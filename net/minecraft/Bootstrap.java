/*     */ package net.minecraft;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.PrintStream;
/*     */ import java.time.Duration;
/*     */ import java.time.Instant;
/*     */ import java.util.Set;
/*     */ import java.util.TreeSet;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.AbstractBlock;
/*     */ import net.minecraft.block.ComposterBlock;
/*     */ import net.minecraft.block.FireBlock;
/*     */ import net.minecraft.block.cauldron.CauldronBehavior;
/*     */ import net.minecraft.block.dispenser.DispenserBehavior;
/*     */ import net.minecraft.command.EntitySelectorOptions;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeRegistry;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemGroups;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Language;
/*     */ import net.minecraft.util.annotation.UsesSystemOut;
/*     */ import net.minecraft.util.logging.DebugLoggerPrintStream;
/*     */ import net.minecraft.util.logging.LoggerPrintStream;
/*     */ import net.minecraft.world.GameRules;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ @UsesSystemOut(reason = "System.out setup")
/*     */ public class Bootstrap
/*     */ {
/*     */   public static final PrintStream SYSOUT = System.out;
/*     */   private static volatile boolean initialized;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final AtomicLong LOAD_TIME = new AtomicLong(-1L);
/*     */   
/*     */   public static void initialize() {
/*  44 */     if (initialized)
/*  45 */       return;  initialized = true;
/*  46 */     Instant instant = Instant.now();
/*  47 */     if (Registries.REGISTRIES.getIds().isEmpty()) {
/*  48 */       throw new IllegalStateException("Unable to load registries");
/*     */     }
/*  50 */     FireBlock.registerDefaultFlammables();
/*  51 */     ComposterBlock.registerDefaultCompostableItems();
/*  52 */     if (EntityType.getId(EntityType.PLAYER) == null) {
/*  53 */       throw new IllegalStateException("Failed loading EntityTypes");
/*     */     }
/*  55 */     EntitySelectorOptions.register();
/*  56 */     DispenserBehavior.registerDefaults();
/*  57 */     CauldronBehavior.registerBehavior();
/*  58 */     Registries.bootstrap();
/*  59 */     ItemGroups.collect();
/*  60 */     setOutputStreams();
/*  61 */     LOAD_TIME.set(Duration.between(instant, Instant.now()).toMillis());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> void collectMissingTranslations(Iterable<T> registry, Function<T, String> keyExtractor, Set<String> translationKeys) {
/*  68 */     Language language = Language.getInstance();
/*  69 */     registry.forEach(object -> {
/*     */           String string = function.apply(object);
/*     */           if (!language.hasTranslation(string)) {
/*     */             set.add(string);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static void collectMissingGameRuleTranslations(Set<String> translations) {
/*  78 */     Language language = Language.getInstance();
/*  79 */     GameRules gameRules = new GameRules(FeatureFlags.FEATURE_MANAGER.getFeatureSet());
/*  80 */     gameRules.accept(new GameRules.Visitor(language, translations)
/*     */         {
/*     */           public <T extends GameRules.Rule<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type) {
/*  83 */             if (!this.field_24373.hasTranslation(key.getTranslationKey())) {
/*  84 */               this.field_24374.add(key.getName());
/*     */             }
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public static Set<String> getMissingTranslations() {
/*  91 */     Set<String> set = new TreeSet<>();
/*  92 */     collectMissingTranslations((Iterable<?>)Registries.ATTRIBUTE, EntityAttribute::getTranslationKey, set);
/*  93 */     collectMissingTranslations((Iterable<?>)Registries.ENTITY_TYPE, EntityType::getTranslationKey, set);
/*  94 */     collectMissingTranslations((Iterable<?>)Registries.STATUS_EFFECT, StatusEffect::getTranslationKey, set);
/*  95 */     collectMissingTranslations((Iterable<?>)Registries.ITEM, Item::getTranslationKey, set);
/*  96 */     collectMissingTranslations((Iterable<?>)Registries.BLOCK, AbstractBlock::getTranslationKey, set);
/*  97 */     collectMissingTranslations((Iterable<?>)Registries.CUSTOM_STAT, stat -> "stat." + stat.toString().replace(':', '.'), set);
/*  98 */     collectMissingGameRuleTranslations(set);
/*  99 */     return set;
/*     */   }
/*     */   
/*     */   public static void ensureBootstrapped(Supplier<String> callerGetter) {
/* 103 */     if (!initialized) {
/* 104 */       throw createNotBootstrappedException(callerGetter);
/*     */     }
/*     */   }
/*     */   
/*     */   private static RuntimeException createNotBootstrappedException(Supplier<String> callerGetter) {
/*     */     try {
/* 110 */       String string = callerGetter.get();
/* 111 */       return new IllegalArgumentException("Not bootstrapped (called from " + string + ")");
/* 112 */     } catch (Exception exception) {
/* 113 */       RuntimeException runtimeException = new IllegalArgumentException("Not bootstrapped (failed to resolve location)");
/* 114 */       runtimeException.addSuppressed(exception);
/* 115 */       return runtimeException;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void logMissing() {
/* 120 */     ensureBootstrapped(() -> "validate");
/* 121 */     if (SharedConstants.isDevelopment) {
/* 122 */       getMissingTranslations().forEach(key -> LOGGER.error("Missing translations: {}", key));
/* 123 */       CommandManager.checkMissing();
/*     */     } 
/*     */     
/* 126 */     DefaultAttributeRegistry.checkMissing();
/*     */   }
/*     */   
/*     */   private static void setOutputStreams() {
/* 130 */     if (LOGGER.isDebugEnabled()) {
/* 131 */       System.setErr((PrintStream)new DebugLoggerPrintStream("STDERR", System.err));
/* 132 */       System.setOut((PrintStream)new DebugLoggerPrintStream("STDOUT", SYSOUT));
/*     */     } else {
/* 134 */       System.setErr((PrintStream)new LoggerPrintStream("STDERR", System.err));
/* 135 */       System.setOut((PrintStream)new LoggerPrintStream("STDOUT", SYSOUT));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void println(String str) {
/* 140 */     SYSOUT.println(str);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\Bootstrap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */