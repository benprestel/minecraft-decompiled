/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Identifier
/*     */   implements Comparable<Identifier>
/*     */ {
/*     */   public static final Codec<Identifier> CODEC;
/*     */   public static final PacketCodec<ByteBuf, Identifier> PACKET_CODEC;
/*     */   public static final SimpleCommandExceptionType COMMAND_EXCEPTION;
/*     */   public static final char NAMESPACE_SEPARATOR = ':';
/*     */   public static final String DEFAULT_NAMESPACE = "minecraft";
/*     */   public static final String REALMS_NAMESPACE = "realms";
/*     */   private final String namespace;
/*     */   private final String path;
/*     */   
/*     */   private Identifier(String namespace, String path) {
/* 113 */     if (!field_52202 && !isNamespaceValid(namespace)) throw new AssertionError();
/*     */     
/* 115 */     if (!field_52202 && !isPathValid(path)) throw new AssertionError();
/*     */     
/* 117 */     this.namespace = namespace;
/* 118 */     this.path = path;
/*     */   }
/*     */   
/*     */   private static Identifier ofValidated(String namespace, String path) {
/* 122 */     return new Identifier(validateNamespace(namespace, path), validatePath(namespace, path));
/*     */   }
/*     */   
/*     */   public static Identifier of(String namespace, String path) {
/* 126 */     return ofValidated(namespace, path);
/*     */   }
/*     */   
/*     */   public static Identifier of(String id) {
/* 130 */     return splitOn(id, ':');
/*     */   }
/*     */   
/*     */   public static Identifier ofVanilla(String path) {
/* 134 */     return new Identifier("minecraft", validatePath("minecraft", path));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Identifier tryParse(String id) {
/* 144 */     return trySplitOn(id, ':');
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Identifier tryParse(String namespace, String path) {
/* 155 */     return (isNamespaceValid(namespace) && isPathValid(path)) ? new Identifier(namespace, path) : null;
/*     */   }
/*     */   
/*     */   public static Identifier splitOn(String id, char delimiter) {
/* 159 */     int i = id.indexOf(delimiter);
/* 160 */     if (i >= 0) {
/* 161 */       String string = id.substring(i + 1);
/* 162 */       if (i != 0) {
/* 163 */         String string2 = id.substring(0, i);
/* 164 */         return ofValidated(string2, string);
/*     */       } 
/* 166 */       return ofVanilla(string);
/*     */     } 
/*     */     
/* 169 */     return ofVanilla(id);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Identifier trySplitOn(String id, char delimiter) {
/* 175 */     int i = id.indexOf(delimiter);
/* 176 */     if (i >= 0) {
/* 177 */       String string = id.substring(i + 1);
/* 178 */       if (!isPathValid(string))
/* 179 */         return null; 
/* 180 */       if (i != 0) {
/* 181 */         String string2 = id.substring(0, i);
/* 182 */         return isNamespaceValid(string2) ? new Identifier(string2, string) : null;
/*     */       } 
/* 184 */       return new Identifier("minecraft", string);
/*     */     } 
/*     */     
/* 187 */     return isPathValid(id) ? new Identifier("minecraft", id) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static DataResult<Identifier> validate(String id) {
/*     */     try {
/* 193 */       return DataResult.success(of(id));
/* 194 */     } catch (InvalidIdentifierException invalidIdentifierException) {
/* 195 */       return DataResult.error(() -> "Not a valid resource location: " + string + " " + invalidIdentifierException.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPath() {
/* 203 */     return this.path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNamespace() {
/* 212 */     return this.namespace;
/*     */   }
/*     */   
/*     */   public Identifier withPath(String path) {
/* 216 */     return new Identifier(this.namespace, validatePath(this.namespace, path));
/*     */   }
/*     */   
/*     */   public Identifier withPath(UnaryOperator<String> pathFunction) {
/* 220 */     return withPath(pathFunction.apply(this.path));
/*     */   }
/*     */   
/*     */   public Identifier withPrefixedPath(String prefix) {
/* 224 */     return withPath(prefix + prefix);
/*     */   }
/*     */   
/*     */   public Identifier withSuffixedPath(String suffix) {
/* 228 */     return withPath(this.path + this.path);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 232 */     return this.namespace + ":" + this.namespace;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 236 */     if (this == o) {
/* 237 */       return true;
/*     */     }
/* 239 */     if (o instanceof Identifier) { Identifier identifier = (Identifier)o; return (this.namespace.equals(identifier.namespace) && this.path.equals(identifier.path)); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 244 */     return 31 * this.namespace.hashCode() + this.path.hashCode();
/*     */   }
/*     */   
/*     */   public int compareTo(Identifier identifier) {
/* 248 */     int i = this.path.compareTo(identifier.path);
/* 249 */     if (i == 0) {
/* 250 */       i = this.namespace.compareTo(identifier.namespace);
/*     */     }
/*     */     
/* 253 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toUnderscoreSeparatedString() {
/* 261 */     return toString().replace('/', '_').replace(':', '_');
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toTranslationKey() {
/* 268 */     return this.namespace + "." + this.namespace;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toShortTranslationKey() {
/* 275 */     return this.namespace.equals("minecraft") ? this.path : toTranslationKey();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toTranslationKey(String prefix) {
/* 283 */     return prefix + "." + prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toTranslationKey(String prefix, String suffix) {
/* 291 */     return prefix + "." + prefix + "." + toTranslationKey();
/*     */   }
/*     */   
/*     */   private static String readString(StringReader reader) {
/* 295 */     int i = reader.getCursor();
/*     */     
/* 297 */     while (reader.canRead() && isCharValid(reader.peek())) {
/* 298 */       reader.skip();
/*     */     }
/*     */     
/* 301 */     return reader.getString().substring(i, reader.getCursor());
/*     */   }
/*     */   
/*     */   public static Identifier fromCommandInput(StringReader reader) throws CommandSyntaxException {
/* 305 */     int i = reader.getCursor();
/* 306 */     String string = readString(reader);
/*     */     
/*     */     try {
/* 309 */       return of(string);
/* 310 */     } catch (InvalidIdentifierException invalidIdentifierException) {
/* 311 */       reader.setCursor(i);
/* 312 */       throw COMMAND_EXCEPTION.createWithContext(reader);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Identifier fromCommandInputNonEmpty(StringReader reader) throws CommandSyntaxException {
/* 317 */     int i = reader.getCursor();
/* 318 */     String string = readString(reader);
/* 319 */     if (string.isEmpty()) {
/* 320 */       throw COMMAND_EXCEPTION.createWithContext(reader);
/*     */     }
/*     */     try {
/* 323 */       return of(string);
/* 324 */     } catch (InvalidIdentifierException invalidIdentifierException) {
/* 325 */       reader.setCursor(i);
/* 326 */       throw COMMAND_EXCEPTION.createWithContext(reader);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isCharValid(char c) {
/* 332 */     return ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || c == '_' || c == ':' || c == '/' || c == '.' || c == '-');
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPathValid(String path) {
/* 339 */     for (int i = 0; i < path.length(); i++) {
/* 340 */       if (!isPathCharacterValid(path.charAt(i))) {
/* 341 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 345 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isNamespaceValid(String namespace) {
/* 352 */     for (int i = 0; i < namespace.length(); i++) {
/* 353 */       if (!isNamespaceCharacterValid(namespace.charAt(i))) {
/* 354 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 358 */     return true;
/*     */   }
/*     */   
/*     */   private static String validateNamespace(String namespace, String path) {
/* 362 */     if (!isNamespaceValid(namespace)) {
/* 363 */       throw new InvalidIdentifierException("Non [a-z0-9_.-] character in namespace of location: " + namespace + ":" + path);
/*     */     }
/* 365 */     return namespace;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPathCharacterValid(char character) {
/* 373 */     return (character == '_' || character == '-' || (character >= 'a' && character <= 'z') || (character >= '0' && character <= '9') || character == '/' || character == '.');
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isNamespaceCharacterValid(char character) {
/* 385 */     return (character == '_' || character == '-' || (character >= 'a' && character <= 'z') || (character >= '0' && character <= '9') || character == '.');
/*     */   }
/*     */   
/*     */   private static String validatePath(String namespace, String path) {
/* 389 */     if (!isPathValid(path)) {
/* 390 */       throw new InvalidIdentifierException("Non [a-z0-9/._-] character in path of location: " + namespace + ":" + path);
/*     */     }
/* 392 */     return path;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.STRING.comapFlatMap(Identifier::validate, Identifier::toString).stable();
/*     */     PACKET_CODEC = PacketCodecs.STRING.xmap(Identifier::of, Identifier::toString);
/*     */     COMMAND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.id.invalid"));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Identifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */