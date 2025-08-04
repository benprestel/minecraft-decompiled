/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import java.util.function.Function;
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
/*    */ public final class Properties
/*    */   implements ArgumentSerializer.ArgumentTypeProperties<A>
/*    */ {
/*    */   private final Function<CommandRegistryAccess, A> typeSupplier;
/*    */   
/*    */   public Properties(ConstantArgumentSerializer constantArgumentSerializer, Function<CommandRegistryAccess, A> typeSupplier) {
/* 43 */     this.typeSupplier = typeSupplier;
/*    */   }
/*    */ 
/*    */   
/*    */   public A createType(CommandRegistryAccess commandRegistryAccess) {
/* 48 */     return this.typeSupplier.apply(commandRegistryAccess);
/*    */   }
/*    */ 
/*    */   
/*    */   public ArgumentSerializer<A, ?> getSerializer() {
/* 53 */     return this.field_37979;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\ConstantArgumentSerializer$Properties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */