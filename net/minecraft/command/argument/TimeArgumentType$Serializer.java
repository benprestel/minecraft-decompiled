/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Serializer
/*     */   implements ArgumentSerializer<TimeArgumentType, TimeArgumentType.Serializer.Properties>
/*     */ {
/*     */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/*  87 */     packetByteBuf.writeInt(properties.minimum);
/*     */   }
/*     */   
/*     */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/*  91 */     int i = packetByteBuf.readInt();
/*  92 */     return new Properties(this, i);
/*     */   }
/*     */   
/*     */   public void writeJson(Properties properties, JsonObject jsonObject) {
/*  96 */     jsonObject.addProperty("min", Integer.valueOf(properties.minimum));
/*     */   }
/*     */ 
/*     */   
/*     */   public final class Properties
/*     */     implements ArgumentSerializer.ArgumentTypeProperties<TimeArgumentType>
/*     */   {
/*     */     final int minimum;
/*     */ 
/*     */     
/*     */     Properties(TimeArgumentType.Serializer serializer, int minimum) {
/* 107 */       this.minimum = minimum;
/*     */     }
/*     */     
/*     */     public TimeArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 111 */       return TimeArgumentType.time(this.minimum);
/*     */     }
/*     */ 
/*     */     
/*     */     public ArgumentSerializer<TimeArgumentType, ?> getSerializer() {
/* 116 */       return this.field_41859; } } public Properties getArgumentTypeProperties(TimeArgumentType timeArgumentType) { return new Properties(this, timeArgumentType.minimum); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\TimeArgumentType$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */