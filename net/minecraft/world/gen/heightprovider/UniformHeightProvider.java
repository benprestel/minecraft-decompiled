/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*    */ import it.unimi.dsi.fastutil.longs.LongSet;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class UniformHeightProvider extends HeightProvider {
/* 16 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<UniformHeightProvider> UNIFORM_CODEC; static { UNIFORM_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("min_inclusive").forGetter(()), (App)YOffset.OFFSET_CODEC.fieldOf("max_inclusive").forGetter(())).apply((Applicative)instance, UniformHeightProvider::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   private final YOffset minOffset;
/*    */   
/*    */   private final YOffset maxOffset;
/*    */   
/*    */   private final LongSet warnedEmptyHeightRanges;
/*    */ 
/*    */   
/*    */   private UniformHeightProvider(YOffset minOffset, YOffset maxOffset) {
/* 28 */     this.warnedEmptyHeightRanges = (LongSet)new LongOpenHashSet(); this.minOffset = minOffset;
/* 29 */     this.maxOffset = maxOffset;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static UniformHeightProvider create(YOffset minOffset, YOffset maxOffset) {
/* 37 */     return new UniformHeightProvider(minOffset, maxOffset);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 42 */     int i = this.minOffset.getY(context);
/* 43 */     int j = this.maxOffset.getY(context);
/* 44 */     if (i > j) {
/* 45 */       if (this.warnedEmptyHeightRanges.add(i << 32L | j)) {
/* 46 */         LOGGER.warn("Empty height range: {}", this);
/*    */       }
/*    */       
/* 49 */       return i;
/*    */     } 
/* 51 */     return MathHelper.nextBetween(random, i, j);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 57 */     return HeightProviderType.UNIFORM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 61 */     return "[" + String.valueOf(this.minOffset) + "-" + String.valueOf(this.maxOffset) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\UniformHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */