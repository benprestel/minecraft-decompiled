/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import com.google.common.cache.CacheLoader;
/*     */ import com.google.common.cache.LoadingCache;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.yggdrasil.ProfileResult;
/*     */ import java.time.Duration;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.SkullBlock;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ProfileComponent;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.ApiServices;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SkullBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final String PROFILE_NBT_KEY = "profile";
/*     */   private static final String NOTE_BLOCK_SOUND_NBT_KEY = "note_block_sound";
/*     */   private static final String CUSTOM_NAME_NBT_KEY = "custom_name";
/*     */   @Nullable
/*     */   private static Executor currentExecutor;
/*     */   @Nullable
/*     */   private static LoadingCache<String, CompletableFuture<Optional<GameProfile>>> nameToProfileCache;
/*     */   @Nullable
/*     */   private static LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> uuidToProfileCache;
/*     */   public static final Executor EXECUTOR;
/*     */   @Nullable
/*     */   private ProfileComponent owner;
/*     */   @Nullable
/*     */   private Identifier noteBlockSound;
/*     */   private int poweredTicks;
/*     */   private boolean powered;
/*     */   @Nullable
/*     */   private Text customName;
/*     */   
/*     */   public SkullBlockEntity(BlockPos pos, BlockState state) {
/*  61 */     super(BlockEntityType.SKULL, pos, state);
/*     */   }
/*     */   
/*     */   public static void setServices(ApiServices apiServices, Executor executor) {
/*  65 */     currentExecutor = executor;
/*  66 */     BooleanSupplier booleanSupplier = () -> (uuidToProfileCache == null);
/*     */ 
/*     */ 
/*     */     
/*  70 */     nameToProfileCache = CacheBuilder.newBuilder().expireAfterAccess(Duration.ofMinutes(10L)).maximumSize(256L).build(new CacheLoader<String, CompletableFuture<Optional<GameProfile>>>(apiServices) {
/*     */           public CompletableFuture<Optional<GameProfile>> load(String string) {
/*  72 */             return SkullBlockEntity.fetchProfileByName(string, this.field_46509);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  78 */     uuidToProfileCache = CacheBuilder.newBuilder().expireAfterAccess(Duration.ofMinutes(10L)).maximumSize(256L).build(new CacheLoader<UUID, CompletableFuture<Optional<GameProfile>>>(apiServices, booleanSupplier) {
/*     */           public CompletableFuture<Optional<GameProfile>> load(UUID uUID) {
/*  80 */             return SkullBlockEntity.fetchProfileByUuid(uUID, this.field_51358, this.field_51359);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   static CompletableFuture<Optional<GameProfile>> fetchProfileByName(String name, ApiServices apiServices) {
/*  86 */     return apiServices.userCache().findByNameAsync(name).thenCompose(optional -> {
/*     */           LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> loadingCache = uuidToProfileCache;
/*     */ 
/*     */ 
/*     */           
/*  91 */           return (loadingCache == null || optional.isEmpty()) ? CompletableFuture.completedFuture(Optional.empty()) : ((CompletableFuture)loadingCache.getUnchecked(((GameProfile)optional.get()).getId())).thenApply(());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Optional<GameProfile>> fetchProfileByUuid(UUID uuid, ApiServices apiServices, BooleanSupplier booleanSupplier) {
/*  99 */     return CompletableFuture.supplyAsync(() -> {
/*     */           if (booleanSupplier.getAsBoolean()) {
/*     */             return Optional.empty();
/*     */           }
/*     */           
/*     */           ProfileResult profileResult = apiServices.sessionService().fetchProfile(uUID, true);
/*     */           return Optional.<ProfileResult>ofNullable(profileResult).map(ProfileResult::profile);
/* 106 */         }Util.getMainWorkerExecutor().named("fetchProfile"));
/*     */   }
/*     */   
/*     */   public static void clearServices() {
/* 110 */     currentExecutor = null;
/* 111 */     nameToProfileCache = null;
/* 112 */     uuidToProfileCache = null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 117 */     super.writeData(view);
/* 118 */     view.putNullable("profile", ProfileComponent.CODEC, this.owner);
/* 119 */     view.putNullable("note_block_sound", Identifier.CODEC, this.noteBlockSound);
/* 120 */     view.putNullable("custom_name", TextCodecs.CODEC, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 125 */     super.readData(view);
/* 126 */     setOwner(view.read("profile", ProfileComponent.CODEC).orElse(null));
/* 127 */     this.noteBlockSound = view.read("note_block_sound", Identifier.CODEC).orElse(null);
/* 128 */     this.customName = tryParseCustomName(view, "custom_name");
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, SkullBlockEntity blockEntity) {
/* 132 */     if (state.contains((Property)SkullBlock.POWERED) && ((Boolean)state.get((Property)SkullBlock.POWERED)).booleanValue()) {
/* 133 */       blockEntity.powered = true;
/* 134 */       blockEntity.poweredTicks++;
/*     */     } else {
/* 136 */       blockEntity.powered = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPoweredTicks(float tickProgress) {
/* 141 */     return this.powered ? (this.poweredTicks + tickProgress) : this.poweredTicks;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ProfileComponent getOwner() {
/* 146 */     return this.owner;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Identifier getNoteBlockSound() {
/* 151 */     return this.noteBlockSound;
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 155 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 160 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable ProfileComponent profile) {
/* 164 */     synchronized (this) {
/* 165 */       this.owner = profile;
/*     */     } 
/*     */     
/* 168 */     loadOwnerProperties();
/*     */   }
/*     */   
/*     */   private void loadOwnerProperties() {
/* 172 */     if (this.owner == null || this.owner.isCompleted()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 178 */       markDirty(); return;
/*     */     } 
/*     */     this.owner.getFuture().thenAcceptAsync(owner -> {
/*     */           this.owner = owner;
/*     */           markDirty();
/* 183 */         }EXECUTOR); } public static CompletableFuture<Optional<GameProfile>> fetchProfileByName(String name) { LoadingCache<String, CompletableFuture<Optional<GameProfile>>> loadingCache = nameToProfileCache;
/* 184 */     return (loadingCache != null && StringHelper.isValidPlayerName(name)) ? (CompletableFuture<Optional<GameProfile>>)loadingCache.getUnchecked(name) : CompletableFuture.completedFuture(Optional.empty()); }
/*     */ 
/*     */   
/*     */   public static CompletableFuture<Optional<GameProfile>> fetchProfileByUuid(UUID uuid) {
/* 188 */     LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> loadingCache = uuidToProfileCache;
/* 189 */     return (loadingCache != null) ? (CompletableFuture<Optional<GameProfile>>)loadingCache.getUnchecked(uuid) : CompletableFuture.completedFuture(Optional.empty());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 194 */     super.readComponents(components);
/* 195 */     setOwner((ProfileComponent)components.get(DataComponentTypes.PROFILE));
/* 196 */     this.noteBlockSound = (Identifier)components.get(DataComponentTypes.NOTE_BLOCK_SOUND);
/* 197 */     this.customName = (Text)components.get(DataComponentTypes.CUSTOM_NAME);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 202 */     super.addComponents(builder);
/* 203 */     builder.add(DataComponentTypes.PROFILE, this.owner);
/* 204 */     builder.add(DataComponentTypes.NOTE_BLOCK_SOUND, this.noteBlockSound);
/* 205 */     builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 210 */     super.removeFromCopiedStackData(view);
/* 211 */     view.remove("profile");
/* 212 */     view.remove("note_block_sound");
/* 213 */     view.remove("custom_name");
/*     */   }
/*     */   
/*     */   static {
/*     */     EXECUTOR = (runnable -> {
/*     */         Executor executor = currentExecutor;
/*     */         if (executor != null)
/*     */           executor.execute(runnable); 
/*     */       });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SkullBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */