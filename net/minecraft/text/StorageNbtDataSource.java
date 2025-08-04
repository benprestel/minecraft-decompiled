/*    */ package net.minecraft.text;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class StorageNbtDataSource extends Record implements NbtDataSource {
/*    */   private final Identifier id;
/* 12 */   public static final NbtDataSource.Type<StorageNbtDataSource> TYPE = new NbtDataSource.Type<>(CODEC, "storage"); public static final MapCodec<StorageNbtDataSource> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("storage").forGetter(StorageNbtDataSource::id)).apply((Applicative)instance, StorageNbtDataSource::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Stream<NbtCompound> get(ServerCommandSource source) {
/* 18 */     NbtCompound nbtCompound = source.getServer().getDataCommandStorage().get(this.id);
/* 19 */     return Stream.of(nbtCompound);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtDataSource.Type<?> getType() {
/* 24 */     return TYPE;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 28 */     return "storage=" + String.valueOf(this.id);
/*    */   }
/*    */   
/*    */   public StorageNbtDataSource(Identifier identifier) {
/*    */     this.id = identifier;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/StorageNbtDataSource;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/StorageNbtDataSource;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/StorageNbtDataSource;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/text/StorageNbtDataSource;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\StorageNbtDataSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */