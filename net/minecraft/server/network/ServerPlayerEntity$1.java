/*     */ package net.minecraft.server.network;
/*     */ 
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import com.google.common.cache.CacheLoader;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import com.google.common.hash.HashCode;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.component.Component;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScreenHandlerPropertyUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandlerSyncHandler;
/*     */ import net.minecraft.screen.sync.TrackedSlot;
/*     */ import net.minecraft.util.dynamic.HashCodeOps;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements ScreenHandlerSyncHandler
/*     */ {
/*     */   private final LoadingCache<Component<?>, Integer> componentHashCache = CacheBuilder.newBuilder().maximumSize(256L).build(new CacheLoader<Component<?>, Integer>(this)
/*     */       {
/*     */         private final DynamicOps<HashCode> hashOps = (DynamicOps<HashCode>)this.field_58077.field_58075.getRegistryManager().getOps((DynamicOps)HashCodeOps.INSTANCE);
/*     */         
/*     */         public Integer load(Component<?> component) {
/* 286 */           return Integer.valueOf(((HashCode)component.encode(this.hashOps).getOrThrow(error -> new IllegalArgumentException("Failed to hash " + String.valueOf(component) + ": " + error))).asInt());
/*     */         }
/*     */       });
/*     */ 
/*     */   
/*     */   public void updateState(ScreenHandler handler, List<ItemStack> stacks, ItemStack cursorStack, int[] properties) {
/* 292 */     this.field_58075.networkHandler.sendPacket((Packet<?>)new InventoryS2CPacket(handler.syncId, handler.nextRevision(), stacks, cursorStack));
/*     */     
/* 294 */     for (int i = 0; i < properties.length; i++)
/* 295 */       sendPropertyUpdate(handler, i, properties[i]); 
/*     */   }
/*     */   
/*     */   null(ServerPlayerEntity serverPlayerEntity) {}
/*     */   
/*     */   public void updateSlot(ScreenHandler handler, int slot, ItemStack stack) {
/* 301 */     this.field_58075.networkHandler.sendPacket((Packet<?>)new ScreenHandlerSlotUpdateS2CPacket(handler.syncId, handler.nextRevision(), slot, stack));
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateCursorStack(ScreenHandler handler, ItemStack stack) {
/* 306 */     this.field_58075.networkHandler.sendPacket((Packet<?>)new SetCursorItemS2CPacket(stack));
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateProperty(ScreenHandler handler, int property, int value) {
/* 311 */     sendPropertyUpdate(handler, property, value);
/*     */   }
/*     */   
/*     */   private void sendPropertyUpdate(ScreenHandler handler, int property, int value) {
/* 315 */     this.field_58075.networkHandler.sendPacket((Packet<?>)new ScreenHandlerPropertyUpdateS2CPacket(handler.syncId, property, value));
/*     */   }
/*     */ 
/*     */   
/*     */   public TrackedSlot createTrackedSlot() {
/* 320 */     Objects.requireNonNull(this.componentHashCache); return (TrackedSlot)new TrackedSlot.Impl(this.componentHashCache::getUnchecked);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayerEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */