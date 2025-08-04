/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Map;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.block.BeehiveBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.Util;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class BlockStateComponent
/*    */   extends Record
/*    */   implements TooltipAppender {
/*    */   private final Map<String, String> properties;
/*    */   public static final BlockStateComponent DEFAULT = new BlockStateComponent(Map.of());
/*    */   public static final Codec<BlockStateComponent> CODEC = Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).xmap(BlockStateComponent::new, BlockStateComponent::properties);
/*    */   private static final PacketCodec<ByteBuf, Map<String, String>> MAP_PACKET_CODEC = PacketCodecs.map(it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap::new, PacketCodecs.STRING, PacketCodecs.STRING);
/*    */   public static final PacketCodec<ByteBuf, BlockStateComponent> PACKET_CODEC = MAP_PACKET_CODEC.xmap(BlockStateComponent::new, BlockStateComponent::properties);
/*    */   
/*    */   public <T extends Comparable<T>> BlockStateComponent with(Property<T> property, T value) {
/* 35 */     return new BlockStateComponent(Util.mapWith(this.properties, property.getName(), property.name((Comparable)value)));
/*    */   }
/*    */   
/*    */   public <T extends Comparable<T>> BlockStateComponent with(Property<T> property, BlockState fromState) {
/* 39 */     return with(property, (T)fromState.get(property));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public <T extends Comparable<T>> T getValue(Property<T> property) {
/* 44 */     String string = this.properties.get(property.getName());
/* 45 */     return (T)((string == null) ? null : property.parse(string).orElse(null));
/*    */   }
/*    */   
/*    */   public BlockState applyToState(BlockState state) {
/* 49 */     StateManager<Block, BlockState> stateManager = state.getBlock().getStateManager();
/*    */     
/* 51 */     for (Map.Entry<String, String> entry : this.properties.entrySet()) {
/* 52 */       Property<?> property = stateManager.getProperty(entry.getKey());
/* 53 */       if (property != null) {
/* 54 */         state = applyToState(state, property, entry.getValue());
/*    */       }
/*    */     } 
/*    */     
/* 58 */     return state;
/*    */   }
/*    */   
/*    */   private static <T extends Comparable<T>> BlockState applyToState(BlockState state, Property<T> property, String value) {
/* 62 */     return property.parse(value).map(valuex -> (BlockState)blockState.with(property, valuex)).orElse(state);
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 66 */     return this.properties.isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 71 */     Integer integer = getValue((Property<Integer>)BeehiveBlock.HONEY_LEVEL);
/* 72 */     if (integer != null)
/* 73 */       textConsumer.accept(Text.translatable("container.beehive.honey", new Object[] { integer, Integer.valueOf(5) }).formatted(Formatting.GRAY)); 
/*    */   }
/*    */   
/*    */   public BlockStateComponent(Map<String, String> map) {
/*    */     this.properties = map;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BlockStateComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BlockStateComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BlockStateComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BlockStateComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BlockStateComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/BlockStateComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<String, String> properties() {
/*    */     return this.properties;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BlockStateComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */