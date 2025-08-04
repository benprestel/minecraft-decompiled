/*    */ package net.minecraft.nbt;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.packrat.PackratParser;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StringNbtReader<T>
/*    */ {
/*    */   public static final SimpleCommandExceptionType TRAILING = new SimpleCommandExceptionType((Message)Text.translatable("argument.nbt.trailing"));
/*    */   public static final SimpleCommandExceptionType EXPECTED_COMPOUND = new SimpleCommandExceptionType((Message)Text.translatable("argument.nbt.expected.compound"));
/*    */   public static final char COMMA = ',';
/*    */   public static final char COLON = ':';
/*    */   private static final StringNbtReader<NbtElement> DEFAULT_READER = fromOps(NbtOps.INSTANCE);
/*    */   public static final Codec<NbtCompound> STRINGIFIED_CODEC;
/*    */   public static final Codec<NbtCompound> NBT_COMPOUND_CODEC = Codec.withAlternative(STRINGIFIED_CODEC, NbtCompound.CODEC);
/*    */   private final DynamicOps<T> ops;
/*    */   private final PackratParser<T> parser;
/*    */   
/*    */   private StringNbtReader(DynamicOps<T> ops, PackratParser<T> parser) {
/* 44 */     this.ops = ops;
/* 45 */     this.parser = parser;
/*    */   }
/*    */   
/*    */   public DynamicOps<T> getOps() {
/* 49 */     return this.ops;
/*    */   }
/*    */   
/*    */   public static <T> StringNbtReader<T> fromOps(DynamicOps<T> ops) {
/* 53 */     return new StringNbtReader<>(ops, SnbtParsing.createParser(ops));
/*    */   }
/*    */   
/*    */   private static NbtCompound expectCompound(StringReader reader, NbtElement nbtElement) throws CommandSyntaxException {
/* 57 */     if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 58 */       return nbtCompound; }
/*    */     
/* 60 */     throw EXPECTED_COMPOUND.createWithContext(reader);
/*    */   }
/*    */ 
/*    */   
/*    */   public static NbtCompound readCompound(String snbt) throws CommandSyntaxException {
/* 65 */     StringReader stringReader = new StringReader(snbt);
/* 66 */     return expectCompound(stringReader, DEFAULT_READER.read(stringReader));
/*    */   }
/*    */   
/*    */   public T read(String snbt) throws CommandSyntaxException {
/* 70 */     return read(new StringReader(snbt));
/*    */   }
/*    */   
/*    */   public T read(StringReader reader) throws CommandSyntaxException {
/* 74 */     T object = (T)this.parser.parse(reader);
/* 75 */     reader.skipWhitespace();
/* 76 */     if (reader.canRead()) {
/* 77 */       throw TRAILING.createWithContext(reader);
/*    */     }
/* 79 */     return object;
/*    */   }
/*    */ 
/*    */   
/*    */   public T readAsArgument(StringReader reader) throws CommandSyntaxException {
/* 84 */     return (T)this.parser.parse(reader);
/*    */   }
/*    */   
/*    */   public static NbtCompound readCompoundAsArgument(StringReader reader) throws CommandSyntaxException {
/* 88 */     NbtElement nbtElement = DEFAULT_READER.readAsArgument(reader);
/* 89 */     return expectCompound(reader, nbtElement);
/*    */   }
/*    */   
/*    */   static {
/*    */     STRINGIFIED_CODEC = Codec.STRING.comapFlatMap(snbt -> {
/*    */           try {
/*    */             NbtElement nbtElement = DEFAULT_READER.read(snbt);
/*    */             if (nbtElement instanceof NbtCompound) {
/*    */               NbtCompound nbtCompound = (NbtCompound)nbtElement;
/*    */               return (Function)DataResult.success(nbtCompound, Lifecycle.stable());
/*    */             } 
/*    */             return (Function)DataResult.error(());
/*    */           } catch (CommandSyntaxException commandSyntaxException) {
/*    */             Objects.requireNonNull(commandSyntaxException);
/*    */             return (Function)DataResult.error(commandSyntaxException::getMessage);
/*    */           } 
/*    */         }NbtCompound::toString);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\nbt\StringNbtReader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */