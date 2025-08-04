/*    */ package net.minecraft.util.math.random;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class RandomSequence {
/*    */   public static final Codec<RandomSequence> CODEC;
/*    */   
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Xoroshiro128PlusPlusRandom.CODEC.fieldOf("source").forGetter(())).apply((Applicative)instance, RandomSequence::new));
/*    */   }
/*    */   private final Xoroshiro128PlusPlusRandom source;
/*    */   
/*    */   public RandomSequence(Xoroshiro128PlusPlusRandom source) {
/* 15 */     this.source = source;
/*    */   }
/*    */   
/*    */   public RandomSequence(long seed, Identifier id) {
/* 19 */     this(createSource(seed, Optional.of(id)));
/*    */   }
/*    */   
/*    */   public RandomSequence(long seed, Optional<Identifier> id) {
/* 23 */     this(createSource(seed, id));
/*    */   }
/*    */   
/*    */   private static Xoroshiro128PlusPlusRandom createSource(long seed, Optional<Identifier> id) {
/* 27 */     RandomSeed.XoroshiroSeed xoroshiroSeed = RandomSeed.createUnmixedXoroshiroSeed(seed);
/* 28 */     if (id.isPresent()) {
/* 29 */       xoroshiroSeed = xoroshiroSeed.split(createSeed(id.get()));
/*    */     }
/*    */     
/* 32 */     return new Xoroshiro128PlusPlusRandom(xoroshiroSeed.mix());
/*    */   }
/*    */   
/*    */   public static RandomSeed.XoroshiroSeed createSeed(Identifier id) {
/* 36 */     return RandomSeed.createXoroshiroSeed(id.toString());
/*    */   }
/*    */   
/*    */   public Random getSource() {
/* 40 */     return this.source;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\RandomSequence.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */