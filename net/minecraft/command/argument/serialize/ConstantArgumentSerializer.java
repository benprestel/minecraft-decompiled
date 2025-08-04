/*    */ package net.minecraft.command.argument.serialize;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ 
/*    */ public class ConstantArgumentSerializer<A extends ArgumentType<?>> implements ArgumentSerializer<A, ConstantArgumentSerializer<A>.Properties> {
/*    */   private final Properties properties;
/*    */   
/*    */   private ConstantArgumentSerializer(Function<CommandRegistryAccess, A> typeSupplier) {
/* 14 */     this.properties = new Properties(this, typeSupplier);
/*    */   }
/*    */   
/*    */   public static <T extends ArgumentType<?>> ConstantArgumentSerializer<T> of(Supplier<T> typeSupplier) {
/* 18 */     return new ConstantArgumentSerializer<>(commandRegistryAccess -> (ArgumentType)supplier.get());
/*    */   }
/*    */   
/*    */   public static <T extends ArgumentType<?>> ConstantArgumentSerializer<T> of(Function<CommandRegistryAccess, T> typeSupplier) {
/* 22 */     return new ConstantArgumentSerializer<>(typeSupplier);
/*    */   }
/*    */ 
/*    */   
/*    */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {}
/*    */ 
/*    */   
/*    */   public void writeJson(Properties properties, JsonObject jsonObject) {}
/*    */   
/*    */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 32 */     return this.properties;
/*    */   }
/*    */ 
/*    */   
/*    */   public final class Properties
/*    */     implements ArgumentSerializer.ArgumentTypeProperties<A>
/*    */   {
/*    */     private final Function<CommandRegistryAccess, A> typeSupplier;
/*    */ 
/*    */     
/*    */     public Properties(ConstantArgumentSerializer constantArgumentSerializer, Function<CommandRegistryAccess, A> typeSupplier) {
/* 43 */       this.typeSupplier = typeSupplier;
/*    */     }
/*    */ 
/*    */     
/*    */     public A createType(CommandRegistryAccess commandRegistryAccess) {
/* 48 */       return this.typeSupplier.apply(commandRegistryAccess);
/*    */     }
/*    */ 
/*    */     
/*    */     public ArgumentSerializer<A, ?> getSerializer() {
/* 53 */       return this.field_37979; } } public Properties getArgumentTypeProperties(A argumentType) { return this.properties; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\serialize\ConstantArgumentSerializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */