/*    */ package net.minecraft.server;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.net.URI;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ public final class ServerLinks extends Record {
/*    */   private final List<Entry> entries;
/*    */   public static final ServerLinks EMPTY = new ServerLinks(List.of());
/*    */   public static final PacketCodec<ByteBuf, Either<Known, Text>> TYPE_CODEC = PacketCodecs.either(Known.CODEC, TextCodecs.PACKET_CODEC);
/*    */   public static final PacketCodec<ByteBuf, List<StringifiedEntry>> LIST_CODEC = StringifiedEntry.CODEC.collect(PacketCodecs.toList());
/*    */   
/*    */   public boolean isEmpty() {
/* 21 */     return this.entries.isEmpty();
/*    */   }
/*    */   
/*    */   public Optional<Entry> getEntryFor(Known known) {
/* 25 */     return this.entries.stream().filter(entry -> ((Boolean)entry.type.map((), ())).booleanValue()).findFirst();
/*    */   }
/*    */   
/*    */   public List<StringifiedEntry> getLinks() {
/* 29 */     return this.entries.stream().map(entry -> new StringifiedEntry(entry.type, entry.link.toString())).toList();
/*    */   }
/*    */   public ServerLinks(List<Entry> list) { this.entries = list; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerLinks;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerLinks; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerLinks;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerLinks; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerLinks;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/ServerLinks;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public List<Entry> entries() { return this.entries; } public static final class Entry extends Record
/*    */   {
/* 35 */     final Either<ServerLinks.Known, Text> type; public static Entry create(ServerLinks.Known known, URI link) { return new Entry(Either.left(known), link); } final URI link; public Entry(Either<ServerLinks.Known, Text> either, URI uRI) {
/*    */       this.type = either;
/*    */       this.link = uRI;
/*    */     } public static Entry create(Text name, URI link) {
/* 39 */       return new Entry(Either.right(name), link);
/*    */     } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerLinks$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerLinks$Entry; }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerLinks$Entry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerLinks$Entry; }
/*    */     public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerLinks$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/ServerLinks$Entry;
/*    */       //   0	8	1	object	Ljava/lang/Object; }
/* 43 */     public Text getText() { return (Text)this.type.map(ServerLinks.Known::getText, text -> text); } public Either<ServerLinks.Known, Text> type() { return this.type; } public URI link() {
/*    */       return this.link;
/*    */     }
/*    */   } public static final class StringifiedEntry extends Record { private final Either<ServerLinks.Known, Text> type; private final String link; public static final PacketCodec<ByteBuf, StringifiedEntry> CODEC = PacketCodec.tuple(ServerLinks.TYPE_CODEC, StringifiedEntry::type, PacketCodecs.STRING, StringifiedEntry::link, StringifiedEntry::new); public StringifiedEntry(Either<ServerLinks.Known, Text> either, String string) {
/*    */       this.type = either;
/*    */       this.link = string;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public Either<ServerLinks.Known, Text> type() {
/*    */       return this.type;
/*    */     } public String link() {
/*    */       return this.link;
/*    */     } }
/* 60 */   public enum Known { BUG_REPORT(0, "report_bug"), COMMUNITY_GUIDELINES(1, "community_guidelines"), SUPPORT(2, "support"), STATUS(3, "status"), FEEDBACK(4, "feedback"), COMMUNITY(5, "community"), WEBSITE(6, "website"), FORUMS(7, "forums"), NEWS(8, "news"), ANNOUNCEMENTS(9, "announcements"); private static final IntFunction<Known> FROM_ID; public static final PacketCodec<ByteBuf, Known> CODEC; private final int id; private final String name; static { FROM_ID = ValueLists.createIndexToValueFunction(known -> known.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */       
/* 62 */       CODEC = PacketCodecs.indexed(FROM_ID, known -> known.id); }
/*    */ 
/*    */ 
/*    */     
/*    */     Known(int id, String name) {
/* 67 */       this.id = id;
/* 68 */       this.name = name;
/*    */     }
/*    */     
/*    */     private Text getText() {
/* 72 */       return (Text)Text.translatable("known_server_link." + this.name);
/*    */     }
/*    */     
/*    */     public ServerLinks.Entry createEntry(URI link) {
/* 76 */       return ServerLinks.Entry.create(this, link);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerLinks.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */