/*    */ package net.minecraft.dialog.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ import net.minecraft.dialog.action.DialogAction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public interface Dialog
/*    */ {
/* 22 */   public static final Codec<Integer> WIDTH_CODEC = Codecs.rangedInt(1, 1024); public static final Codec<Dialog> CODEC; public static final Codec<RegistryEntry<Dialog>> ENTRY_CODEC = (Codec<RegistryEntry<Dialog>>)RegistryElementCodec.of(RegistryKeys.DIALOG, CODEC); public static final Codec<RegistryEntryList<Dialog>> ENTRY_LIST_CODEC = RegistryCodecs.entryList(RegistryKeys.DIALOG, CODEC); public static final PacketCodec<RegistryByteBuf, RegistryEntry<Dialog>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.DIALOG, PacketCodecs.unlimitedRegistryCodec(CODEC)); public static final PacketCodec<ByteBuf, Dialog> PACKET_CODEC = PacketCodecs.unlimitedCodec(CODEC); static { CODEC = Registries.DIALOG_TYPE.getCodec().dispatch(Dialog::getCodec, mapCodec -> mapCodec); }
/*    */ 
/*    */   
/*    */   DialogCommonData common();
/*    */   
/*    */   MapCodec<? extends Dialog> getCodec();
/*    */   
/*    */   Optional<DialogAction> getCancelAction();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\Dialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */