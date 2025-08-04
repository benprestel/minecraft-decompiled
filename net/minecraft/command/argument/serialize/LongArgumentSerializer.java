/*    */ package net.minecraft.command.argument.serialize;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.LongArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.ArgumentHelper;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class LongArgumentSerializer implements ArgumentSerializer<LongArgumentType, LongArgumentSerializer.Properties> {
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 11 */     boolean bl = (properties.min != Long.MIN_VALUE);
/* 12 */     boolean bl2 = (properties.max != Long.MAX_VALUE);
/* 13 */     packetByteBuf.writeByte(ArgumentHelper.getMinMaxFlag(bl, bl2));
/* 14 */     if (bl) {
/* 15 */       packetByteBuf.writeLong(properties.min);
/*    */     }
/*    */     
/* 18 */     if (bl2) {
/* 19 */       packetByteBuf.writeLong(properties.max);
/*    */     }
/*    */   }
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 24 */     byte b = packetByteBuf.readByte();
/* 25 */     long l = ArgumentHelper.hasMinFlag(b) ? packetByteBuf.readLong() : Long.MIN_VALUE;
/* 26 */     long m = ArgumentHelper.hasMaxFlag(b) ? packetByteBuf.readLong() : Long.MAX_VALUE;
/* 27 */     return new Properties(this, l, m);
/*    */   }
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 31 */     if (properties.min != Long.MIN_VALUE) {
/* 32 */       jsonObject.addProperty("min", Long.valueOf(properties.min));
/*    */     }
/*    */     
/* 35 */     if (properties.max != Long.MAX_VALUE) {
/* 36 */       jsonObject.addProperty("max", Long.valueOf(properties.max));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<LongArgumentType>
/*    */   {
/*    */     final long min;
/*    */     
/*    */     final long max;
/*    */     
/*    */     Properties(LongArgumentSerializer longArgumentSerializer, long min, long max) {
/* 49 */       this.min = min;
/* 50 */       this.max = max;
/*    */     }
/*    */     
/*    */     public LongArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */       return LongArgumentType.longArg(this.min, this.max);
/*    */     }
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<LongArgumentType, ?> getSerializer() {
/* 59 */       return this.field_37990; } } public Properties getArgumentTypeProperties(LongArgumentType longArgumentType) { return new Properties(this, longArgumentType.getMinimum(), longArgumentType.getMaximum()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\LongArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */