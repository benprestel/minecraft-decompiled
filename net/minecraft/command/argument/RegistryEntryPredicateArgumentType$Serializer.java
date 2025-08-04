/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Serializer<T>
/*     */   implements ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, RegistryEntryPredicateArgumentType.Serializer<T>.Properties>
/*     */ {
/*     */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/* 136 */     packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */   }
/*     */   
/*     */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 140 */     return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */   }
/*     */   
/*     */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 144 */     jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final class Properties
/*     */     implements ArgumentSerializer.ArgumentTypeProperties<RegistryEntryPredicateArgumentType<T>>
/*     */   {
/*     */     final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */ 
/*     */     
/*     */     Properties(RegistryEntryPredicateArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 157 */       this.registryRef = registryRef;
/*     */     }
/*     */     
/*     */     public RegistryEntryPredicateArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 161 */       return new RegistryEntryPredicateArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */     }
/*     */ 
/*     */     
/*     */     public ArgumentSerializer<RegistryEntryPredicateArgumentType<T>, ?> getSerializer() {
/* 166 */       return this.field_40422;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Properties getArgumentTypeProperties(RegistryEntryPredicateArgumentType<T> registryEntryPredicateArgumentType) {
/* 188 */     return new Properties(this, registryEntryPredicateArgumentType.registryRef);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistryEntryPredicateArgumentType$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */