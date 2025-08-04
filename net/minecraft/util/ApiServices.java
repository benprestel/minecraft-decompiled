/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.authlib.GameProfileRepository;
/*    */ import com.mojang.authlib.minecraft.MinecraftSessionService;
/*    */ import com.mojang.authlib.yggdrasil.ServicesKeySet;
/*    */ import com.mojang.authlib.yggdrasil.ServicesKeyType;
/*    */ import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
/*    */ import java.io.File;
/*    */ import net.minecraft.network.encryption.SignatureVerifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ApiServices
/*    */   extends Record {
/*    */   private final MinecraftSessionService sessionService;
/*    */   private final ServicesKeySet servicesKeySet;
/*    */   private final GameProfileRepository profileRepository;
/*    */   private final UserCache userCache;
/*    */   private static final String USER_CACHE_FILE_NAME = "usercache.json";
/*    */   
/*    */   public ApiServices(MinecraftSessionService minecraftSessionService, ServicesKeySet servicesKeySet, GameProfileRepository gameProfileRepository, UserCache userCache) {
/*    */     this.sessionService = minecraftSessionService;
/*    */     this.servicesKeySet = servicesKeySet;
/*    */     this.profileRepository = gameProfileRepository;
/*    */     this.userCache = userCache;
/*    */   }
/*    */   
/*    */   public static ApiServices create(YggdrasilAuthenticationService authenticationService, File rootDirectory) {
/* 28 */     MinecraftSessionService minecraftSessionService = authenticationService.createMinecraftSessionService();
/* 29 */     GameProfileRepository gameProfileRepository = authenticationService.createProfileRepository();
/* 30 */     UserCache userCache = new UserCache(gameProfileRepository, new File(rootDirectory, "usercache.json"));
/* 31 */     return new ApiServices(minecraftSessionService, authenticationService.getServicesKeySet(), gameProfileRepository, userCache);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public SignatureVerifier serviceSignatureVerifier() {
/* 36 */     return SignatureVerifier.create(this.servicesKeySet, ServicesKeyType.PROFILE_KEY);
/*    */   }
/*    */   
/*    */   public boolean providesProfileKeys() {
/* 40 */     return !this.servicesKeySet.keys(ServicesKeyType.PROFILE_KEY).isEmpty();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/ApiServices;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ApiServices;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/ApiServices;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/ApiServices;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/ApiServices;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/ApiServices;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public MinecraftSessionService sessionService() {
/*    */     return this.sessionService;
/*    */   }
/*    */   
/*    */   public ServicesKeySet servicesKeySet() {
/*    */     return this.servicesKeySet;
/*    */   }
/*    */   
/*    */   public GameProfileRepository profileRepository() {
/*    */     return this.profileRepository;
/*    */   }
/*    */   
/*    */   public UserCache userCache() {
/*    */     return this.userCache;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ApiServices.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */