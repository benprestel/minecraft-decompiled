/*    */ package net.minecraft.command.argument.serialize;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.ArgumentHelper;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class DoubleArgumentSerializer implements ArgumentSerializer<DoubleArgumentType, DoubleArgumentSerializer.Properties> {
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 11 */     boolean bl = (properties.min != -1.7976931348623157E308D);
/* 12 */     boolean bl2 = (properties.max != Double.MAX_VALUE);
/* 13 */     packetByteBuf.writeByte(ArgumentHelper.getMinMaxFlag(bl, bl2));
/* 14 */     if (bl) {
/* 15 */       packetByteBuf.writeDouble(properties.min);
/*    */     }
/*    */     
/* 18 */     if (bl2) {
/* 19 */       packetByteBuf.writeDouble(properties.max);
/*    */     }
/*    */   }
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 24 */     byte b = packetByteBuf.readByte();
/* 25 */     double d = ArgumentHelper.hasMinFlag(b) ? packetByteBuf.readDouble() : -1.7976931348623157E308D;
/* 26 */     double e = ArgumentHelper.hasMaxFlag(b) ? packetByteBuf.readDouble() : Double.MAX_VALUE;
/* 27 */     return new Properties(this, d, e);
/*    */   }
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 31 */     if (properties.min != -1.7976931348623157E308D) {
/* 32 */       jsonObject.addProperty("min", Double.valueOf(properties.min));
/*    */     }
/*    */     
/* 35 */     if (properties.max != Double.MAX_VALUE) {
/* 36 */       jsonObject.addProperty("max", Double.valueOf(properties.max));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<DoubleArgumentType>
/*    */   {
/*    */     final double min;
/*    */     
/*    */     final double max;
/*    */     
/*    */     Properties(DoubleArgumentSerializer doubleArgumentSerializer, double min, double max) {
/* 49 */       this.min = min;
/* 50 */       this.max = max;
/*    */     }
/*    */     
/*    */     public DoubleArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */       return DoubleArgumentType.doubleArg(this.min, this.max);
/*    */     }
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<DoubleArgumentType, ?> getSerializer() {
/* 59 */       return this.field_37981; } } public Properties getArgumentTypeProperties(DoubleArgumentType doubleArgumentType) { return new Properties(this, doubleArgumentType.getMinimum(), doubleArgumentType.getMaximum()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\DoubleArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */