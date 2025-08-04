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
/*     */ public class Serializer<T>
/*     */   implements ArgumentSerializer<RegistrySelectorArgumentType<T>, RegistrySelectorArgumentType.Serializer<T>.Properties>
/*     */ {
/*     */   public void writePacket(Properties properties, PacketByteBuf packetByteBuf) {
/*  97 */     packetByteBuf.writeRegistryKey(properties.registryRef);
/*     */   }
/*     */   
/*     */   public Properties fromPacket(PacketByteBuf packetByteBuf) {
/* 101 */     return new Properties(this, packetByteBuf.readRegistryRefKey());
/*     */   }
/*     */   
/*     */   public void writeJson(Properties properties, JsonObject jsonObject) {
/* 105 */     jsonObject.addProperty("registry", properties.registryRef.getValue().toString());
/*     */   }
/*     */ 
/*     */   
/*     */   public final class Properties
/*     */     implements ArgumentSerializer.ArgumentTypeProperties<RegistrySelectorArgumentType<T>>
/*     */   {
/*     */     final RegistryKey<? extends Registry<T>> registryRef;
/*     */ 
/*     */     
/*     */     Properties(RegistrySelectorArgumentType.Serializer serializer, RegistryKey<? extends Registry<T>> registryRef) {
/* 116 */       this.registryRef = registryRef;
/*     */     }
/*     */     
/*     */     public RegistrySelectorArgumentType<T> createType(CommandRegistryAccess commandRegistryAccess) {
/* 120 */       return new RegistrySelectorArgumentType<>(commandRegistryAccess, this.registryRef);
/*     */     }
/*     */ 
/*     */     
/*     */     public ArgumentSerializer<RegistrySelectorArgumentType<T>, ?> getSerializer() {
/* 125 */       return this.field_56064; } } public Properties getArgumentTypeProperties(RegistrySelectorArgumentType<T> registrySelectorArgumentType) { return new Properties(this, registrySelectorArgumentType.registryRef); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RegistrySelectorArgumentType$Serializer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */