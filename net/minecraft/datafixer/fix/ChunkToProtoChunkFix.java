/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import it.unimi.dsi.fastutil.shorts.ShortArrayList;
/*    */ import it.unimi.dsi.fastutil.shorts.ShortList;
/*    */ import java.nio.ByteBuffer;
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.IntStream;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class ChunkToProtoChunkFix extends DataFix {
/*    */   private static final int field_29881 = 16;
/*    */   
/*    */   public ChunkToProtoChunkFix(Schema schema, boolean bl) {
/* 20 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 25 */     return writeFixAndRead("ChunkToProtoChunkFix", getInputSchema().getType(TypeReferences.CHUNK), getOutputSchema().getType(TypeReferences.CHUNK), chunkDynamic -> chunkDynamic.update("Level", ChunkToProtoChunkFix::fixLevel));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> fixLevel(Dynamic<T> levelDynamic) {
/*    */     String string;
/* 34 */     boolean bl = levelDynamic.get("TerrainPopulated").asBoolean(false);
/* 35 */     boolean bl2 = (levelDynamic.get("LightPopulated").asNumber().result().isEmpty() || levelDynamic.get("LightPopulated").asBoolean(false));
/*    */     
/* 37 */     if (bl) {
/* 38 */       if (bl2) {
/* 39 */         string = "mobs_spawned";
/*    */       } else {
/* 41 */         string = "decorated";
/*    */       } 
/*    */     } else {
/* 44 */       string = "carved";
/*    */     } 
/*    */     
/* 47 */     return fixTileTicks(fixBiomes(levelDynamic)).set("Status", levelDynamic.createString(string)).set("hasLegacyStructureData", levelDynamic.createBoolean(true));
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> fixBiomes(Dynamic<T> levelDynamic) {
/* 51 */     return levelDynamic.update("Biomes", biomesDynamic -> (Dynamic)DataFixUtils.orElse(biomesDynamic.asByteBufferOpt().result().map(()), biomesDynamic));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> fixTileTicks(Dynamic<T> levelDynamic) {
/* 65 */     return (Dynamic<T>)DataFixUtils.orElse(levelDynamic
/* 66 */         .get("TileTicks").asStreamOpt().result().map(tileTicksDynamic -> { List<ShortList> list = (List<ShortList>)IntStream.range(0, 16).mapToObj(()).collect(Collectors.toList()); tileTicksDynamic.forEach(()); return dynamic.remove("TileTicks").set("ToBeTicked", dynamic.createList(list.stream().map(()))); }), levelDynamic);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static short packChunkSectionPos(int x, int y, int z) {
/* 93 */     return (short)(x & 0xF | (y & 0xF) << 4 | (z & 0xF) << 8);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkToProtoChunkFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */