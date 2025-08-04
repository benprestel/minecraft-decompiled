/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum Variant
/*     */   implements StringIdentifiable
/*     */ {
/*     */   SMALL("small", 0, 0.5F),
/*     */   MEDIUM("medium", 1, 1.0F),
/*     */   LARGE("large", 2, 1.5F);
/*     */   public static final Variant DEFAULT;
/*     */   public static final StringIdentifiable.EnumCodec<Variant> CODEC;
/*     */   static final IntFunction<Variant> FROM_INDEX;
/*     */   public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC;
/*     */   private final String id;
/*     */   final int index;
/*     */   final float scale;
/*     */   
/*     */   Variant(String id, int index, float scale) {
/* 171 */     this.id = id;
/* 172 */     this.index = index;
/* 173 */     this.scale = scale;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 178 */     return this.id;
/*     */   }
/*     */   
/*     */   int getIndex() {
/* 182 */     return this.index;
/*     */   }
/*     */   
/*     */   static {
/*     */     DEFAULT = MEDIUM;
/*     */     CODEC = StringIdentifiable.createCodec(Variant::values);
/*     */     FROM_INDEX = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.CLAMP);
/*     */     PACKET_CODEC = PacketCodecs.indexed(FROM_INDEX, Variant::getIndex);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SalmonEntity$Variant.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */