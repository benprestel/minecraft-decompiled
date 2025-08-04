/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class StringArgumentSerializer implements ArgumentSerializer<StringArgumentType, StringArgumentSerializer.Properties> {
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 11 */     packetByteBuf.writeEnumConstant((Enum)properties.type);
/*    */   }
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 15 */     StringArgumentType.StringType stringType = (StringArgumentType.StringType)packetByteBuf.readEnumConstant(StringArgumentType.StringType.class);
/* 16 */     return new Properties(this, stringType);
/*    */   }
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 20 */     switch (null.field_10952[properties.type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  jsonObject.addProperty("type", 
/*    */ 
/*    */         
/* 23 */         "greedy");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<StringArgumentType>
/*    */   {
/*    */     final StringArgumentType.StringType type;
/*    */ 
/*    */     
/*    */     public Properties(StringArgumentSerializer stringArgumentSerializer, StringArgumentType.StringType type) {
/* 35 */       this.type = type;
/*    */     }
/*    */     
/*    */     public StringArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 39 */       switch (StringArgumentSerializer.null.field_10952[this.type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*    */ 
/*    */         
/* 42 */         StringArgumentType.greedyString();
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<StringArgumentType, ?> getSerializer() {
/* 48 */       return this.field_37993; } } public Properties getArgumentTypeProperties(StringArgumentType stringArgumentType) { return new Properties(this, stringArgumentType.getType()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\StringArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */