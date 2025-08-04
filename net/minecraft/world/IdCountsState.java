/*    */ package net.minecraft.world;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.type.MapIdComponent;
/*    */ 
/*    */ public class IdCountsState extends PersistentState {
/*    */   private static final int field_56476 = -1;
/* 11 */   public static final PersistentStateType<IdCountsState> STATE_TYPE = new PersistentStateType<>("idcounts", IdCountsState::new, CODEC, DataFixTypes.SAVED_DATA_MAP_INDEX); public static final Codec<IdCountsState> CODEC; private int map; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.optionalFieldOf("map", Integer.valueOf(-1)).forGetter(())).apply((Applicative)instance, IdCountsState::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public IdCountsState() {
/* 19 */     this(-1);
/*    */   }
/*    */   
/*    */   public IdCountsState(int map) {
/* 23 */     this.map = map;
/*    */   }
/*    */   
/*    */   public MapIdComponent createNextMapId() {
/* 27 */     MapIdComponent mapIdComponent = new MapIdComponent(++this.map);
/* 28 */     markDirty();
/* 29 */     return mapIdComponent;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\IdCountsState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */