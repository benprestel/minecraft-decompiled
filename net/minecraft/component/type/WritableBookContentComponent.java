/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.RawFilteredPair;
/*    */ 
/*    */ public final class WritableBookContentComponent
/*    */   extends Record implements BookContent<String, WritableBookContentComponent> {
/*    */   private final List<RawFilteredPair<String>> pages;
/*    */   public static final int MAX_PAGE_LENGTH = 1024;
/* 19 */   public static final WritableBookContentComponent DEFAULT = new WritableBookContentComponent(List.of()); public static final int MAX_PAGE_COUNT = 100; private static final Codec<RawFilteredPair<String>> PAGE_CODEC = RawFilteredPair.createCodec(Codec.string(0, 1024)); public static final Codec<List<RawFilteredPair<String>>> PAGES_CODEC = PAGE_CODEC.sizeLimitedListOf(100); public static final Codec<WritableBookContentComponent> CODEC; public static final PacketCodec<ByteBuf, WritableBookContentComponent> PACKET_CODEC = RawFilteredPair.createPacketCodec(PacketCodecs.string(1024)).collect(PacketCodecs.toList(100)).xmap(WritableBookContentComponent::new, WritableBookContentComponent::pages); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PAGES_CODEC.optionalFieldOf("pages", List.of()).forGetter(WritableBookContentComponent::pages)).apply((Applicative)instance, WritableBookContentComponent::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public WritableBookContentComponent(List<RawFilteredPair<String>> pages) {
/* 27 */     if (pages.size() > 100) {
/* 28 */       throw new IllegalArgumentException("Got " + pages.size() + " pages, but maximum is 100");
/*    */     }
/* 30 */     this.pages = pages;
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<String> stream(boolean shouldFilter) {
/* 35 */     return this.pages.stream().map(page -> (String)page.get(bl));
/*    */   }
/*    */   
/*    */   public WritableBookContentComponent withPages(List<RawFilteredPair<String>> list) {
/* 39 */     return new WritableBookContentComponent(list);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/WritableBookContentComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/WritableBookContentComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/WritableBookContentComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/WritableBookContentComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/WritableBookContentComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/WritableBookContentComponent;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<RawFilteredPair<String>> pages() {
/*    */     return this.pages;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\WritableBookContentComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */