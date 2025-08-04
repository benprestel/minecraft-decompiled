/*    */ package net.minecraft.world;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public enum Difficulty
/*    */   implements StringIdentifiable {
/*    */   PEACEFUL(0, "peaceful"),
/*    */   EASY(1, "easy"),
/*    */   NORMAL(2, "normal"),
/*    */   HARD(3, "hard");
/*    */   public static final StringIdentifiable.EnumCodec<Difficulty> CODEC;
/*    */   private static final IntFunction<Difficulty> BY_ID;
/*    */   public static final PacketCodec<ByteBuf, Difficulty> PACKET_CODEC;
/*    */   private final int id;
/*    */   private final String name;
/*    */   
/*    */   Difficulty(int id, String name) {
/* 25 */     this.id = id;
/* 26 */     this.name = name;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 30 */     return this.id;
/*    */   }
/*    */   
/*    */   public Text getTranslatableName() {
/* 34 */     return (Text)Text.translatable("options.difficulty." + this.name);
/*    */   }
/*    */   
/*    */   public Text getInfo() {
/* 38 */     return (Text)Text.translatable("options.difficulty." + this.name + ".info");
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public static Difficulty byId(int id) {
/* 43 */     return BY_ID.apply(id);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static Difficulty byName(String name) {
/* 48 */     return (Difficulty)CODEC.byId(name);
/*    */   }
/*    */   
/*    */   public String getName() {
/* 52 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 57 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = StringIdentifiable.createCodec(Difficulty::values);
/*    */     BY_ID = ValueLists.createIndexToValueFunction(Difficulty::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */     PACKET_CODEC = PacketCodecs.indexed(BY_ID, Difficulty::getId);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\Difficulty.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */