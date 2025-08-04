/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BeehiveBlockEntity;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public final class BeesComponent
/*    */   extends Record
/*    */   implements TooltipAppender
/*    */ {
/*    */   private final List<BeehiveBlockEntity.BeeData> bees;
/*    */   public static final Codec<BeesComponent> CODEC = BeehiveBlockEntity.BeeData.LIST_CODEC.xmap(BeesComponent::new, BeesComponent::bees);
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 26 */     textConsumer.accept(Text.translatable("container.beehive.bees", new Object[] { Integer.valueOf(this.bees.size()), Integer.valueOf(3) }).formatted(Formatting.GRAY));
/*    */   }
/*    */   
/*    */   public static final PacketCodec<ByteBuf, BeesComponent> PACKET_CODEC = BeehiveBlockEntity.BeeData.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(BeesComponent::new, BeesComponent::bees);
/*    */   public static final BeesComponent DEFAULT = new BeesComponent(List.of());
/*    */   
/*    */   public BeesComponent(List<BeehiveBlockEntity.BeeData> list) {
/*    */     this.bees = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/BeesComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BeesComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/BeesComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/BeesComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/BeesComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/BeesComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<BeehiveBlockEntity.BeeData> bees() {
/*    */     return this.bees;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BeesComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */