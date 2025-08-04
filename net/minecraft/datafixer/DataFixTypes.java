/*    */ package net.minecraft.datafixer;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtOps;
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
/*    */ public enum DataFixTypes
/*    */ {
/*    */   DataFixTypes(DSL.TypeReference typeReference) {
/*    */     this.typeReference = typeReference;
/*    */   }
/*    */   
/*    */   static int getSaveVersionId() {
/*    */     return SharedConstants.getGameVersion().dataVersion().id();
/*    */   }
/*    */   
/*    */   public <A> Codec<A> createDataFixingCodec(Codec<A> baseCodec, DataFixer dataFixer, int currentDataVersion) {
/*    */     return new Codec<A>(this, baseCodec, currentDataVersion, dataFixer)
/*    */       {
/*    */         public <T> DataResult<T> encode(A input, DynamicOps<T> ops, T prefix) {
/*    */           return this.field_46087.encode(input, ops, prefix).flatMap(encoded -> dynamicOps.mergeToMap(encoded, dynamicOps.createString("DataVersion"), dynamicOps.createInt(DataFixTypes.getSaveVersionId())));
/*    */         }
/*    */         
/*    */         public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> ops, T input) {
/*    */           Objects.requireNonNull(ops);
/*    */           int i = ((Integer)ops.get(input, "DataVersion").flatMap(ops::getNumberValue).map(Number::intValue).result().orElse(Integer.valueOf(this.field_46088))).intValue();
/*    */           Dynamic<T> dynamic = new Dynamic(ops, ops.remove(input, "DataVersion"));
/*    */           Dynamic<T> dynamic2 = this.field_46090.update(this.field_46089, dynamic, i);
/*    */           return this.field_46087.decode(dynamic2);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   public <T> Dynamic<T> update(DataFixer dataFixer, Dynamic<T> dynamic, int oldVersion, int newVersion) {
/*    */     return dataFixer.update(this.typeReference, dynamic, oldVersion, newVersion);
/*    */   }
/*    */   
/*    */   public <T> Dynamic<T> update(DataFixer dataFixer, Dynamic<T> dynamic, int oldVersion) {
/*    */     return update(dataFixer, dynamic, oldVersion, getSaveVersionId());
/*    */   }
/*    */   
/*    */   public NbtCompound update(DataFixer dataFixer, NbtCompound nbt, int oldVersion, int newVersion) {
/*    */     return (NbtCompound)update(dataFixer, new Dynamic((DynamicOps)NbtOps.INSTANCE, nbt), oldVersion, newVersion).getValue();
/*    */   }
/*    */   
/*    */   public static final Set<DSL.TypeReference> REQUIRED_TYPES;
/*    */   private final DSL.TypeReference typeReference;
/* 99 */   LEVEL(TypeReferences.LEVEL), LEVEL_SUMMARY(TypeReferences.LIGHTWEIGHT_LEVEL), PLAYER(TypeReferences.PLAYER), CHUNK(TypeReferences.CHUNK), HOTBAR(TypeReferences.HOTBAR), OPTIONS(TypeReferences.OPTIONS), STRUCTURE(TypeReferences.STRUCTURE), STATS(TypeReferences.STATS), SAVED_DATA_COMMAND_STORAGE(TypeReferences.SAVED_DATA_COMMAND_STORAGE), SAVED_DATA_FORCED_CHUNKS(TypeReferences.TICKETS_SAVED_DATA), SAVED_DATA_MAP_DATA(TypeReferences.SAVED_DATA_MAP_DATA), SAVED_DATA_MAP_INDEX(TypeReferences.SAVED_DATA_IDCOUNTS), SAVED_DATA_RAIDS(TypeReferences.SAVED_DATA_RAIDS), SAVED_DATA_RANDOM_SEQUENCES(TypeReferences.SAVED_DATA_RANDOM_SEQUENCES), SAVED_DATA_SCOREBOARD(TypeReferences.SAVED_DATA_SCOREBOARD), SAVED_DATA_STRUCTURE_FEATURE_INDICES(TypeReferences.SAVED_DATA_STRUCTURE_FEATURE_INDICES), ADVANCEMENTS(TypeReferences.ADVANCEMENTS), POI_CHUNK(TypeReferences.POI_CHUNK), WORLD_GEN_SETTINGS(TypeReferences.WORLD_GEN_SETTINGS), ENTITY_CHUNK(TypeReferences.ENTITY_CHUNK); public NbtCompound update(DataFixer dataFixer, NbtCompound nbt, int oldVersion) { return update(dataFixer, nbt, oldVersion, getSaveVersionId()); } static { REQUIRED_TYPES = Set.of(LEVEL_SUMMARY.typeReference); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\DataFixTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */