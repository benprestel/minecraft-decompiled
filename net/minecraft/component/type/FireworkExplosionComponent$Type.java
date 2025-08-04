/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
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
/*     */ public enum Type
/*     */   implements StringIdentifiable
/*     */ {
/*     */   SMALL_BALL(0, "small_ball"),
/*     */   LARGE_BALL(1, "large_ball"),
/*     */   STAR(2, "star"),
/*     */   CREEPER(3, "creeper"),
/*     */   BURST(4, "burst");
/*     */   private static final IntFunction<Type> BY_ID;
/*     */   public static final PacketCodec<ByteBuf, Type> PACKET_CODEC;
/*     */   public static final Codec<Type> CODEC;
/*     */   private final int id;
/*     */   private final String name;
/*     */   
/*     */   Type(int id, String name) {
/* 122 */     this.id = id;
/* 123 */     this.name = name;
/*     */   }
/*     */   
/*     */   public MutableText getName() {
/* 127 */     return Text.translatable("item.minecraft.firework_star.shape." + this.name);
/*     */   }
/*     */   
/*     */   public int getId() {
/* 131 */     return this.id;
/*     */   }
/*     */   
/*     */   public static Type byId(int id) {
/* 135 */     return BY_ID.apply(id);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 140 */     return this.name;
/*     */   }
/*     */   
/*     */   static {
/*     */     BY_ID = ValueLists.createIndexToValueFunction(Type::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*     */     PACKET_CODEC = PacketCodecs.indexed(BY_ID, Type::getId);
/*     */     CODEC = StringIdentifiable.createBasicCodec(Type::values);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\FireworkExplosionComponent$Type.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */