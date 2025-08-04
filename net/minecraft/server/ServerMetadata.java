/*    */ package net.minecraft.server;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public final class ServerMetadata extends Record {
/*    */   private final Text description;
/*    */   private final Optional<Players> players;
/*    */   private final Optional<Version> version;
/*    */   private final Optional<Favicon> favicon;
/*    */   private final boolean secureChatEnforced;
/*    */   public static final Codec<ServerMetadata> CODEC;
/*    */   
/*    */   public ServerMetadata(Text text, Optional<Players> optional, Optional<Version> optional2, Optional<Favicon> optional3, boolean bl) {
/*    */     this.description = text;
/*    */     this.players = optional;
/*    */     this.version = optional2;
/*    */     this.favicon = optional3;
/*    */     this.secureChatEnforced = bl;
/*    */   }
/*    */   
/*    */   static {
/* 29 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TextCodecs.CODEC.lenientOptionalFieldOf("description", ScreenTexts.EMPTY).forGetter(ServerMetadata::description), (App)Players.CODEC.lenientOptionalFieldOf("players").forGetter(ServerMetadata::players), (App)Version.CODEC.lenientOptionalFieldOf("version").forGetter(ServerMetadata::version), (App)Favicon.CODEC.lenientOptionalFieldOf("favicon").forGetter(ServerMetadata::favicon), (App)Codec.BOOL.lenientOptionalFieldOf("enforcesSecureChat", Boolean.valueOf(false)).forGetter(ServerMetadata::secureChatEnforced)).apply((Applicative)instance, ServerMetadata::new));
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerMetadata;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerMetadata;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerMetadata;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerMetadata;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerMetadata;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/ServerMetadata;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public Text description() {
/*    */     return this.description;
/*    */   } public Optional<Players> players() {
/*    */     return this.players;
/*    */   } public Optional<Version> version() {
/*    */     return this.version;
/*    */   } public Optional<Favicon> favicon() {
/*    */     return this.favicon;
/*    */   } public boolean secureChatEnforced() {
/*    */     return this.secureChatEnforced;
/*    */   } public static final class Players extends Record { private final int max; private final int online; private final List<GameProfile> sample; private static final Codec<GameProfile> GAME_PROFILE_CODEC; public static final Codec<Players> CODEC; public List<GameProfile> sample() {
/*    */       return this.sample;
/*    */     } public int online() {
/*    */       return this.online;
/*    */     }
/*    */     public int max() {
/*    */       return this.max;
/*    */     }
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerMetadata$Players;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/ServerMetadata$Players;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     static {
/* 58 */       GAME_PROFILE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.STRING_CODEC.fieldOf("id").forGetter(GameProfile::getId), (App)Codec.STRING.fieldOf("name").forGetter(GameProfile::getName)).apply((Applicative)instance, GameProfile::new));
/*    */ 
/*    */ 
/*    */       
/* 62 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("max").forGetter(Players::max), (App)Codec.INT.fieldOf("online").forGetter(Players::online), (App)GAME_PROFILE_CODEC.listOf().lenientOptionalFieldOf("sample", List.of()).forGetter(Players::sample)).apply((Applicative)instance, Players::new));
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerMetadata$Players;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Players;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerMetadata$Players;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Players;
/*    */     } public Players(int max, int online, List<GameProfile> list) {
/*    */       this.max = max;
/*    */       this.online = online;
/*    */       this.sample = list;
/*    */     } } public static final class Version extends Record { private final String gameVersion; private final int protocolVersion; public static final Codec<Version> CODEC;
/*    */     static {
/* 73 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("name").forGetter(Version::gameVersion), (App)Codec.INT.fieldOf("protocol").forGetter(Version::protocolVersion)).apply((Applicative)instance, Version::new)); } public int protocolVersion() { return this.protocolVersion; } public String gameVersion() { return this.gameVersion; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerMetadata$Version;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/ServerMetadata$Version;
/*    */       //   0	8	1	object	Ljava/lang/Object; }
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerMetadata$Version;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Version;
/*    */     }
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerMetadata$Version;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Version;
/*    */     }
/*    */     public static Version create() {
/* 81 */       GameVersion gameVersion = SharedConstants.getGameVersion();
/* 82 */       return new Version(gameVersion.name(), gameVersion.protocolVersion());
/*    */     }
/*    */     
/*    */     public Version(String gameVersion, int protocolVersion) {
/*    */       this.gameVersion = gameVersion;
/*    */       this.protocolVersion = protocolVersion;
/*    */     } }
/*    */ 
/*    */   
/*    */   public static final class Favicon extends Record {
/*    */     private final byte[] iconBytes;
/*    */     private static final String DATA_URI_PREFIX = "data:image/png;base64,";
/*    */     public static final Codec<Favicon> CODEC;
/*    */     
/*    */     public Favicon(byte[] bs) {
/*    */       this.iconBytes = bs;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerMetadata$Favicon;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerMetadata$Favicon;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerMetadata$Favicon;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public byte[] iconBytes() {
/*    */       return this.iconBytes;
/*    */     }
/*    */     
/*    */     static {
/*    */       CODEC = Codec.STRING.comapFlatMap(uri -> {
/*    */             if (!uri.startsWith("data:image/png;base64,"))
/*    */               return (Function)DataResult.error(()); 
/*    */             try {
/*    */               String string = uri.substring("data:image/png;base64,".length()).replaceAll("\n", "");
/*    */               byte[] bs = Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8));
/*    */               return (Function)DataResult.success(new Favicon(bs));
/*    */             } catch (IllegalArgumentException illegalArgumentException) {
/*    */               return (Function)DataResult.error(());
/*    */             } 
/*    */           }iconBytes -> "data:image/png;base64," + new String(Base64.getEncoder().encode(iconBytes.iconBytes), StandardCharsets.UTF_8));
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerMetadata.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */