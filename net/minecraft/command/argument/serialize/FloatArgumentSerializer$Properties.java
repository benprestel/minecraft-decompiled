/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.FloatArgumentType;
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
/*    */   implements ArgumentSerializer.ArgumentTypeProperties<FloatArgumentType>
/*    */ {
/*    */   final float min;
/*    */   final float max;
/*    */   
/*    */   Properties(FloatArgumentSerializer floatArgumentSerializer, float min, float max) {
/* 49 */     this.min = min;
/* 50 */     this.max = max;
/*    */   }
/*    */   
/*    */   public FloatArgumentType createType(CommandRegistryAccess commandRegistryAccess) {
/* 54 */     return FloatArgumentType.floatArg(this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public ArgumentSerializer<FloatArgumentType, ?> getSerializer() {
/* 59 */     return this.field_37984;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\FloatArgumentSerializer$Properties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */