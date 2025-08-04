/*    */ package net.minecraft.world;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.longs.LongCollection;
/*    */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*    */ import it.unimi.dsi.fastutil.longs.LongSet;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Supplier;
/*    */ 
/*    */ public class ChunkUpdateState extends PersistentState {
/*    */   private final LongSet all;
/*    */   private final LongSet remaining;
/* 15 */   private static final Codec<LongSet> LONG_SET_CODEC = Codec.LONG_STREAM.xmap(LongOpenHashSet::toSet, LongCollection::longStream); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LONG_SET_CODEC.fieldOf("All").forGetter(()), (App)LONG_SET_CODEC.fieldOf("Remaining").forGetter(())).apply((Applicative)instance, ChunkUpdateState::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<ChunkUpdateState> CODEC;
/*    */   
/*    */   public static PersistentStateType<ChunkUpdateState> createStateType(String id) {
/* 22 */     return new PersistentStateType<>(id, ChunkUpdateState::new, CODEC, DataFixTypes.SAVED_DATA_STRUCTURE_FEATURE_INDICES);
/*    */   }
/*    */   
/*    */   private ChunkUpdateState(LongSet all, LongSet remaining) {
/* 26 */     this.all = all;
/* 27 */     this.remaining = remaining;
/*    */   }
/*    */   
/*    */   public ChunkUpdateState() {
/* 31 */     this((LongSet)new LongOpenHashSet(), (LongSet)new LongOpenHashSet());
/*    */   }
/*    */   
/*    */   public void add(long pos) {
/* 35 */     this.all.add(pos);
/* 36 */     this.remaining.add(pos);
/* 37 */     markDirty();
/*    */   }
/*    */   
/*    */   public boolean contains(long pos) {
/* 41 */     return this.all.contains(pos);
/*    */   }
/*    */   
/*    */   public boolean isRemaining(long pos) {
/* 45 */     return this.remaining.contains(pos);
/*    */   }
/*    */   
/*    */   public void markResolved(long pos) {
/* 49 */     if (this.remaining.remove(pos)) {
/* 50 */       markDirty();
/*    */     }
/*    */   }
/*    */   
/*    */   public LongSet getAll() {
/* 55 */     return this.all;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\ChunkUpdateState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */