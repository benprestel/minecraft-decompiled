/*    */ package net.minecraft.command.argument.serialize;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.ArgumentHelper;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class IntegerArgumentSerializer implements ArgumentSerializer<IntegerArgumentType, IntegerArgumentSerializer.Properties> {
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 11 */     boolean bl = (properties.min != Integer.MIN_VALUE);
/* 12 */     boolean bl2 = (properties.max != Integer.MAX_VALUE);
/* 13 */     packetByteBuf.writeByte(ArgumentHelper.getMinMaxFlag(bl, bl2));
/* 14 */     if (bl) {
/* 15 */       packetByteBuf.writeInt(properties.min);
/*    */     }
/*    */     
/* 18 */     if (bl2) {
/* 19 */       packetByteBuf.writeInt(properties.max);
/*    */     }
/*    */   }
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 24 */     byte b = packetByteBuf.readByte();
/* 25 */     int i = ArgumentHelper.hasMinFlag(b) ? packetByteBuf.readInt() : Integer.MIN_VALUE;
/* 26 */     int j = ArgumentHelper.hasMaxFlag(b) ? packetByteBuf.readInt() : Integer.MAX_VALUE;
/* 27 */     return new Properties(this, i, j);
/*    */   }
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 31 */     if (properties.min != Integer.MIN_VALUE) {
/* 32 */       jsonObject.addProperty("min", Integer.valueOf(properties.min));
/*    */     }
/*    */     
/* 35 */     if (properties.max != Integer.MAX_VALUE) {
/* 36 */       jsonObject.addProperty("max", Integer.valueOf(properties.max));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<IntegerArgumentType>
/*    */   {
/*    */     final int min;
/*    */     
/*    */     final int max;
/*    */     
/*    */     Properties(IntegerArgumentSerializer integerArgumentSerializer, int min, int max) {
/* 49 */       this.min = min;
/* 50 */       this.max = max;
/*    */     }
/*    */     
/*    */     public IntegerArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */       return IntegerArgumentType.integer(this.min, this.max);
/*    */     }
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<IntegerArgumentType, ?> getSerializer() {
/* 59 */       return this.field_37987; } } public Properties getArgumentTypeProperties(IntegerArgumentType integerArgumentType) { return new Properties(this, integerArgumentType.getMinimum(), integerArgumentType.getMaximum()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\IntegerArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */