/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.JukeboxBlock;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.JukeboxBlockEntity;
/*    */ import net.minecraft.block.jukebox.JukeboxSong;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.Texts;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public final class JukeboxPlayableComponent extends Record implements TooltipAppender {
/*    */   private final LazyRegistryEntryReference<JukeboxSong> song;
/*    */   public static final Codec<JukeboxPlayableComponent> CODEC = LazyRegistryEntryReference.createCodec(RegistryKeys.JUKEBOX_SONG, JukeboxSong.ENTRY_CODEC).xmap(JukeboxPlayableComponent::new, JukeboxPlayableComponent::song);
/*    */   public static final PacketCodec<RegistryByteBuf, JukeboxPlayableComponent> PACKET_CODEC = PacketCodec.tuple(LazyRegistryEntryReference.createPacketCodec(RegistryKeys.JUKEBOX_SONG, JukeboxSong.ENTRY_PACKET_CODEC), JukeboxPlayableComponent::song, JukeboxPlayableComponent::new);
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 44 */     RegistryWrapper.WrapperLookup wrapperLookup = context.getRegistryLookup();
/* 45 */     if (wrapperLookup != null) {
/* 46 */       this.song.resolveEntry(wrapperLookup).ifPresent(entry -> {
/*    */             MutableText mutableText = ((JukeboxSong)entry.value()).description().copy();
/*    */             Texts.setStyleIfAbsent(mutableText, Style.EMPTY.withColor(Formatting.GRAY));
/*    */             consumer.accept(mutableText);
/*    */           });
/*    */     }
/*    */   }
/*    */   
/*    */   public static ActionResult tryPlayStack(World world, BlockPos pos, ItemStack stack, PlayerEntity player) {
/* 55 */     JukeboxPlayableComponent jukeboxPlayableComponent = (JukeboxPlayableComponent)stack.get(DataComponentTypes.JUKEBOX_PLAYABLE);
/* 56 */     if (jukeboxPlayableComponent == null) {
/* 57 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*    */     }
/* 59 */     BlockState blockState = world.getBlockState(pos);
/* 60 */     if (!blockState.isOf(Blocks.JUKEBOX) || ((Boolean)blockState.get((Property)JukeboxBlock.HAS_RECORD)).booleanValue())
/*    */     {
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
/* 73 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; }  if (!world.isClient) { ItemStack itemStack = stack.splitUnlessCreative(1, (LivingEntity)player); BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof JukeboxBlockEntity) { JukeboxBlockEntity jukeboxBlockEntity = (JukeboxBlockEntity)blockEntity; jukeboxBlockEntity.setStack(itemStack); world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of((Entity)player, blockState)); }  player.incrementStat(Stats.PLAY_RECORD); }  return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */   
/*    */   public JukeboxPlayableComponent(LazyRegistryEntryReference<JukeboxSong> lazyRegistryEntryReference) {
/*    */     this.song = lazyRegistryEntryReference;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/JukeboxPlayableComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/JukeboxPlayableComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/JukeboxPlayableComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/JukeboxPlayableComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/JukeboxPlayableComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/JukeboxPlayableComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public LazyRegistryEntryReference<JukeboxSong> song() {
/*    */     return this.song;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\JukeboxPlayableComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */