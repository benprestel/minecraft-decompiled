/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.util.StringIdentifiable;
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
/*     */ public enum Mode
/*     */   implements StringIdentifiable
/*     */ {
/*     */   REPLACE_ALL("replace_all", (MapCodec)ListOperation.ReplaceAll.CODEC),
/*     */   REPLACE_SECTION("replace_section", (MapCodec)ListOperation.ReplaceSection.CODEC),
/*     */   INSERT("insert", (MapCodec)ListOperation.Insert.CODEC),
/*     */   APPEND("append", (MapCodec)ListOperation.Append.CODEC);
/*     */   public static final Codec<Mode> CODEC;
/*     */   private final String id;
/*     */   final MapCodec<? extends ListOperation> codec;
/*     */   
/*     */   Mode(String id, MapCodec<? extends ListOperation> codec) {
/* 108 */     this.id = id;
/* 109 */     this.codec = codec;
/*     */   }
/*     */   
/*     */   public MapCodec<? extends ListOperation> getCodec() {
/* 113 */     return this.codec;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 118 */     return this.id;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = (Codec<Mode>)StringIdentifiable.createCodec(Mode::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\ListOperation$Mode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */