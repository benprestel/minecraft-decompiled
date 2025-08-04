/*    */ package net.minecraft.command.argument.serialize;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.ArgumentHelper;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class FloatArgumentSerializer implements ArgumentSerializer<FloatArgumentType, FloatArgumentSerializer.Properties> {
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 11 */     boolean bl = (properties.min != -3.4028235E38F);
/* 12 */     boolean bl2 = (properties.max != Float.MAX_VALUE);
/* 13 */     packetByteBuf.writeByte(ArgumentHelper.getMinMaxFlag(bl, bl2));
/* 14 */     if (bl) {
/* 15 */       packetByteBuf.writeFloat(properties.min);
/*    */     }
/*    */     
/* 18 */     if (bl2) {
/* 19 */       packetByteBuf.writeFloat(properties.max);
/*    */     }
/*    */   }
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 24 */     byte b = packetByteBuf.readByte();
/* 25 */     float f = ArgumentHelper.hasMinFlag(b) ? packetByteBuf.readFloat() : -3.4028235E38F;
/* 26 */     float g = ArgumentHelper.hasMaxFlag(b) ? packetByteBuf.readFloat() : Float.MAX_VALUE;
/* 27 */     return new Properties(this, f, g);
/*    */   }
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 31 */     if (properties.min != -3.4028235E38F) {
/* 32 */       jsonObject.addProperty("min", Float.valueOf(properties.min));
/*    */     }
/*    */     
/* 35 */     if (properties.max != Float.MAX_VALUE) {
/* 36 */       jsonObject.addProperty("max", Float.valueOf(properties.max));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<FloatArgumentType>
/*    */   {
/*    */     final float min;
/*    */     
/*    */     final float max;
/*    */     
/*    */     Properties(FloatArgumentSerializer floatArgumentSerializer, float min, float max) {
/* 49 */       this.min = min;
/* 50 */       this.max = max;
/*    */     }
/*    */     
/*    */     public FloatArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */       return FloatArgumentType.floatArg(this.min, this.max);
/*    */     }
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<FloatArgumentType, ?> getSerializer() {
/* 59 */       return this.field_37984; } } public Properties getArgumentTypeProperties(FloatArgumentType floatArgumentType) { return new Properties(this, floatArgumentType.getMinimum(), floatArgumentType.getMaximum()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\FloatArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */