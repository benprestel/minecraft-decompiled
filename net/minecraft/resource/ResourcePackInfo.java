/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ import net.minecraft.text.HoverEvent;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.Texts;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public final class ResourcePackInfo
/*    */   extends Record {
/*    */   public Text getInformationText(boolean enabled, Text description) {
/* 15 */     return (Text)Texts.bracketed(this.source.decorate((Text)Text.literal(this.id))).styled(style -> style.withColor(bl ? Formatting.GREEN : Formatting.RED).withInsertion(StringArgumentType.escapeIfRequired(this.id)).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.empty().append(this.title).append("\n").append(text))));
/*    */   }
/*    */   
/*    */   private final String id;
/*    */   private final Text title;
/*    */   private final ResourcePackSource source;
/*    */   private final Optional<VersionedIdentifier> knownPackInfo;
/*    */   
/*    */   public ResourcePackInfo(String string, Text text, ResourcePackSource resourcePackSource, Optional<VersionedIdentifier> optional) {
/*    */     this.id = string;
/*    */     this.title = text;
/*    */     this.source = resourcePackSource;
/*    */     this.knownPackInfo = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/resource/ResourcePackInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/ResourcePackInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/resource/ResourcePackInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/resource/ResourcePackInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/resource/ResourcePackInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/resource/ResourcePackInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Text title() {
/*    */     return this.title;
/*    */   }
/*    */   
/*    */   public ResourcePackSource source() {
/*    */     return this.source;
/*    */   }
/*    */   
/*    */   public Optional<VersionedIdentifier> knownPackInfo() {
/*    */     return this.knownPackInfo;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */