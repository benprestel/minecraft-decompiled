/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.DoubleArgumentType;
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
/*    */   implements ArgumentSerializer.ArgumentTypeProperties<DoubleArgumentType>
/*    */ {
/*    */   final double min;
/*    */   final double max;
/*    */   
/*    */   Properties(DoubleArgumentSerializer doubleArgumentSerializer, double min, double max) {
/* 49 */     this.min = min;
/* 50 */     this.max = max;
/*    */   }
/*    */   
/*    */   public DoubleArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */     return DoubleArgumentType.doubleArg(this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public ArgumentSerializer<DoubleArgumentType, ?> getSerializer() {
/* 59 */     return this.field_37981;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\DoubleArgumentSerializer$Properties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */