/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.map.MapState;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public final class MapIdComponent extends Record implements TooltipAppender {
/*    */   private final int id;
/*    */   public static final Codec<MapIdComponent> CODEC = Codec.INT.xmap(MapIdComponent::new, MapIdComponent::id);
/*    */   
/*    */   public String asString() {
/* 23 */     return "map_" + this.id;
/*    */   } public static final PacketCodec<ByteBuf, MapIdComponent> PACKET_CODEC = PacketCodecs.VAR_INT.xmap(MapIdComponent::new, MapIdComponent::id); private static final Text LOCKED_TOOLTIP_TEXT = (Text)Text.translatable("filled_map.locked").formatted(Formatting.GRAY); public MapIdComponent(int i) {
/*    */     this.id = i;
/*    */   }
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 28 */     MapState mapState = context.getMapState(this);
/* 29 */     if (mapState == null) {
/* 30 */       textConsumer.accept(Text.translatable("filled_map.unknown").formatted(Formatting.GRAY)); return;
/*    */     } 
/* 32 */     MapPostProcessingComponent mapPostProcessingComponent = (MapPostProcessingComponent)components.get(DataComponentTypes.MAP_POST_PROCESSING);
/* 33 */     if (components.get(DataComponentTypes.CUSTOM_NAME) == null && mapPostProcessingComponent == null) {
/* 34 */       textConsumer.accept(Text.translatable("filled_map.id", new Object[] { Integer.valueOf(this.id) }).formatted(Formatting.GRAY));
/*    */     }
/*    */     
/* 37 */     if (mapState.locked || mapPostProcessingComponent == MapPostProcessingComponent.LOCK) {
/* 38 */       textConsumer.accept(LOCKED_TOOLTIP_TEXT);
/*    */     }
/*    */     
/* 41 */     if (type.isAdvanced()) {
/* 42 */       int i = (mapPostProcessingComponent == MapPostProcessingComponent.SCALE) ? 1 : 0;
/* 43 */       int j = Math.min(mapState.scale + i, 4);
/* 44 */       textConsumer.accept(Text.translatable("filled_map.scale", new Object[] { Integer.valueOf(1 << j) }).formatted(Formatting.GRAY));
/* 45 */       textConsumer.accept(Text.translatable("filled_map.level", new Object[] { Integer.valueOf(j), Integer.valueOf(4) }).formatted(Formatting.GRAY));
/*    */     } 
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/MapIdComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/MapIdComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/MapIdComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/MapIdComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/MapIdComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/MapIdComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\MapIdComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */