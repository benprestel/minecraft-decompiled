/*     */ package net.minecraft.world.biome.source.util;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.util.dynamic.Codecs;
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
/*     */ public class Entries<T>
/*     */ {
/*     */   private final List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries;
/*     */   private final MultiNoiseUtil.SearchTree<T> tree;
/*     */   
/*     */   public static <T> Codec<Entries<T>> createCodec(MapCodec<T> entryCodec) {
/*  90 */     return Codecs.nonEmptyList(RecordCodecBuilder.create(instance -> instance.group((App)MultiNoiseUtil.NoiseHypercube.CODEC.fieldOf("parameters").forGetter(Pair::getFirst), (App)mapCodec.forGetter(Pair::getSecond)).apply((Applicative)instance, Pair::of))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  95 */         .listOf()).xmap(Entries::new, Entries::getEntries);
/*     */   }
/*     */   
/*     */   public Entries(List<Pair<MultiNoiseUtil.NoiseHypercube, T>> entries) {
/*  99 */     this.entries = entries;
/* 100 */     this.tree = MultiNoiseUtil.SearchTree.create(entries);
/*     */   }
/*     */   
/*     */   public List<Pair<MultiNoiseUtil.NoiseHypercube, T>> getEntries() {
/* 104 */     return this.entries;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get(MultiNoiseUtil.NoiseValuePoint point) {
/* 113 */     return getValue(point);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public T getValueSimple(MultiNoiseUtil.NoiseValuePoint point) {
/* 124 */     Iterator<Pair<MultiNoiseUtil.NoiseHypercube, T>> iterator = getEntries().iterator();
/* 125 */     Pair<MultiNoiseUtil.NoiseHypercube, T> pair = iterator.next();
/* 126 */     long l = ((MultiNoiseUtil.NoiseHypercube)pair.getFirst()).getSquaredDistance(point);
/* 127 */     T object = (T)pair.getSecond();
/*     */     
/* 129 */     while (iterator.hasNext()) {
/* 130 */       Pair<MultiNoiseUtil.NoiseHypercube, T> pair2 = iterator.next();
/* 131 */       long m = ((MultiNoiseUtil.NoiseHypercube)pair2.getFirst()).getSquaredDistance(point);
/* 132 */       if (m < l) {
/* 133 */         l = m;
/* 134 */         object = (T)pair2.getSecond();
/*     */       } 
/*     */     } 
/*     */     
/* 138 */     return object;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T getValue(MultiNoiseUtil.NoiseValuePoint point) {
/* 147 */     return getValue(point, MultiNoiseUtil.SearchTree.TreeNode::getSquaredDistance);
/*     */   }
/*     */   
/*     */   protected T getValue(MultiNoiseUtil.NoiseValuePoint point, MultiNoiseUtil.NodeDistanceFunction<T> distanceFunction) {
/* 151 */     return this.tree.get(point, distanceFunction);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\sourc\\util\MultiNoiseUtil$Entries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */