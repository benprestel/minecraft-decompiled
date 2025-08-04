/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Properties
/*    */   implements ArgumentSerializer.ArgumentTypeProperties<StringArgumentType>
/*    */ {
/*    */   final StringArgumentType.StringType type;
/*    */   
/*    */   public Properties(StringArgumentSerializer stringArgumentSerializer, StringArgumentType.StringType type) {
/* 35 */     this.type = type;
/*    */   }
/*    */   
/*    */   public StringArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 39 */     switch (StringArgumentSerializer.null.field_10952[this.type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*    */ 
/*    */       
/* 42 */       StringArgumentType.greedyString();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ArgumentSerializer<StringArgumentType, ?> getSerializer() {
/* 48 */     return this.field_37993;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\StringArgumentSerializer$Properties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */