/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.authlib.properties.PropertyMap;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.block.entity.SkullBlockEntity;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class ProfileComponent extends Record {
/*    */   private final Optional<String> name;
/*    */   private final Optional<UUID> uuid;
/*    */   private final PropertyMap properties;
/* 21 */   public static final PacketCodec<ByteBuf, ProfileComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.string(16).collect(PacketCodecs::optional), ProfileComponent::name, Uuids.PACKET_CODEC.collect(PacketCodecs::optional), ProfileComponent::uuid, PacketCodecs.PROPERTY_MAP, ProfileComponent::properties, ProfileComponent::new); private final GameProfile gameProfile; private static final Codec<ProfileComponent> BASE_CODEC; public static final Codec<ProfileComponent> CODEC; static { BASE_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.PLAYER_NAME.optionalFieldOf("name").forGetter(ProfileComponent::name), (App)Uuids.INT_STREAM_CODEC.optionalFieldOf("id").forGetter(ProfileComponent::uuid), (App)Codecs.GAME_PROFILE_PROPERTY_MAP.optionalFieldOf("properties", new PropertyMap()).forGetter(ProfileComponent::properties)).apply((Applicative)instance, ProfileComponent::new)); CODEC = Codec.withAlternative(BASE_CODEC, Codecs.PLAYER_NAME, name -> new ProfileComponent(Optional.of(name), Optional.empty(), new PropertyMap())); }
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
/*    */ 
/*    */ 
/*    */   
/*    */   public ProfileComponent(Optional<String> name, Optional<UUID> uuid, PropertyMap properties) {
/* 42 */     this(name, uuid, properties, createProfile(uuid, name, properties));
/*    */   }
/*    */   
/*    */   public ProfileComponent(GameProfile gameProfile) {
/* 46 */     this(Optional.of(gameProfile.getName()), Optional.of(gameProfile.getId()), gameProfile.getProperties(), gameProfile);
/*    */   }
/*    */   @Nullable
/*    */   public ProfileComponent resolve() {
/*    */     Optional<GameProfile> optional;
/* 51 */     if (isCompleted()) {
/* 52 */       return this;
/*    */     }
/*    */     
/* 55 */     if (this.uuid.isPresent()) {
/* 56 */       optional = SkullBlockEntity.fetchProfileByUuid(this.uuid.get()).getNow(null);
/*    */     } else {
/* 58 */       optional = SkullBlockEntity.fetchProfileByName(this.name.orElseThrow()).getNow(null);
/*    */     } 
/*    */     
/* 61 */     return (optional != null) ? resolve(optional) : null;
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<ProfileComponent> getFuture() {
/* 66 */     if (isCompleted()) {
/* 67 */       return CompletableFuture.completedFuture(this);
/*    */     }
/* 69 */     if (this.uuid.isPresent())
/* 70 */       return SkullBlockEntity.fetchProfileByUuid(this.uuid.get()).thenApply(this::resolve); 
/* 71 */     return SkullBlockEntity.fetchProfileByName(this.name.orElseThrow()).thenApply(this::resolve);
/*    */   }
/*    */ 
/*    */   
/*    */   private ProfileComponent resolve(Optional<GameProfile> profile) {
/* 76 */     return new ProfileComponent(profile.orElseGet(() -> createProfile(this.uuid, this.name)));
/*    */   }
/*    */   
/*    */   private static GameProfile createProfile(Optional<UUID> uuid, Optional<String> name) {
/* 80 */     return new GameProfile(uuid.orElse(Util.NIL_UUID), name.orElse(""));
/*    */   }
/*    */   
/*    */   private static GameProfile createProfile(Optional<UUID> uuid, Optional<String> name, PropertyMap properties) {
/* 84 */     GameProfile gameProfile = createProfile(uuid, name);
/* 85 */     gameProfile.getProperties().putAll((Multimap)properties);
/* 86 */     return gameProfile;
/*    */   }
/*    */   
/*    */   public boolean isCompleted() {
/* 90 */     return !this.properties.isEmpty() ? true : ((this.uuid.isPresent() == this.name.isPresent()));
/*    */   }
/*    */   
/*    */   public ProfileComponent(Optional<String> optional, Optional<UUID> optional2, PropertyMap propertyMap, GameProfile gameProfile) {
/*    */     this.name = optional;
/*    */     this.uuid = optional2;
/*    */     this.properties = propertyMap;
/*    */     this.gameProfile = gameProfile;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ProfileComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ProfileComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ProfileComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/ProfileComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ProfileComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/ProfileComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<String> name() {
/*    */     return this.name;
/*    */   }
/*    */   
/*    */   public Optional<UUID> uuid() {
/*    */     return this.uuid;
/*    */   }
/*    */   
/*    */   public PropertyMap properties() {
/*    */     return this.properties;
/*    */   }
/*    */   
/*    */   public GameProfile gameProfile() {
/*    */     return this.gameProfile;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ProfileComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */