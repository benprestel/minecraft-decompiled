/*    */ package net.minecraft.entity.boss;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Collection;
/*    */ import java.util.Map;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class BossBarManager
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   @Nullable
/*    */   public CommandBossBar get(Identifier id) {
/* 25 */     return this.commandBossBars.get(id);
/*    */   }
/*    */   private static final Codec<Map<Identifier, CommandBossBar.Serialized>> CODEC = (Codec<Map<Identifier, CommandBossBar.Serialized>>)Codec.unboundedMap(Identifier.CODEC, CommandBossBar.Serialized.CODEC); private final Map<Identifier, CommandBossBar> commandBossBars = Maps.newHashMap();
/*    */   public CommandBossBar add(Identifier id, Text displayName) {
/* 29 */     CommandBossBar commandBossBar = new CommandBossBar(id, displayName);
/* 30 */     this.commandBossBars.put(id, commandBossBar);
/* 31 */     return commandBossBar;
/*    */   }
/*    */   
/*    */   public void remove(CommandBossBar bossBar) {
/* 35 */     this.commandBossBars.remove(bossBar.getId());
/*    */   }
/*    */   
/*    */   public Collection<Identifier> getIds() {
/* 39 */     return this.commandBossBars.keySet();
/*    */   }
/*    */   
/*    */   public Collection<CommandBossBar> getAll() {
/* 43 */     return this.commandBossBars.values();
/*    */   }
/*    */   
/*    */   public NbtCompound toNbt(RegistryWrapper.WrapperLookup registries) {
/* 47 */     Map<Identifier, CommandBossBar.Serialized> map = Util.transformMapValues(this.commandBossBars, CommandBossBar::toSerialized);
/* 48 */     return (NbtCompound)CODEC.encodeStart((DynamicOps)registries.getOps((DynamicOps)NbtOps.INSTANCE), map).getOrThrow();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
/* 54 */     Map<Identifier, CommandBossBar.Serialized> map = CODEC.parse((DynamicOps)registries.getOps((DynamicOps)NbtOps.INSTANCE), nbt).resultOrPartial(error -> LOGGER.error("Failed to parse boss bar events: {}", error)).orElse(Map.of());
/* 55 */     map.forEach((id, serialized) -> this.commandBossBars.put(id, CommandBossBar.fromSerialized(id, serialized)));
/*    */   }
/*    */   
/*    */   public void onPlayerConnect(ServerPlayerEntity player) {
/* 59 */     for (CommandBossBar commandBossBar : this.commandBossBars.values()) {
/* 60 */       commandBossBar.onPlayerConnect(player);
/*    */     }
/*    */   }
/*    */   
/*    */   public void onPlayerDisconnect(ServerPlayerEntity player) {
/* 65 */     for (CommandBossBar commandBossBar : this.commandBossBars.values())
/* 66 */       commandBossBar.onPlayerDisconnect(player); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\BossBarManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */