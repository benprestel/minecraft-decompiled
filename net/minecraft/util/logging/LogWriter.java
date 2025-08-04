/*    */ package net.minecraft.util.logging;
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.io.Closeable;
/*    */ import java.io.IOException;
/*    */ import java.io.Writer;
/*    */ import java.nio.channels.Channels;
/*    */ import java.nio.channels.FileChannel;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.nio.file.OpenOption;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.StandardOpenOption;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import java.util.function.Function;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class LogWriter<T> implements Closeable {
/*    */   private static final Gson GSON = new Gson();
/*    */   private final Codec<T> codec;
/*    */   
/*    */   public LogWriter(Codec<T> codec, FileChannel channel) {
/* 25 */     this.refCount = new AtomicInteger(1); this.codec = codec;
/* 26 */     this.channel = channel;
/*    */   }
/*    */   final FileChannel channel; private final AtomicInteger refCount;
/*    */   public static <T> LogWriter<T> create(Codec<T> codec, Path path) throws IOException {
/* 30 */     FileChannel fileChannel = FileChannel.open(path, new OpenOption[] { StandardOpenOption.WRITE, StandardOpenOption.READ, StandardOpenOption.CREATE });
/* 31 */     return new LogWriter<>(codec, fileChannel);
/*    */   }
/*    */   
/*    */   public void write(T object) throws IOException {
/* 35 */     JsonElement jsonElement = (JsonElement)this.codec.encodeStart((DynamicOps)JsonOps.INSTANCE, object).getOrThrow(IOException::new);
/* 36 */     this.channel.position(this.channel.size());
/* 37 */     Writer writer = Channels.newWriter(this.channel, StandardCharsets.UTF_8);
/* 38 */     GSON.toJson(jsonElement, GSON.newJsonWriter(writer));
/* 39 */     writer.write(10);
/* 40 */     writer.flush();
/*    */   }
/*    */   
/*    */   public LogReader<T> getReader() throws IOException {
/* 44 */     if (this.refCount.get() <= 0) {
/* 45 */       throw new IOException("Event log has already been closed");
/*    */     }
/* 47 */     this.refCount.incrementAndGet();
/* 48 */     LogReader<T> logReader = LogReader.create(this.codec, Channels.newReader(this.channel, StandardCharsets.UTF_8));
/* 49 */     return new LogReader<T>(this, logReader)
/*    */       {
/*    */         private volatile long pos;
/*    */         
/*    */         @Nullable
/*    */         public T read() throws IOException
/*    */         {
/*    */           try {
/* 57 */             this.field_41300.channel.position(this.pos);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 63 */             return (T)this.field_41299.read();
/*    */           } finally {
/*    */             this.pos = this.field_41300.channel.position();
/*    */           }  } public void close() throws IOException {
/* 67 */           this.field_41300.closeIfNotReferenced();
/*    */         }
/*    */       };
/*    */   }
/*    */ 
/*    */   
/*    */   public void close() throws IOException {
/* 74 */     closeIfNotReferenced();
/*    */   }
/*    */   
/*    */   void closeIfNotReferenced() throws IOException {
/* 78 */     if (this.refCount.decrementAndGet() <= 0)
/* 79 */       this.channel.close(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\LogWriter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */