/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Objects;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.item.FuelRegistry;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.util.context.ContextParameterMap;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AnyFuelSlotDisplay
/*    */   implements SlotDisplay
/*    */ {
/*    */   public static final AnyFuelSlotDisplay INSTANCE = new AnyFuelSlotDisplay();
/*    */   public static final MapCodec<AnyFuelSlotDisplay> CODEC = MapCodec.unit(INSTANCE);
/*    */   public static final PacketCodec<RegistryByteBuf, AnyFuelSlotDisplay> PACKET_CODEC = PacketCodec.unit(INSTANCE);
/*    */   public static final SlotDisplay.Serializer<AnyFuelSlotDisplay> SERIALIZER = new SlotDisplay.Serializer<>(CODEC, PACKET_CODEC);
/*    */   
/*    */   public SlotDisplay.Serializer<AnyFuelSlotDisplay> serializer() {
/* 58 */     return SERIALIZER;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 62 */     return "<any fuel>";
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> Stream<T> appendStacks(ContextParameterMap parameters, DisplayedItemFactory<T> factory) {
/* 67 */     if (factory instanceof DisplayedItemFactory.FromStack) { DisplayedItemFactory.FromStack<T> fromStack = (DisplayedItemFactory.FromStack<T>)factory;
/* 68 */       FuelRegistry fuelRegistry = (FuelRegistry)parameters.getNullable(SlotDisplayContexts.FUEL_REGISTRY);
/* 69 */       if (fuelRegistry != null) {
/* 70 */         Objects.requireNonNull(fromStack); return fuelRegistry.getFuelItems().stream().map(fromStack::toDisplayed);
/*    */       }  }
/*    */ 
/*    */     
/* 74 */     return Stream.empty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplay$AnyFuelSlotDisplay.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */