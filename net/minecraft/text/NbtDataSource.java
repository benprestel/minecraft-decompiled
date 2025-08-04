/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public interface NbtDataSource {
/*    */   public static final MapCodec<NbtDataSource> CODEC = TextCodecs.dispatchingCodec(new Type[] { EntityNbtDataSource.TYPE, BlockNbtDataSource.TYPE, StorageNbtDataSource.TYPE }, Type::codec, NbtDataSource::getType, "source");
/*    */   
/*    */   Stream<NbtCompound> get(ServerCommandSource paramServerCommandSource) throws CommandSyntaxException;
/*    */   
/*    */   Type<?> getType();
/*    */   
/*    */   public static final class Type<T extends NbtDataSource>
/*    */     extends Record implements StringIdentifiable {
/*    */     private final MapCodec<T> codec;
/*    */     private final String id;
/*    */     
/*    */     public Type(MapCodec<T> mapCodec, String string) {
/*    */       this.codec = mapCodec;
/*    */       this.id = string;
/*    */     }
/*    */     
/*    */     public String asString() {
/* 28 */       return this.id;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/text/NbtDataSource$Type;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/text/NbtDataSource$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/text/NbtDataSource$Type<TT;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/NbtDataSource$Type;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/text/NbtDataSource$Type;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/text/NbtDataSource$Type<TT;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/NbtDataSource$Type;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/text/NbtDataSource$Type;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/text/NbtDataSource$Type<TT;>;
/*    */     }
/*    */     
/*    */     public MapCodec<T> codec() {
/*    */       return this.codec;
/*    */     }
/*    */     
/*    */     public String id() {
/*    */       return this.id;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\NbtDataSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */