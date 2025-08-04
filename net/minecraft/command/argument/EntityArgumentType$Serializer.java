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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   implements ArgumentSerializer<EntityArgumentType, EntityArgumentType.Serializer.Properties>
/*     */ {
/*     */   private static final byte SINGLE_FLAG = 1;
/*     */   private static final byte PLAYERS_ONLY_FLAG = 2;
/*     */   
/*     */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 161 */     int i = 0;
/* 162 */     if (properties.single) {
/* 163 */       i |= 0x1;
/*     */     }
/*     */     
/* 166 */     if (properties.playersOnly) {
/* 167 */       i |= 0x2;
/*     */     }
/*     */     
/* 170 */     packetByteBuf.writeByte(i);
/*     */   }
/*     */   
/*     */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 174 */     byte b = packetByteBuf.readByte();
/* 175 */     return new Properties(this, ((b & 0x1) != 0), ((b & 0x2) != 0));
/*     */   }
/*     */   
/*     */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 179 */     jsonObject.addProperty("amount", properties.single ? "single" : "multiple");
/* 180 */     jsonObject.addProperty("type", properties.playersOnly ? "players" : "entities");
/*     */   }
/*     */ 
/*     */   
/*     */   public final class Properties
/*     */     implements ArgumentSerializer.ArgumentTypeProperties<EntityArgumentType>
/*     */   {
/*     */     final boolean single;
/*     */     
/*     */     final boolean playersOnly;
/*     */     
/*     */     Properties(EntityArgumentType.Serializer serializer, boolean single, boolean playersOnly) {
/* 192 */       this.single = single;
/* 193 */       this.playersOnly = playersOnly;
/*     */     }
/*     */     
/*     */     public EntityArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 197 */       return new EntityArgumentType(this.single, this.playersOnly);
/*     */     }
/*     */ 
/*     */     
/*     */     public ArgumentSerializer<EntityArgumentType, ?> getSerializer() {
/* 202 */       return this.field_37852; } } public Properties getArgumentTypeProperties(EntityArgumentType entityArgumentType) { return new Properties(this, entityArgumentType.singleTarget, entityArgumentType.playersOnly); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\EntityArgumentType$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */