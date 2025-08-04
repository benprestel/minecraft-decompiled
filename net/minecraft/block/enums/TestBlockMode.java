/*    */ package net.minecraft.block.enums;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum TestBlockMode
/*    */   implements StringIdentifiable
/*    */ {
/*    */   private static final IntFunction<TestBlockMode> INDEX_MAPPER;
/*    */   public static final Codec<TestBlockMode> CODEC;
/*    */   public static final PacketCodec<ByteBuf, TestBlockMode> PACKET_CODEC;
/* 19 */   START(0, "start"), LOG(1, "log"), FAIL(2, "fail"), ACCEPT(3, "accept"); static { INDEX_MAPPER = ValueLists.createIndexToValueFunction(mode -> mode.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = (Codec<TestBlockMode>)StringIdentifiable.createCodec(TestBlockMode::values);
/*    */ 
/*    */     
/* 22 */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, mode -> mode.index); }
/*    */   
/*    */   private final int index; private final String id;
/*    */   private final Text name;
/*    */   private final Text info;
/*    */   
/*    */   TestBlockMode(int index, String id) {
/* 29 */     this.index = index;
/* 30 */     this.id = id;
/* 31 */     this.name = (Text)Text.translatable("test_block.mode." + id);
/* 32 */     this.info = (Text)Text.translatable("test_block.mode_info." + id);
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 37 */     return this.id;
/*    */   }
/*    */   
/*    */   public Text getName() {
/* 41 */     return this.name;
/*    */   }
/*    */   
/*    */   public Text getInfo() {
/* 45 */     return this.info;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\TestBlockMode.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */