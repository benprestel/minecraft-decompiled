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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   implements ArgumentSerializer<ScoreHolderArgumentType, ScoreHolderArgumentType.Serializer.Properties>
/*     */ {
/*     */   private static final byte MULTIPLE_FLAG = 1;
/*     */   
/*     */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 194 */     int i = 0;
/* 195 */     if (properties.multiple) {
/* 196 */       i |= 0x1;
/*     */     }
/*     */     
/* 199 */     packetByteBuf.writeByte(i);
/*     */   }
/*     */   
/*     */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 203 */     byte b = packetByteBuf.readByte();
/* 204 */     boolean bl = ((b & 0x1) != 0);
/* 205 */     return new Properties(this, bl);
/*     */   }
/*     */   
/*     */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 209 */     jsonObject.addProperty("amount", properties.multiple ? "multiple" : "single");
/*     */   }
/*     */ 
/*     */   
/*     */   public final class Properties
/*     */     implements ArgumentSerializer.ArgumentTypeProperties<ScoreHolderArgumentType>
/*     */   {
/*     */     final boolean multiple;
/*     */ 
/*     */     
/*     */     Properties(ScoreHolderArgumentType.Serializer serializer, boolean multiple) {
/* 220 */       this.multiple = multiple;
/*     */     }
/*     */     
/*     */     public ScoreHolderArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 224 */       return new ScoreHolderArgumentType(this.multiple);
/*     */     }
/*     */ 
/*     */     
/*     */     public ArgumentSerializer<ScoreHolderArgumentType, ?> getSerializer() {
/* 229 */       return this.field_37931; } } public Properties getArgumentTypeProperties(ScoreHolderArgumentType scoreHolderArgumentType) { return new Properties(this, scoreHolderArgumentType.multiple); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ScoreHolderArgumentType$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */