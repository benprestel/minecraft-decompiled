/*    */ package net.minecraft.world.gen;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.OptionalLong;
/*    */ import org.apache.commons.lang3.StringUtils;
/*    */ 
/*    */ public class GeneratorOptions {
/* 13 */   public static final GeneratorOptions DEMO_OPTIONS = new GeneratorOptions("North Carolina".hashCode(), true, true); public static final MapCodec<GeneratorOptions> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.LONG.fieldOf("seed").stable().forGetter(GeneratorOptions::getSeed), (App)Codec.BOOL.fieldOf("generate_features").orElse(Boolean.valueOf(true)).stable().forGetter(GeneratorOptions::shouldGenerateStructures), (App)Codec.BOOL.fieldOf("bonus_chest").orElse(Boolean.valueOf(false)).stable().forGetter(GeneratorOptions::hasBonusChest), (App)Codec.STRING.lenientOptionalFieldOf("legacy_custom_options").stable().forGetter(())).apply((Applicative)instance, instance.stable(GeneratorOptions::new))); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final long seed;
/*    */   
/*    */   private final boolean generateStructures;
/*    */   
/*    */   private final boolean bonusChest;
/*    */   
/*    */   private final Optional<String> legacyCustomOptions;
/*    */ 
/*    */   
/*    */   public GeneratorOptions(long seed, boolean generateStructures, boolean bonusChest) {
/* 28 */     this(seed, generateStructures, bonusChest, Optional.empty());
/*    */   }
/*    */   
/*    */   public static GeneratorOptions createRandom() {
/* 32 */     return new GeneratorOptions(getRandomSeed(), true, false);
/*    */   }
/*    */   
/*    */   public static GeneratorOptions createTestWorld() {
/* 36 */     return new GeneratorOptions(getRandomSeed(), false, false);
/*    */   }
/*    */   
/*    */   private GeneratorOptions(long seed, boolean generateStructures, boolean bonusChest, Optional<String> legacyCustomOptions) {
/* 40 */     this.seed = seed;
/* 41 */     this.generateStructures = generateStructures;
/* 42 */     this.bonusChest = bonusChest;
/* 43 */     this.legacyCustomOptions = legacyCustomOptions;
/*    */   }
/*    */   
/*    */   public long getSeed() {
/* 47 */     return this.seed;
/*    */   }
/*    */   
/*    */   public boolean shouldGenerateStructures() {
/* 51 */     return this.generateStructures;
/*    */   }
/*    */   
/*    */   public boolean hasBonusChest() {
/* 55 */     return this.bonusChest;
/*    */   }
/*    */   
/*    */   public boolean isLegacyCustomizedType() {
/* 59 */     return this.legacyCustomOptions.isPresent();
/*    */   }
/*    */   
/*    */   public GeneratorOptions withBonusChest(boolean bonusChest) {
/* 63 */     return new GeneratorOptions(this.seed, this.generateStructures, bonusChest, this.legacyCustomOptions);
/*    */   }
/*    */   
/*    */   public GeneratorOptions withStructures(boolean structures) {
/* 67 */     return new GeneratorOptions(this.seed, structures, this.bonusChest, this.legacyCustomOptions);
/*    */   }
/*    */   
/*    */   public GeneratorOptions withSeed(OptionalLong seed) {
/* 71 */     return new GeneratorOptions(seed.orElse(getRandomSeed()), this.generateStructures, this.bonusChest, this.legacyCustomOptions);
/*    */   }
/*    */   
/*    */   public static OptionalLong parseSeed(String seed) {
/* 75 */     seed = seed.trim();
/* 76 */     if (StringUtils.isEmpty(seed)) {
/* 77 */       return OptionalLong.empty();
/*    */     }
/*    */     try {
/* 80 */       return OptionalLong.of(Long.parseLong(seed));
/* 81 */     } catch (NumberFormatException numberFormatException) {
/* 82 */       return OptionalLong.of(seed.hashCode());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static long getRandomSeed() {
/* 88 */     return Random.create().nextLong();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\GeneratorOptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */