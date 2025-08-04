/*      */ package net.minecraft.server.network;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.primitives.Floats;
/*      */ import com.mojang.authlib.GameProfile;
/*      */ import com.mojang.brigadier.CommandDispatcher;
/*      */ import com.mojang.brigadier.ParseResults;
/*      */ import com.mojang.brigadier.StringReader;
/*      */ import com.mojang.brigadier.suggestion.Suggestions;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
/*      */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.net.SocketAddress;
/*      */ import java.util.Collections;
/*      */ import java.util.EnumSet;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.CancellationException;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.advancement.AdvancementEntry;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.AbstractBlock;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.CommandBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.CommandBlockBlockEntity;
/*      */ import net.minecraft.block.entity.CrafterBlockEntity;
/*      */ import net.minecraft.block.entity.JigsawBlockEntity;
/*      */ import net.minecraft.block.entity.SignBlockEntity;
/*      */ import net.minecraft.block.entity.StructureBlockBlockEntity;
/*      */ import net.minecraft.block.entity.TestBlockEntity;
/*      */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*      */ import net.minecraft.command.argument.SignedArgumentList;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.type.WritableBookContentComponent;
/*      */ import net.minecraft.component.type.WrittenBookContentComponent;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.JumpingMount;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.MovementType;
/*      */ import net.minecraft.entity.RideableInventory;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.player.PlayerInventory;
/*      */ import net.minecraft.entity.player.PlayerModelPart;
/*      */ import net.minecraft.entity.player.PlayerPosition;
/*      */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*      */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.item.BlockItem;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.network.ClientConnection;
/*      */ import net.minecraft.network.DisconnectionInfo;
/*      */ import net.minecraft.network.NetworkThreadUtils;
/*      */ import net.minecraft.network.encryption.PlayerPublicKey;
/*      */ import net.minecraft.network.encryption.PublicPlayerSession;
/*      */ import net.minecraft.network.encryption.SignatureVerifier;
/*      */ import net.minecraft.network.listener.PacketListener;
/*      */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*      */ import net.minecraft.network.listener.TickablePacketListener;
/*      */ import net.minecraft.network.message.AcknowledgmentValidator;
/*      */ import net.minecraft.network.message.ArgumentSignatureDataMap;
/*      */ import net.minecraft.network.message.ChatVisibility;
/*      */ import net.minecraft.network.message.LastSeenMessageList;
/*      */ import net.minecraft.network.message.MessageBody;
/*      */ import net.minecraft.network.message.MessageChain;
/*      */ import net.minecraft.network.message.MessageChainTaskQueue;
/*      */ import net.minecraft.network.message.MessageSignatureData;
/*      */ import net.minecraft.network.message.MessageSignatureStorage;
/*      */ import net.minecraft.network.message.MessageType;
/*      */ import net.minecraft.network.message.SignedCommandArguments;
/*      */ import net.minecraft.network.message.SignedMessage;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.AcknowledgeChunksC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.AcknowledgeReconfigurationC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.BoatPaddleStateC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.BookUpdateC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ButtonClickC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ChangeGameModeC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.CraftRequestC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.CreativeInventoryActionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.DebugSampleSubscriptionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.JigsawGeneratingC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.MessageAcknowledgmentC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PickItemFromBlockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PickItemFromEntityC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerLoadedC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.PlayerSessionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.QueryBlockNbtC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.QueryEntityNbtC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.RecipeBookDataC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.RecipeCategoryOptionsC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.RenameItemC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.SetTestBlockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.SlotChangedStateC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.SpectatorTeleportC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.TestInstanceBlockActionC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateBeaconC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateCommandBlockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateCommandBlockMinecartC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateDifficultyC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateDifficultyLockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateJigsawC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdatePlayerAbilitiesC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.UpdateStructureBlockC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
/*      */ import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
/*      */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EnterReconfigurationS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.NbtQueryResponseS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*      */ import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.TestInstanceBlockStatusS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
/*      */ import net.minecraft.network.state.ConfigurationStates;
/*      */ import net.minecraft.network.state.PlayStateFactories;
/*      */ import net.minecraft.recipe.RecipeEntry;
/*      */ import net.minecraft.recipe.ServerRecipeManager;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.screen.AbstractRecipeScreenHandler;
/*      */ import net.minecraft.screen.AnvilScreenHandler;
/*      */ import net.minecraft.screen.BeaconScreenHandler;
/*      */ import net.minecraft.screen.CrafterScreenHandler;
/*      */ import net.minecraft.screen.MerchantScreenHandler;
/*      */ import net.minecraft.screen.ScreenHandler;
/*      */ import net.minecraft.screen.sync.ItemStackHash;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.command.CommandManager;
/*      */ import net.minecraft.server.command.GameModeCommand;
/*      */ import net.minecraft.server.command.ServerCommandSource;
/*      */ import net.minecraft.server.filter.FilteredMessage;
/*      */ import net.minecraft.server.filter.TextStream;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.storage.NbtWriteView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.test.TestInstance;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.RawFilteredPair;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Cooldown;
/*      */ import net.minecraft.util.ErrorReporter;
/*      */ import net.minecraft.util.Formatting;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.StringHelper;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.hit.BlockHitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.util.thread.FutureQueue;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.CommandBlockExecutor;
/*      */ import net.minecraft.world.GameMode;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ public class ServerPlayNetworkHandler extends ServerCommonNetworkHandler implements PlayStateFactories.PacketCodecModifierContext, ServerPlayPacketListener, PlayerAssociatedNetworkHandler, TickablePacketListener {
/*      */   static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int DEFAULT_SEQUENCE = -1;
/*      */   private static final int MAX_PENDING_ACKNOWLEDGMENTS = 4096;
/*      */   private static final int field_49027 = 80;
/*      */   private static final Text CHAT_VALIDATION_FAILED_TEXT = (Text)Text.translatable("multiplayer.disconnect.chat_validation_failed");
/*      */   private static final Text INVALID_COMMAND_SIGNATURE_TEXT = (Text)Text.translatable("chat.disabled.invalid_command_signature").formatted(Formatting.RED);
/*      */   private static final int field_49778 = 1000;
/*      */   public ServerPlayerEntity player;
/*      */   public final ChunkDataSender chunkDataSender;
/*      */   private int ticks;
/*      */   private int sequence;
/*      */   private final Cooldown messageCooldown;
/*      */   private final Cooldown creativeItemDropCooldown;
/*      */   private double lastTickX;
/*      */   private double lastTickY;
/*      */   private double lastTickZ;
/*      */   private double updatedX;
/*      */   private double updatedY;
/*      */   private double updatedZ;
/*      */   @Nullable
/*      */   private Entity topmostRiddenEntity;
/*      */   private double lastTickRiddenX;
/*      */   private double lastTickRiddenY;
/*      */   private double lastTickRiddenZ;
/*      */   private double updatedRiddenX;
/*      */   private double updatedRiddenY;
/*      */   private double updatedRiddenZ;
/*      */   @Nullable
/*      */   private Vec3d requestedTeleportPos;
/*      */   private int requestedTeleportId;
/*      */   private int lastTeleportCheckTicks;
/*      */   private boolean floating;
/*      */   private int floatingTicks;
/*      */   private boolean vehicleFloating;
/*      */   private int vehicleFloatingTicks;
/*      */   private int movePacketsCount;
/*      */   private int lastTickMovePacketsCount;
/*      */   private boolean movedThisTick;
/*      */   @Nullable
/*      */   private PublicPlayerSession session;
/*      */   private MessageChain.Unpacker messageUnpacker;
/*      */   private final AcknowledgmentValidator acknowledgmentValidator;
/*      */   private int globalChatMessageIndex;
/*      */   private final MessageSignatureStorage signatureStorage;
/*      */   private final MessageChainTaskQueue messageChainTaskQueue;
/*      */   private boolean requestedReconfiguration;
/*      */   
/*      */   public ServerPlayNetworkHandler(MinecraftServer server, ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData) {
/*  268 */     super(server, connection, clientData); this.sequence = -1; this.messageCooldown = new Cooldown(20, 200); this.creativeItemDropCooldown = new Cooldown(20, 1480); this.acknowledgmentValidator = new AcknowledgmentValidator(20); this.signatureStorage = MessageSignatureStorage.create();
/*  269 */     this.chunkDataSender = new ChunkDataSender(connection.isLocal());
/*  270 */     this.player = player;
/*  271 */     player.networkHandler = this;
/*  272 */     player.getTextStream().onConnect();
/*  273 */     Objects.requireNonNull(server); this.messageUnpacker = MessageChain.Unpacker.unsigned(player.getUuid(), server::shouldEnforceSecureProfile);
/*  274 */     this.messageChainTaskQueue = new MessageChainTaskQueue((Executor)server);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  279 */     if (this.sequence > -1) {
/*  280 */       sendPacket((Packet<?>)new PlayerActionResponseS2CPacket(this.sequence));
/*  281 */       this.sequence = -1;
/*      */     } 
/*      */     
/*  284 */     syncWithPlayerPosition();
/*  285 */     this.player.lastX = this.player.getX();
/*  286 */     this.player.lastY = this.player.getY();
/*  287 */     this.player.lastZ = this.player.getZ();
/*  288 */     this.player.playerTick();
/*  289 */     this.player.updatePositionAndAngles(this.lastTickX, this.lastTickY, this.lastTickZ, this.player.getYaw(), this.player.getPitch());
/*  290 */     this.ticks++;
/*  291 */     this.lastTickMovePacketsCount = this.movePacketsCount;
/*  292 */     if (this.floating && !this.player.isSleeping() && !this.player.hasVehicle() && !this.player.isDead()) {
/*  293 */       if (++this.floatingTicks > getMaxAllowedFloatingTicks((Entity)this.player)) {
/*  294 */         LOGGER.warn("{} was kicked for floating too long!", this.player.getName().getString());
/*  295 */         disconnect((Text)Text.translatable("multiplayer.disconnect.flying"));
/*      */         return;
/*      */       } 
/*      */     } else {
/*  299 */       this.floating = false;
/*  300 */       this.floatingTicks = 0;
/*      */     } 
/*      */     
/*  303 */     this.topmostRiddenEntity = this.player.getRootVehicle();
/*  304 */     if (this.topmostRiddenEntity == this.player || this.topmostRiddenEntity.getControllingPassenger() != this.player)
/*      */     
/*      */     { 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  322 */       this.topmostRiddenEntity = null;
/*  323 */       this.vehicleFloating = false;
/*  324 */       this.vehicleFloatingTicks = 0; } else { this.lastTickRiddenX = this.topmostRiddenEntity.getX(); this.lastTickRiddenY = this.topmostRiddenEntity.getY(); this.lastTickRiddenZ = this.topmostRiddenEntity.getZ(); this.updatedRiddenX = this.topmostRiddenEntity.getX(); this.updatedRiddenY = this.topmostRiddenEntity.getY(); this.updatedRiddenZ = this.topmostRiddenEntity.getZ(); if (this.vehicleFloating && this.topmostRiddenEntity.getControllingPassenger() == this.player) { if (++this.vehicleFloatingTicks > getMaxAllowedFloatingTicks(this.topmostRiddenEntity)) { LOGGER.warn("{} was kicked for floating a vehicle too long!", this.player.getName().getString()); disconnect((Text)Text.translatable("multiplayer.disconnect.flying")); return; }  }
/*      */       else { this.vehicleFloating = false; this.vehicleFloatingTicks = 0; }
/*      */        }
/*  327 */      baseTick();
/*  328 */     this.messageCooldown.tick();
/*  329 */     this.creativeItemDropCooldown.tick();
/*  330 */     if (this.player.getLastActionTime() > 0L && this.server.getPlayerIdleTimeout() > 0 && Util.getMeasuringTimeMs() - this.player.getLastActionTime() > this.server.getPlayerIdleTimeout() * 1000L * 60L)
/*      */     {
/*      */       
/*  333 */       disconnect((Text)Text.translatable("multiplayer.disconnect.idling"));
/*      */     }
/*      */   }
/*      */   
/*      */   private int getMaxAllowedFloatingTicks(Entity vehicle) {
/*  338 */     double d = vehicle.getFinalGravity();
/*  339 */     if (d < 9.999999747378752E-6D) {
/*  340 */       return Integer.MAX_VALUE;
/*      */     }
/*  342 */     double e = 0.08D / d;
/*  343 */     return MathHelper.ceil(80.0D * Math.max(e, 1.0D));
/*      */   }
/*      */ 
/*      */   
/*      */   public void syncWithPlayerPosition() {
/*  348 */     this.lastTickX = this.player.getX();
/*  349 */     this.lastTickY = this.player.getY();
/*  350 */     this.lastTickZ = this.player.getZ();
/*  351 */     this.updatedX = this.player.getX();
/*  352 */     this.updatedY = this.player.getY();
/*  353 */     this.updatedZ = this.player.getZ();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isConnectionOpen() {
/*  358 */     return (this.connection.isOpen() && !this.requestedReconfiguration);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean accepts(Packet<?> packet) {
/*  363 */     return super.accepts(packet) ? true : ((this.requestedReconfiguration && this.connection.isOpen() && packet instanceof AcknowledgeReconfigurationC2SPacket));
/*      */   }
/*      */ 
/*      */   
/*      */   protected GameProfile getProfile() {
/*  368 */     return this.player.getGameProfile();
/*      */   }
/*      */   
/*      */   private <T, R> CompletableFuture<R> filterText(T text, BiFunction<TextStream, T, CompletableFuture<R>> filterer) {
/*  372 */     return ((CompletableFuture)filterer.apply(this.player.getTextStream(), text)).thenApply(filtered -> {
/*      */           if (!isConnectionOpen()) {
/*      */             LOGGER.debug("Ignoring packet due to disconnection");
/*      */             throw new CancellationException("disconnected");
/*      */           } 
/*      */           return filtered;
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   private CompletableFuture<FilteredMessage> filterText(String text) {
/*  383 */     return filterText(text, TextStream::filterText);
/*      */   }
/*      */   
/*      */   private CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts) {
/*  387 */     return filterText(texts, TextStream::filterTexts);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onPlayerInput(PlayerInputC2SPacket packet) {
/*  392 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  393 */     this.player.setPlayerInput(packet.input());
/*  394 */     if (this.player.isLoaded()) {
/*  395 */       this.player.updateLastActionTime();
/*  396 */       this.player.setSneaking(packet.input().sneak());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean isMovementInvalid(double x, double y, double z, float yaw, float pitch) {
/*  409 */     return (Double.isNaN(x) || Double.isNaN(y) || Double.isNaN(z) || !Floats.isFinite(pitch) || !Floats.isFinite(yaw));
/*      */   }
/*      */   
/*      */   private static double clampHorizontal(double d) {
/*  413 */     return MathHelper.clamp(d, -3.0E7D, 3.0E7D);
/*      */   }
/*      */   
/*      */   private static double clampVertical(double d) {
/*  417 */     return MathHelper.clamp(d, -2.0E7D, 2.0E7D);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onVehicleMove(VehicleMoveC2SPacket packet) {
/*  422 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  423 */     if (isMovementInvalid(packet.position().getX(), packet.position().getY(), packet.position().getZ(), packet.yaw(), packet.pitch())) {
/*  424 */       disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_vehicle_movement")); return;
/*  425 */     }  if (handlePendingTeleport() || !this.player.isLoaded())
/*  426 */       return;  Entity entity = this.player.getRootVehicle();
/*  427 */     if (entity != this.player && entity.getControllingPassenger() == this.player && entity == this.topmostRiddenEntity) {
/*  428 */       ServerWorld serverWorld = this.player.getWorld();
/*  429 */       double d = entity.getX();
/*  430 */       double e = entity.getY();
/*  431 */       double f = entity.getZ();
/*  432 */       double g = clampHorizontal(packet.position().getX());
/*  433 */       double h = clampVertical(packet.position().getY());
/*  434 */       double i = clampHorizontal(packet.position().getZ());
/*  435 */       float j = MathHelper.wrapDegrees(packet.yaw());
/*  436 */       float k = MathHelper.wrapDegrees(packet.pitch());
/*  437 */       double l = g - this.lastTickRiddenX;
/*  438 */       double m = h - this.lastTickRiddenY;
/*  439 */       double n = i - this.lastTickRiddenZ;
/*  440 */       double o = entity.getVelocity().lengthSquared();
/*  441 */       double p = l * l + m * m + n * n;
/*  442 */       if (p - o > 100.0D && !isHost()) {
/*  443 */         LOGGER.warn("{} (vehicle of {}) moved too quickly! {},{},{}", new Object[] { entity.getName().getString(), this.player.getName().getString(), Double.valueOf(l), Double.valueOf(m), Double.valueOf(n) });
/*  444 */         sendPacket((Packet<?>)VehicleMoveS2CPacket.fromVehicle(entity));
/*      */         
/*      */         return;
/*      */       } 
/*  448 */       Box box = entity.getBoundingBox();
/*  449 */       l = g - this.updatedRiddenX;
/*  450 */       m = h - this.updatedRiddenY;
/*  451 */       n = i - this.updatedRiddenZ;
/*  452 */       boolean bl = entity.groundCollision;
/*  453 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (livingEntity.isClimbing()) {
/*  454 */           livingEntity.onLanding();
/*      */         } }
/*      */       
/*  457 */       entity.move(MovementType.PLAYER, new Vec3d(l, m, n));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  486 */       double q = m; l = g - entity.getX(); m = h - entity.getY(); if (m > -0.5D || m < 0.5D) m = 0.0D;  n = i - entity.getZ(); p = l * l + m * m + n * n; boolean bl2 = false; if (p > 0.0625D) { bl2 = true; LOGGER.warn("{} (vehicle of {}) moved wrongly! {}", new Object[] { entity.getName().getString(), this.player.getName().getString(), Double.valueOf(Math.sqrt(p)) }); }  if ((bl2 && serverWorld.isSpaceEmpty(entity, box)) || isEntityNotCollidingWithBlocks((WorldView)serverWorld, entity, box, g, h, i)) { entity.updatePositionAndAngles(d, e, f, j, k); sendPacket((Packet<?>)VehicleMoveS2CPacket.fromVehicle(entity)); entity.popQueuedCollisionCheck(); return; }  entity.updatePositionAndAngles(g, h, i, j, k); this.player.getWorld().getChunkManager().updatePosition(this.player); Vec3d vec3d = new Vec3d(entity.getX() - d, entity.getY() - e, entity.getZ() - f); handleMovement(vec3d); entity.setMovement(packet.onGround(), vec3d); entity.handleFall(vec3d.x, vec3d.y, vec3d.z, packet.onGround()); this.player.increaseTravelMotionStats(vec3d.x, vec3d.y, vec3d.z); this
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  491 */         .vehicleFloating = (q >= -0.03125D && !bl && !this.server.isFlightEnabled() && !entity.isFlyingVehicle() && !entity.hasNoGravity() && isEntityOnAir(entity));
/*  492 */       this.updatedRiddenX = entity.getX();
/*  493 */       this.updatedRiddenY = entity.getY();
/*  494 */       this.updatedRiddenZ = entity.getZ();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean isEntityOnAir(Entity entity) {
/*  500 */     return entity.getWorld().getStatesInBox(entity.getBoundingBox().expand(0.0625D).stretch(0.0D, -0.55D, 0.0D)).allMatch(AbstractBlock.AbstractBlockState::isAir);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onTeleportConfirm(TeleportConfirmC2SPacket packet) {
/*  505 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  506 */     if (packet.getTeleportId() == this.requestedTeleportId) {
/*  507 */       if (this.requestedTeleportPos == null) {
/*  508 */         disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_player_movement"));
/*      */         
/*      */         return;
/*      */       } 
/*  512 */       this.player.updatePositionAndAngles(this.requestedTeleportPos.x, this.requestedTeleportPos.y, this.requestedTeleportPos.z, this.player.getYaw(), this.player.getPitch());
/*      */ 
/*      */ 
/*      */       
/*  516 */       this.updatedX = this.requestedTeleportPos.x;
/*  517 */       this.updatedY = this.requestedTeleportPos.y;
/*  518 */       this.updatedZ = this.requestedTeleportPos.z;
/*  519 */       this.player.onTeleportationDone();
/*  520 */       this.requestedTeleportPos = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onPlayerLoaded(PlayerLoadedC2SPacket packet) {
/*  526 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  527 */     this.player.setLoaded(true);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRecipeBookData(RecipeBookDataC2SPacket packet) {
/*  532 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  533 */     ServerRecipeManager.ServerRecipe serverRecipe = this.server.getRecipeManager().get(packet.recipeId());
/*  534 */     if (serverRecipe != null) {
/*  535 */       this.player.getRecipeBook().unmarkHighlighted(serverRecipe.parent().id());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBundleItemSelected(BundleItemSelectedC2SPacket packet) {
/*  541 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  542 */     this.player.currentScreenHandler.selectBundleStack(packet.slotId(), packet.selectedItemIndex());
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRecipeCategoryOptions(RecipeCategoryOptionsC2SPacket packet) {
/*  547 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  548 */     this.player.getRecipeBook().setCategoryOptions(packet.getCategory(), packet.isGuiOpen(), packet.isFilteringCraftable());
/*      */   }
/*      */ 
/*      */   
/*      */   public void onAdvancementTab(AdvancementTabC2SPacket packet) {
/*  553 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  554 */     if (packet.getAction() == AdvancementTabC2SPacket.Action.OPENED_TAB) {
/*  555 */       Identifier identifier = Objects.<Identifier>requireNonNull(packet.getTabToOpen());
/*  556 */       AdvancementEntry advancementEntry = this.server.getAdvancementLoader().get(identifier);
/*  557 */       if (advancementEntry != null) {
/*  558 */         this.player.getAdvancementTracker().setDisplayTab(advancementEntry);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRequestCommandCompletions(RequestCommandCompletionsC2SPacket packet) {
/*  565 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  566 */     StringReader stringReader = new StringReader(packet.getPartialCommand());
/*  567 */     if (stringReader.canRead() && stringReader.peek() == '/') {
/*  568 */       stringReader.skip();
/*      */     }
/*      */     
/*  571 */     ParseResults<ServerCommandSource> parseResults = this.server.getCommandManager().getDispatcher().parse(stringReader, this.player.getCommandSource());
/*  572 */     this.server.getCommandManager().getDispatcher().getCompletionSuggestions(parseResults).thenAccept(suggestions -> {
/*      */           Suggestions suggestions2 = (suggestions.getList().size() <= 1000) ? suggestions : new Suggestions(suggestions.getRange(), suggestions.getList().subList(0, 1000));
/*      */           sendPacket((Packet<?>)new CommandSuggestionsS2CPacket(requestCommandCompletionsC2SPacket.getCompletionId(), suggestions2));
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onUpdateCommandBlock(UpdateCommandBlockC2SPacket packet) {
/*  588 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  589 */     if (!this.server.areCommandBlocksEnabled()) {
/*  590 */       this.player.sendMessage((Text)Text.translatable("advMode.notEnabled")); return;
/*  591 */     }  if (!this.player.isCreativeLevelTwoOp()) {
/*  592 */       this.player.sendMessage((Text)Text.translatable("advMode.notAllowed")); return;
/*      */     } 
/*  594 */     CommandBlockExecutor commandBlockExecutor = null;
/*  595 */     CommandBlockBlockEntity commandBlockBlockEntity = null;
/*  596 */     BlockPos blockPos = packet.getPos();
/*  597 */     BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos);
/*  598 */     if (blockEntity instanceof CommandBlockBlockEntity) {
/*  599 */       commandBlockBlockEntity = (CommandBlockBlockEntity)blockEntity;
/*  600 */       commandBlockExecutor = commandBlockBlockEntity.getCommandExecutor();
/*      */     } 
/*      */     
/*  603 */     String string = packet.getCommand();
/*  604 */     boolean bl = packet.shouldTrackOutput();
/*  605 */     if (commandBlockExecutor != null) {
/*  606 */       CommandBlockBlockEntity.Type type = commandBlockBlockEntity.getCommandBlockType();
/*  607 */       BlockState blockState = this.player.getWorld().getBlockState(blockPos);
/*  608 */       Direction direction = (Direction)blockState.get((Property)CommandBlock.FACING);
/*      */       
/*  610 */       switch (null.field_28964[packet.getType().ordinal()]) { case 1: 
/*      */         case 2: 
/*      */         default:
/*  613 */           break; }  BlockState blockState2 = Blocks.COMMAND_BLOCK.getDefaultState();
/*      */       
/*  615 */       BlockState blockState3 = (BlockState)((BlockState)blockState2.with((Property)CommandBlock.FACING, (Comparable)direction)).with((Property)CommandBlock.CONDITIONAL, Boolean.valueOf(packet.isConditional()));
/*  616 */       if (blockState3 != blockState) {
/*  617 */         this.player.getWorld().setBlockState(blockPos, blockState3, 2);
/*  618 */         blockEntity.setCachedState(blockState3);
/*  619 */         this.player.getWorld().getWorldChunk(blockPos).setBlockEntity(blockEntity);
/*      */       } 
/*      */       
/*  622 */       commandBlockExecutor.setCommand(string);
/*  623 */       commandBlockExecutor.setTrackOutput(bl);
/*  624 */       if (!bl) {
/*  625 */         commandBlockExecutor.setLastOutput(null);
/*      */       }
/*      */       
/*  628 */       commandBlockBlockEntity.setAuto(packet.isAlwaysActive());
/*  629 */       if (type != packet.getType()) {
/*  630 */         commandBlockBlockEntity.updateCommandBlock();
/*      */       }
/*      */       
/*  633 */       commandBlockExecutor.markDirty();
/*  634 */       if (!StringHelper.isEmpty(string)) {
/*  635 */         this.player.sendMessage((Text)Text.translatable("advMode.setCommand.success", new Object[] { string }));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onUpdateCommandBlockMinecart(UpdateCommandBlockMinecartC2SPacket packet) {
/*  643 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  644 */     if (!this.server.areCommandBlocksEnabled()) {
/*  645 */       this.player.sendMessage((Text)Text.translatable("advMode.notEnabled")); return;
/*  646 */     }  if (!this.player.isCreativeLevelTwoOp()) {
/*  647 */       this.player.sendMessage((Text)Text.translatable("advMode.notAllowed")); return;
/*      */     } 
/*  649 */     CommandBlockExecutor commandBlockExecutor = packet.getMinecartCommandExecutor((World)this.player.getWorld());
/*  650 */     if (commandBlockExecutor != null) {
/*  651 */       commandBlockExecutor.setCommand(packet.getCommand());
/*  652 */       commandBlockExecutor.setTrackOutput(packet.shouldTrackOutput());
/*  653 */       if (!packet.shouldTrackOutput()) {
/*  654 */         commandBlockExecutor.setLastOutput(null);
/*      */       }
/*      */       
/*  657 */       commandBlockExecutor.markDirty();
/*  658 */       this.player.sendMessage((Text)Text.translatable("advMode.setCommand.success", new Object[] { packet.getCommand() }));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPickItemFromBlock(PickItemFromBlockC2SPacket packet) {
/*  665 */     ServerWorld serverWorld = this.player.getWorld();
/*  666 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, serverWorld);
/*  667 */     BlockPos blockPos = packet.pos();
/*  668 */     if (!this.player.canInteractWithBlockAt(blockPos, 1.0D))
/*  669 */       return;  if (!serverWorld.isPosLoaded(blockPos))
/*  670 */       return;  BlockState blockState = serverWorld.getBlockState(blockPos);
/*  671 */     boolean bl = (this.player.isInCreativeMode() && packet.includeData());
/*  672 */     ItemStack itemStack = blockState.getPickStack((WorldView)serverWorld, blockPos, bl);
/*  673 */     if (itemStack.isEmpty())
/*  674 */       return;  if (bl) {
/*  675 */       copyBlockDataToStack(blockState, serverWorld, blockPos, itemStack);
/*      */     }
/*      */     
/*  678 */     onPickItem(itemStack);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void copyBlockDataToStack(BlockState state, ServerWorld world, BlockPos pos, ItemStack stack) {
/*  685 */     BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
/*  686 */     if (blockEntity != null) {
/*  687 */       ErrorReporter.Logging logging = new ErrorReporter.Logging(blockEntity.getReporterContext(), LOGGER); 
/*  688 */       try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/*  689 */         blockEntity.writeComponentlessData((WriteView)nbtWriteView);
/*  690 */         blockEntity.removeFromCopiedStackData((WriteView)nbtWriteView);
/*  691 */         BlockItem.setBlockEntityData(stack, blockEntity.getType(), nbtWriteView);
/*  692 */         stack.applyComponentsFrom(blockEntity.createComponentMap()); logging.close(); }
/*      */       catch (Throwable throwable) { try {
/*      */           logging.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         }  throw throwable; }
/*      */     
/*  699 */     }  } public void onPickItemFromEntity(PickItemFromEntityC2SPacket packet) { ServerWorld serverWorld = this.player.getWorld();
/*  700 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, serverWorld);
/*  701 */     Entity entity = serverWorld.getEntityOrDragonPart(packet.id());
/*  702 */     if (entity == null || !this.player.canInteractWithEntity(entity, 3.0D))
/*  703 */       return;  ItemStack itemStack = entity.getPickBlockStack();
/*  704 */     if (itemStack != null && !itemStack.isEmpty()) {
/*  705 */       onPickItem(itemStack);
/*      */     } }
/*      */ 
/*      */ 
/*      */   
/*      */   private void onPickItem(ItemStack stack) {
/*  711 */     if (!stack.isItemEnabled(this.player.getWorld().getEnabledFeatures()))
/*  712 */       return;  PlayerInventory playerInventory = this.player.getInventory();
/*  713 */     int i = playerInventory.getSlotWithStack(stack);
/*  714 */     if (i != -1) {
/*  715 */       if (PlayerInventory.isValidHotbarIndex(i)) {
/*  716 */         playerInventory.setSelectedSlot(i);
/*      */       } else {
/*  718 */         playerInventory.swapSlotWithHotbar(i);
/*      */       } 
/*  720 */     } else if (this.player.isInCreativeMode()) {
/*  721 */       playerInventory.swapStackWithHotbar(stack);
/*      */     } 
/*      */     
/*  724 */     sendPacket((Packet<?>)new UpdateSelectedSlotS2CPacket(playerInventory.getSelectedSlot()));
/*  725 */     this.player.playerScreenHandler.sendContentUpdates();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onRenameItem(RenameItemC2SPacket packet) {
/*  731 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  732 */     ScreenHandler screenHandler = this.player.currentScreenHandler; if (screenHandler instanceof AnvilScreenHandler) { AnvilScreenHandler anvilScreenHandler = (AnvilScreenHandler)screenHandler;
/*  733 */       if (!anvilScreenHandler.canUse(this.player)) {
/*  734 */         LOGGER.debug("Player {} interacted with invalid menu {}", this.player, anvilScreenHandler);
/*      */         
/*      */         return;
/*      */       } 
/*  738 */       anvilScreenHandler.setNewItemName(packet.getName()); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void onUpdateBeacon(UpdateBeaconC2SPacket packet) {
/*  744 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  745 */     ScreenHandler screenHandler = this.player.currentScreenHandler; if (screenHandler instanceof BeaconScreenHandler) { BeaconScreenHandler beaconScreenHandler = (BeaconScreenHandler)screenHandler;
/*  746 */       if (!this.player.currentScreenHandler.canUse(this.player)) {
/*  747 */         LOGGER.debug("Player {} interacted with invalid menu {}", this.player, this.player.currentScreenHandler);
/*      */         
/*      */         return;
/*      */       } 
/*  751 */       beaconScreenHandler.setEffects(packet.primary(), packet.secondary()); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void onUpdateStructureBlock(UpdateStructureBlockC2SPacket packet) {
/*  757 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  758 */     if (!this.player.isCreativeLevelTwoOp())
/*  759 */       return;  BlockPos blockPos = packet.getPos();
/*  760 */     BlockState blockState = this.player.getWorld().getBlockState(blockPos);
/*  761 */     BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos); if (blockEntity instanceof StructureBlockBlockEntity) { StructureBlockBlockEntity structureBlockBlockEntity = (StructureBlockBlockEntity)blockEntity;
/*  762 */       structureBlockBlockEntity.setMode(packet.getMode());
/*  763 */       structureBlockBlockEntity.setTemplateName(packet.getTemplateName());
/*  764 */       structureBlockBlockEntity.setOffset(packet.getOffset());
/*  765 */       structureBlockBlockEntity.setSize(packet.getSize());
/*  766 */       structureBlockBlockEntity.setMirror(packet.getMirror());
/*  767 */       structureBlockBlockEntity.setRotation(packet.getRotation());
/*  768 */       structureBlockBlockEntity.setMetadata(packet.getMetadata());
/*  769 */       structureBlockBlockEntity.setIgnoreEntities(packet.shouldIgnoreEntities());
/*  770 */       structureBlockBlockEntity.setStrict(packet.isStrict());
/*  771 */       structureBlockBlockEntity.setShowAir(packet.shouldShowAir());
/*  772 */       structureBlockBlockEntity.setShowBoundingBox(packet.shouldShowBoundingBox());
/*  773 */       structureBlockBlockEntity.setIntegrity(packet.getIntegrity());
/*  774 */       structureBlockBlockEntity.setSeed(packet.getSeed());
/*  775 */       if (structureBlockBlockEntity.hasStructureName()) {
/*  776 */         String string = structureBlockBlockEntity.getTemplateName();
/*  777 */         if (packet.getAction() == StructureBlockBlockEntity.Action.SAVE_AREA) {
/*  778 */           if (structureBlockBlockEntity.saveStructure()) {
/*  779 */             this.player.sendMessage((Text)Text.translatable("structure_block.save_success", new Object[] { string }), false);
/*      */           } else {
/*  781 */             this.player.sendMessage((Text)Text.translatable("structure_block.save_failure", new Object[] { string }), false);
/*      */           } 
/*  783 */         } else if (packet.getAction() == StructureBlockBlockEntity.Action.LOAD_AREA) {
/*  784 */           if (!structureBlockBlockEntity.isStructureAvailable()) {
/*  785 */             this.player.sendMessage((Text)Text.translatable("structure_block.load_not_found", new Object[] { string }), false);
/*  786 */           } else if (structureBlockBlockEntity.loadAndTryPlaceStructure(this.player.getWorld())) {
/*  787 */             this.player.sendMessage((Text)Text.translatable("structure_block.load_success", new Object[] { string }), false);
/*      */           } else {
/*  789 */             this.player.sendMessage((Text)Text.translatable("structure_block.load_prepare", new Object[] { string }), false);
/*      */           } 
/*  791 */         } else if (packet.getAction() == StructureBlockBlockEntity.Action.SCAN_AREA) {
/*  792 */           if (structureBlockBlockEntity.detectStructureSize()) {
/*  793 */             this.player.sendMessage((Text)Text.translatable("structure_block.size_success", new Object[] { string }), false);
/*      */           } else {
/*  795 */             this.player.sendMessage((Text)Text.translatable("structure_block.size_failure"), false);
/*      */           } 
/*      */         } 
/*      */       } else {
/*  799 */         this.player.sendMessage((Text)Text.translatable("structure_block.invalid_structure_name", new Object[] { packet.getTemplateName() }), false);
/*      */       } 
/*      */       
/*  802 */       structureBlockBlockEntity.markDirty();
/*  803 */       this.player.getWorld().updateListeners(blockPos, blockState, blockState, 3); }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onSetTestBlock(SetTestBlockC2SPacket packet) {
/*  810 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  811 */     if (!this.player.isCreativeLevelTwoOp())
/*  812 */       return;  BlockPos blockPos = packet.position();
/*  813 */     BlockState blockState = this.player.getWorld().getBlockState(blockPos);
/*  814 */     BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos); if (blockEntity instanceof TestBlockEntity) { TestBlockEntity testBlockEntity = (TestBlockEntity)blockEntity;
/*  815 */       testBlockEntity.setMode(packet.mode());
/*  816 */       testBlockEntity.setMessage(packet.message());
/*  817 */       testBlockEntity.markDirty();
/*  818 */       this.player.getWorld().updateListeners(blockPos, blockState, testBlockEntity.getCachedState(), 3); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void onTestInstanceBlockAction(TestInstanceBlockActionC2SPacket packet) {
/*      */     TestInstanceBlockEntity testInstanceBlockEntity;
/*  825 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  826 */     BlockPos blockPos = packet.pos();
/*  827 */     if (this.player.isCreativeLevelTwoOp()) { BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos); if (blockEntity instanceof TestInstanceBlockEntity) { testInstanceBlockEntity = (TestInstanceBlockEntity)blockEntity; } else { return; }  } else { return; }
/*  828 */      if (packet.action() == TestInstanceBlockActionC2SPacket.Action.QUERY || packet.action() == TestInstanceBlockActionC2SPacket.Action.INIT)
/*      */     { MutableText mutableText;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       Optional<Vec3i> optional2;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  843 */       Registry<TestInstance> registry = this.player.getRegistryManager().getOrThrow(RegistryKeys.TEST_INSTANCE);
/*  844 */       Objects.requireNonNull(registry); Optional<RegistryEntry.Reference<TestInstance>> optional = packet.data().test().flatMap(registry::getOptional);
/*      */       
/*  846 */       if (optional.isPresent()) {
/*  847 */         Text text = ((TestInstance)((RegistryEntry.Reference)optional.get()).value()).getDescription();
/*      */       } else {
/*  849 */         mutableText = Text.translatable("test_instance.description.no_test").formatted(Formatting.RED);
/*      */       } 
/*      */ 
/*      */       
/*  853 */       if (packet.action() == TestInstanceBlockActionC2SPacket.Action.QUERY) {
/*  854 */         optional2 = packet.data().test().flatMap(registryKey -> TestInstanceBlockEntity.getStructureSize(this.player.getWorld(), registryKey));
/*      */       } else {
/*  856 */         optional2 = Optional.empty();
/*      */       } 
/*      */       
/*  859 */       this.connection.send((Packet)new TestInstanceBlockStatusS2CPacket((Text)mutableText, optional2)); }
/*      */     else { testInstanceBlockEntity.setData(packet.data()); if (packet.action() == TestInstanceBlockActionC2SPacket.Action.RESET) { Objects.requireNonNull(this.player); testInstanceBlockEntity.reset(this.player::sendMessage); }
/*      */       else if (packet.action() == TestInstanceBlockActionC2SPacket.Action.SAVE) { Objects.requireNonNull(this.player); testInstanceBlockEntity.saveStructure(this.player::sendMessage); }
/*      */       else if (packet.action() == TestInstanceBlockActionC2SPacket.Action.EXPORT) { Objects.requireNonNull(this.player); testInstanceBlockEntity.export(this.player::sendMessage); }
/*      */       else if (packet.action() == TestInstanceBlockActionC2SPacket.Action.RUN)
/*      */       { Objects.requireNonNull(this.player); testInstanceBlockEntity.start(this.player::sendMessage); }
/*      */        BlockState blockState = this.player.getWorld().getBlockState(blockPos); this.player.getWorld().updateListeners(blockPos, Blocks.AIR.getDefaultState(), blockState, 3); }
/*  866 */      } public void onUpdateJigsaw(UpdateJigsawC2SPacket packet) { NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  867 */     if (!this.player.isCreativeLevelTwoOp())
/*  868 */       return;  BlockPos blockPos = packet.getPos();
/*  869 */     BlockState blockState = this.player.getWorld().getBlockState(blockPos);
/*  870 */     BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos); if (blockEntity instanceof JigsawBlockEntity) { JigsawBlockEntity jigsawBlockEntity = (JigsawBlockEntity)blockEntity;
/*  871 */       jigsawBlockEntity.setName(packet.getName());
/*  872 */       jigsawBlockEntity.setTarget(packet.getTarget());
/*  873 */       jigsawBlockEntity.setPool(RegistryKey.of(RegistryKeys.TEMPLATE_POOL, packet.getPool()));
/*  874 */       jigsawBlockEntity.setFinalState(packet.getFinalState());
/*  875 */       jigsawBlockEntity.setJoint(packet.getJointType());
/*  876 */       jigsawBlockEntity.setPlacementPriority(packet.getPlacementPriority());
/*  877 */       jigsawBlockEntity.setSelectionPriority(packet.getSelectionPriority());
/*  878 */       jigsawBlockEntity.markDirty();
/*  879 */       this.player.getWorld().updateListeners(blockPos, blockState, blockState, 3); }
/*      */      }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onJigsawGenerating(JigsawGeneratingC2SPacket packet) {
/*  886 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  887 */     if (!this.player.isCreativeLevelTwoOp())
/*  888 */       return;  BlockPos blockPos = packet.getPos();
/*  889 */     BlockEntity blockEntity = this.player.getWorld().getBlockEntity(blockPos); if (blockEntity instanceof JigsawBlockEntity) { JigsawBlockEntity jigsawBlockEntity = (JigsawBlockEntity)blockEntity;
/*  890 */       jigsawBlockEntity.generate(this.player.getWorld(), packet.getMaxDepth(), packet.shouldKeepJigsaws()); }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onSelectMerchantTrade(SelectMerchantTradeC2SPacket packet) {
/*  897 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  898 */     int i = packet.getTradeId();
/*  899 */     ScreenHandler screenHandler = this.player.currentScreenHandler; if (screenHandler instanceof MerchantScreenHandler) { MerchantScreenHandler merchantScreenHandler = (MerchantScreenHandler)screenHandler;
/*  900 */       if (!merchantScreenHandler.canUse(this.player)) {
/*  901 */         LOGGER.debug("Player {} interacted with invalid menu {}", this.player, merchantScreenHandler);
/*      */         
/*      */         return;
/*      */       } 
/*  905 */       merchantScreenHandler.setRecipeIndex(i);
/*  906 */       merchantScreenHandler.switchTo(i); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBookUpdate(BookUpdateC2SPacket packet) {
/*  912 */     int i = packet.slot();
/*  913 */     if (!PlayerInventory.isValidHotbarIndex(i) && i != 40)
/*  914 */       return;  List<String> list = Lists.newArrayList();
/*  915 */     Optional<String> optional = packet.title();
/*  916 */     Objects.requireNonNull(list); optional.ifPresent(list::add);
/*  917 */     list.addAll(packet.pages());
/*      */ 
/*      */     
/*  920 */     Consumer<List<FilteredMessage>> consumer = optional.isPresent() ? (texts -> addBook(texts.get(0), texts.subList(1, texts.size()), i)) : (texts -> updateBookContent(texts, i));
/*  921 */     filterTexts(list).thenAcceptAsync(consumer, (Executor)this.server);
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateBookContent(List<FilteredMessage> pages, int slotId) {
/*  926 */     ItemStack itemStack = this.player.getInventory().getStack(slotId);
/*  927 */     if (!itemStack.contains(DataComponentTypes.WRITABLE_BOOK_CONTENT))
/*  928 */       return;  List<RawFilteredPair<String>> list = pages.stream().map(this::toRawFilteredPair).toList();
/*  929 */     itemStack.set(DataComponentTypes.WRITABLE_BOOK_CONTENT, new WritableBookContentComponent(list));
/*      */   }
/*      */ 
/*      */   
/*      */   private void addBook(FilteredMessage title, List<FilteredMessage> pages, int slotId) {
/*  934 */     ItemStack itemStack = this.player.getInventory().getStack(slotId);
/*  935 */     if (!itemStack.contains(DataComponentTypes.WRITABLE_BOOK_CONTENT))
/*  936 */       return;  ItemStack itemStack2 = itemStack.withItem((ItemConvertible)Items.WRITTEN_BOOK);
/*  937 */     itemStack2.remove(DataComponentTypes.WRITABLE_BOOK_CONTENT);
/*  938 */     List<RawFilteredPair<Text>> list = pages.stream().map(page -> toRawFilteredPair(page).map(Text::literal)).toList();
/*  939 */     itemStack2.set(DataComponentTypes.WRITTEN_BOOK_CONTENT, new WrittenBookContentComponent(
/*  940 */           toRawFilteredPair(title), this.player.getName().getString(), 0, list, true));
/*      */     
/*  942 */     this.player.getInventory().setStack(slotId, itemStack2);
/*      */   }
/*      */ 
/*      */   
/*      */   private RawFilteredPair<String> toRawFilteredPair(FilteredMessage message) {
/*  947 */     return this.player.shouldFilterText() ? RawFilteredPair.of(message.getString()) : RawFilteredPair.of(message);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onQueryEntityNbt(QueryEntityNbtC2SPacket packet) {
/*  952 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  953 */     if (!this.player.hasPermissionLevel(2))
/*  954 */       return;  Entity entity = this.player.getWorld().getEntityById(packet.getEntityId());
/*  955 */     if (entity != null) {
/*  956 */       ErrorReporter.Logging logging = new ErrorReporter.Logging(entity.getErrorReporterContext(), LOGGER); try {
/*  957 */         NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/*  958 */         entity.writeData((WriteView)nbtWriteView);
/*  959 */         NbtCompound nbtCompound = nbtWriteView.getNbt();
/*  960 */         sendPacket((Packet<?>)new NbtQueryResponseS2CPacket(packet.getTransactionId(), nbtCompound)); logging.close();
/*      */       } catch (Throwable throwable) {
/*      */         try {
/*      */           logging.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         }  throw throwable;
/*      */       } 
/*  968 */     }  } public void onSlotChangedState(SlotChangedStateC2SPacket packet) { NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  969 */     if (this.player.isSpectator() || packet.screenHandlerId() != this.player.currentScreenHandler.syncId)
/*  970 */       return;  ScreenHandler screenHandler = this.player.currentScreenHandler; if (screenHandler instanceof CrafterScreenHandler) { CrafterScreenHandler crafterScreenHandler = (CrafterScreenHandler)screenHandler;
/*  971 */       Inventory inventory = crafterScreenHandler.getInputInventory(); if (inventory instanceof CrafterBlockEntity) { CrafterBlockEntity crafterBlockEntity = (CrafterBlockEntity)inventory;
/*  972 */         crafterBlockEntity.setSlotEnabled(packet.slotId(), packet.newState()); }
/*      */        }
/*      */      }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onQueryBlockNbt(QueryBlockNbtC2SPacket packet) {
/*  979 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  980 */     if (!this.player.hasPermissionLevel(2))
/*  981 */       return;  BlockEntity blockEntity = this.player.getWorld().getBlockEntity(packet.getPos());
/*  982 */     NbtCompound nbtCompound = (blockEntity != null) ? blockEntity.createNbt((RegistryWrapper.WrapperLookup)this.player.getRegistryManager()) : null;
/*  983 */     sendPacket((Packet<?>)new NbtQueryResponseS2CPacket(packet.getTransactionId(), nbtCompound));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerMove(PlayerMoveC2SPacket packet) {
/*  989 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/*  990 */     if (isMovementInvalid(packet.getX(0.0D), packet.getY(0.0D), packet.getZ(0.0D), packet.getYaw(0.0F), packet.getPitch(0.0F))) {
/*  991 */       disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_player_movement")); return;
/*      */     } 
/*  993 */     ServerWorld serverWorld = this.player.getWorld();
/*  994 */     if (this.player.notInAnyWorld)
/*  995 */       return;  if (this.ticks == 0) {
/*  996 */       syncWithPlayerPosition();
/*      */     }
/*      */     
/*  999 */     if (!this.player.isLoaded())
/* 1000 */       return;  float f = MathHelper.wrapDegrees(packet.getYaw(this.player.getYaw()));
/* 1001 */     float g = MathHelper.wrapDegrees(packet.getPitch(this.player.getPitch()));
/* 1002 */     if (handlePendingTeleport()) {
/* 1003 */       this.player.setAngles(f, g); return;
/*      */     } 
/* 1005 */     double d = clampHorizontal(packet.getX(this.player.getX()));
/* 1006 */     double e = clampVertical(packet.getY(this.player.getY()));
/* 1007 */     double h = clampHorizontal(packet.getZ(this.player.getZ()));
/* 1008 */     if (this.player.hasVehicle()) {
/* 1009 */       this.player.updatePositionAndAngles(this.player.getX(), this.player.getY(), this.player.getZ(), f, g);
/* 1010 */       this.player.getWorld().getChunkManager().updatePosition(this.player); return;
/*      */     } 
/* 1012 */     double i = this.player.getX();
/* 1013 */     double j = this.player.getY();
/* 1014 */     double k = this.player.getZ();
/* 1015 */     double l = d - this.lastTickX;
/* 1016 */     double m = e - this.lastTickY;
/* 1017 */     double n = h - this.lastTickZ;
/* 1018 */     double o = this.player.getVelocity().lengthSquared();
/* 1019 */     double p = l * l + m * m + n * n;
/* 1020 */     if (this.player.isSleeping()) {
/* 1021 */       if (p > 1.0D)
/* 1022 */         requestTeleport(this.player.getX(), this.player.getY(), this.player.getZ(), f, g); 
/*      */       return;
/*      */     } 
/* 1025 */     boolean bl = this.player.isGliding();
/* 1026 */     if (serverWorld.getTickManager().shouldTick()) {
/* 1027 */       this.movePacketsCount++;
/* 1028 */       int q = this.movePacketsCount - this.lastTickMovePacketsCount;
/* 1029 */       if (q > 5) {
/* 1030 */         LOGGER.debug("{} is sending move packets too frequently ({} packets since last tick)", this.player.getName().getString(), Integer.valueOf(q));
/* 1031 */         q = 1;
/*      */       } 
/*      */       
/* 1034 */       if (shouldCheckMovement(bl)) {
/* 1035 */         float r = bl ? 300.0F : 100.0F;
/* 1036 */         if (p - o > (r * q)) {
/* 1037 */           LOGGER.warn("{} moved too quickly! {},{},{}", new Object[] { this.player.getName().getString(), Double.valueOf(l), Double.valueOf(m), Double.valueOf(n) });
/* 1038 */           requestTeleport(this.player.getX(), this.player.getY(), this.player.getZ(), this.player.getYaw(), this.player.getPitch());
/*      */           
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     } 
/* 1044 */     Box box = this.player.getBoundingBox();
/* 1045 */     l = d - this.updatedX;
/* 1046 */     m = e - this.updatedY;
/* 1047 */     n = h - this.updatedZ;
/* 1048 */     boolean bl2 = (m > 0.0D);
/* 1049 */     if (this.player.isOnGround() && !packet.isOnGround() && bl2) {
/* 1050 */       this.player.jump();
/*      */     }
/*      */     
/* 1053 */     boolean bl3 = this.player.groundCollision;
/* 1054 */     this.player.move(MovementType.PLAYER, new Vec3d(l, m, n));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1074 */     double s = m;
/*      */ 
/*      */     
/*      */     l = d - this.player.getX();
/*      */ 
/*      */     
/*      */     m = e - this.player.getY();
/*      */ 
/*      */     
/*      */     if (m > -0.5D || m < 0.5D) {
/*      */       m = 0.0D;
/*      */     }
/*      */     
/*      */     n = h - this.player.getZ();
/*      */     
/*      */     p = l * l + m * m + n * n;
/*      */     
/*      */     boolean bl4 = false;
/*      */     
/*      */     if (!this.player.isInTeleportationState() && p > 0.0625D && !this.player.isSleeping() && !this.player.isCreative() && !this.player.isSpectator()) {
/*      */       bl4 = true;
/*      */       
/*      */       LOGGER.warn("{} moved wrongly!", this.player.getName().getString());
/*      */     } 
/*      */     
/*      */     if (!this.player.noClip && !this.player.isSleeping())
/*      */       if ((bl4 && serverWorld.isSpaceEmpty((Entity)this.player, box)) || isEntityNotCollidingWithBlocks((WorldView)serverWorld, (Entity)this.player, box, d, e, h)) {
/* 1101 */         requestTeleport(i, j, k, f, g);
/* 1102 */         this.player.handleFall(this.player.getX() - i, this.player.getY() - j, this.player.getZ() - k, packet.isOnGround());
/* 1103 */         this.player.popQueuedCollisionCheck(); return;
/*      */       }   this.player.updatePositionAndAngles(d, e, h, f, g); boolean bl5 = this.player.isUsingRiptide(); this.floating = (s >= -0.03125D && !bl3 && !this.player.isSpectator() && !this.server.isFlightEnabled() && !(this.player.getAbilities()).allowFlying && !this.player.hasStatusEffect(StatusEffects.LEVITATION) && !bl && !bl5 && isEntityOnAir((Entity)this.player)); this.player.getWorld().getChunkManager().updatePosition(this.player); Vec3d vec3d = new Vec3d(this.player.getX() - i, this.player.getY() - j, this.player.getZ() - k); this.player.setMovement(packet.isOnGround(), packet.horizontalCollision(), vec3d);
/*      */     this.player.handleFall(vec3d.x, vec3d.y, vec3d.z, packet.isOnGround());
/*      */     handleMovement(vec3d);
/*      */     if (bl2)
/*      */       this.player.onLanding(); 
/*      */     if (packet.isOnGround() || this.player.hasLandedInFluid() || this.player.isClimbing() || this.player.isSpectator() || bl || bl5)
/*      */       this.player.tryClearCurrentExplosion(); 
/*      */     this.player.increaseTravelMotionStats(this.player.getX() - i, this.player.getY() - j, this.player.getZ() - k);
/*      */     this.updatedX = this.player.getX();
/*      */     this.updatedY = this.player.getY();
/* 1114 */     this.updatedZ = this.player.getZ(); } private boolean shouldCheckMovement(boolean elytra) { if (isHost())
/* 1115 */       return false; 
/* 1116 */     if (this.player.isInTeleportationState()) {
/* 1117 */       return false;
/*      */     }
/* 1119 */     GameRules gameRules = this.player.getWorld().getGameRules();
/* 1120 */     return gameRules.getBoolean(GameRules.DISABLE_PLAYER_MOVEMENT_CHECK) ? false : (!(elytra && gameRules.getBoolean(GameRules.DISABLE_ELYTRA_MOVEMENT_CHECK))); }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean handlePendingTeleport() {
/* 1125 */     if (this.requestedTeleportPos != null) {
/* 1126 */       if (this.ticks - this.lastTeleportCheckTicks > 20) {
/* 1127 */         this.lastTeleportCheckTicks = this.ticks;
/* 1128 */         requestTeleport(this.requestedTeleportPos.x, this.requestedTeleportPos.y, this.requestedTeleportPos.z, this.player.getYaw(), this.player.getPitch());
/*      */       } 
/*      */       
/* 1131 */       return true;
/*      */     } 
/* 1133 */     this.lastTeleportCheckTicks = this.ticks;
/* 1134 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean isEntityNotCollidingWithBlocks(WorldView world, Entity entity, Box box, double newX, double newY, double newZ) {
/* 1139 */     Box box2 = entity.getBoundingBox().offset(newX - entity.getX(), newY - entity.getY(), newZ - entity.getZ());
/* 1140 */     Iterable<VoxelShape> iterable = world.getCollisions(entity, box2.contract(9.999999747378752E-6D), box.getHorizontalCenter());
/* 1141 */     VoxelShape voxelShape = VoxelShapes.cuboid(box.contract(9.999999747378752E-6D));
/*      */     
/* 1143 */     for (VoxelShape voxelShape2 : iterable) {
/* 1144 */       if (!VoxelShapes.matchesAnywhere(voxelShape2, voxelShape, BooleanBiFunction.AND)) {
/* 1145 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1149 */     return false;
/*      */   }
/*      */   
/*      */   public void requestTeleport(double x, double y, double z, float yaw, float pitch) {
/* 1153 */     requestTeleport(new PlayerPosition(new Vec3d(x, y, z), Vec3d.ZERO, yaw, pitch), Collections.emptySet());
/*      */   }
/*      */   
/*      */   public void requestTeleport(PlayerPosition pos, Set<PositionFlag> flags) {
/* 1157 */     this.lastTeleportCheckTicks = this.ticks;
/* 1158 */     if (++this.requestedTeleportId == Integer.MAX_VALUE) {
/* 1159 */       this.requestedTeleportId = 0;
/*      */     }
/*      */     
/* 1162 */     this.player.setPosition(pos, flags);
/* 1163 */     this.requestedTeleportPos = this.player.getPos();
/* 1164 */     sendPacket((Packet<?>)PlayerPositionLookS2CPacket.of(this.requestedTeleportId, pos, flags));
/*      */   }
/*      */ 
/*      */   
/*      */   public void onPlayerAction(PlayerActionC2SPacket packet) {
/* 1169 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1170 */     if (!this.player.isLoaded())
/* 1171 */       return;  BlockPos blockPos = packet.getPos();
/* 1172 */     this.player.updateLastActionTime();
/* 1173 */     PlayerActionC2SPacket.Action action = packet.getAction();
/* 1174 */     switch (null.field_28965[action.ordinal()]) {
/*      */       case 1:
/* 1176 */         if (!this.player.isSpectator()) {
/* 1177 */           ItemStack itemStack = this.player.getStackInHand(Hand.OFF_HAND);
/* 1178 */           this.player.setStackInHand(Hand.OFF_HAND, this.player.getStackInHand(Hand.MAIN_HAND));
/* 1179 */           this.player.setStackInHand(Hand.MAIN_HAND, itemStack);
/* 1180 */           this.player.clearActiveItem();
/*      */         } 
/*      */         return;
/*      */       
/*      */       case 2:
/* 1185 */         if (!this.player.isSpectator()) {
/* 1186 */           this.player.dropSelectedItem(false);
/*      */         }
/*      */         return;
/*      */       
/*      */       case 3:
/* 1191 */         if (!this.player.isSpectator()) {
/* 1192 */           this.player.dropSelectedItem(true);
/*      */         }
/*      */         return;
/*      */       
/*      */       case 4:
/* 1197 */         this.player.stopUsingItem();
/*      */         return;
/*      */       case 5:
/*      */       case 6:
/*      */       case 7:
/* 1202 */         this.player.interactionManager.processBlockBreakingAction(blockPos, action, packet.getDirection(), this.player.getWorld().getTopYInclusive(), packet.getSequence());
/*      */ 
/*      */         
/* 1205 */         updateSequence(packet.getSequence());
/*      */         return;
/*      */     } 
/* 1208 */     throw new IllegalArgumentException("Invalid player action");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean canPlace(ServerPlayerEntity player, ItemStack stack) {
/* 1219 */     if (stack.isEmpty()) {
/* 1220 */       return false;
/*      */     }
/* 1222 */     Item item = stack.getItem();
/* 1223 */     return ((item instanceof BlockItem || item instanceof net.minecraft.item.BucketItem) && !player.getItemCooldownManager().isCoolingDown(stack));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerInteractBlock(PlayerInteractBlockC2SPacket packet) {
/* 1229 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1230 */     if (!this.player.isLoaded())
/* 1231 */       return;  updateSequence(packet.getSequence());
/* 1232 */     ServerWorld serverWorld = this.player.getWorld();
/* 1233 */     Hand hand = packet.getHand();
/* 1234 */     ItemStack itemStack = this.player.getStackInHand(hand);
/* 1235 */     if (!itemStack.isItemEnabled(serverWorld.getEnabledFeatures()))
/* 1236 */       return;  BlockHitResult blockHitResult = packet.getBlockHitResult();
/* 1237 */     Vec3d vec3d = blockHitResult.getPos();
/* 1238 */     BlockPos blockPos = blockHitResult.getBlockPos();
/* 1239 */     if (!this.player.canInteractWithBlockAt(blockPos, 1.0D))
/* 1240 */       return;  Vec3d vec3d2 = vec3d.subtract(Vec3d.ofCenter((Vec3i)blockPos));
/* 1241 */     double d = 1.0000001D;
/* 1242 */     if (Math.abs(vec3d2.getX()) >= 1.0000001D || Math.abs(vec3d2.getY()) >= 1.0000001D || Math.abs(vec3d2.getZ()) >= 1.0000001D) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1268 */       LOGGER.warn("Rejecting UseItemOnPacket from {}: Location {} too far away from hit block {}.", new Object[] { this.player.getGameProfile().getName(), vec3d, blockPos }); return;
/*      */     }  Direction direction = blockHitResult.getSide(); this.player.updateLastActionTime(); int i = this.player.getWorld().getTopYInclusive(); if (blockPos.getY() <= i) { if (this.requestedTeleportPos == null && serverWorld.canEntityModifyAt((Entity)this.player, blockPos)) { ActionResult actionResult = this.player.interactionManager.interactBlock(this.player, (World)serverWorld, itemStack, hand, blockHitResult); if (actionResult.isAccepted())
/*      */           Criteria.ANY_BLOCK_USE.trigger(this.player, blockHitResult.getBlockPos(), itemStack.copy());  if (direction == Direction.UP && !actionResult.isAccepted() && blockPos.getY() >= i && canPlace(this.player, itemStack)) { MutableText mutableText = Text.translatable("build.tooHigh", new Object[] { Integer.valueOf(i) }).formatted(Formatting.RED); this.player.sendMessageToClient((Text)mutableText, true); }
/*      */         else if (actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult; if (success.swingSource() == ActionResult.SwingSource.SERVER)
/*      */             this.player.swingHand(hand, true);  }
/*      */          }
/*      */        }
/*      */     else
/*      */     { MutableText mutableText = Text.translatable("build.tooHigh", new Object[] { Integer.valueOf(i) }).formatted(Formatting.RED); this.player.sendMessageToClient((Text)mutableText, true); }
/* 1277 */      sendPacket((Packet<?>)new BlockUpdateS2CPacket((BlockView)serverWorld, blockPos)); sendPacket((Packet<?>)new BlockUpdateS2CPacket((BlockView)serverWorld, blockPos.offset(direction))); } public void onPlayerInteractItem(PlayerInteractItemC2SPacket packet) { NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1278 */     if (!this.player.isLoaded())
/* 1279 */       return;  updateSequence(packet.getSequence());
/* 1280 */     ServerWorld serverWorld = this.player.getWorld();
/* 1281 */     Hand hand = packet.getHand();
/* 1282 */     ItemStack itemStack = this.player.getStackInHand(hand);
/* 1283 */     this.player.updateLastActionTime();
/* 1284 */     if (itemStack.isEmpty() || !itemStack.isItemEnabled(serverWorld.getEnabledFeatures()))
/* 1285 */       return;  float f = MathHelper.wrapDegrees(packet.getYaw());
/* 1286 */     float g = MathHelper.wrapDegrees(packet.getPitch());
/* 1287 */     if (g != this.player.getPitch() || f != this.player.getYaw()) {
/* 1288 */       this.player.setAngles(f, g);
/*      */     }
/*      */     
/* 1291 */     ActionResult actionResult = this.player.interactionManager.interactItem(this.player, (World)serverWorld, itemStack, hand); if (actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult; if (success.swingSource() == ActionResult.SwingSource.SERVER)
/*      */       {
/* 1293 */         this.player.swingHand(hand, true);
/*      */       } }
/*      */      }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onSpectatorTeleport(SpectatorTeleportC2SPacket packet) {
/* 1301 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1302 */     if (this.player.isSpectator()) {
/* 1303 */       for (ServerWorld serverWorld : this.server.getWorlds()) {
/* 1304 */         Entity entity = packet.getTarget(serverWorld);
/* 1305 */         if (entity != null) {
/* 1306 */           this.player.teleport(serverWorld, entity.getX(), entity.getY(), entity.getZ(), Set.of(), entity.getYaw(), entity.getPitch(), true);
/*      */           return;
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBoatPaddleState(BoatPaddleStateC2SPacket packet) {
/* 1315 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1316 */     Entity entity = this.player.getControllingVehicle(); if (entity instanceof AbstractBoatEntity) { AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)entity;
/* 1317 */       abstractBoatEntity.setPaddlesMoving(packet.isLeftPaddling(), packet.isRightPaddling()); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public void onDisconnected(DisconnectionInfo info) {
/* 1323 */     LOGGER.info("{} lost connection: {}", this.player.getName().getString(), info.reason().getString());
/* 1324 */     cleanUp();
/* 1325 */     super.onDisconnected(info);
/*      */   }
/*      */   
/*      */   private void cleanUp() {
/* 1329 */     this.messageChainTaskQueue.close();
/* 1330 */     this.server.forcePlayerSampleUpdate();
/* 1331 */     this.server.getPlayerManager().broadcast((Text)Text.translatable("multiplayer.player.left", new Object[] { this.player.getDisplayName() }).formatted(Formatting.YELLOW), false);
/* 1332 */     this.player.onDisconnect();
/* 1333 */     this.server.getPlayerManager().remove(this.player);
/* 1334 */     this.player.getTextStream().onDisconnect();
/*      */   }
/*      */   
/*      */   public void updateSequence(int sequence) {
/* 1338 */     if (sequence < 0) {
/* 1339 */       throw new IllegalArgumentException("Expected packet sequence nr >= 0");
/*      */     }
/* 1341 */     this.sequence = Math.max(sequence, this.sequence);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onUpdateSelectedSlot(UpdateSelectedSlotC2SPacket packet) {
/* 1347 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1348 */     if (packet.getSelectedSlot() < 0 || packet.getSelectedSlot() >= PlayerInventory.getHotbarSize()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1356 */       LOGGER.warn("{} tried to set an invalid carried item", this.player.getName().getString());
/*      */       return;
/*      */     } 
/*      */     if (this.player.getInventory().getSelectedSlot() != packet.getSelectedSlot() && this.player.getActiveHand() == Hand.MAIN_HAND)
/*      */       this.player.clearActiveItem(); 
/*      */     this.player.getInventory().setSelectedSlot(packet.getSelectedSlot());
/* 1362 */     this.player.updateLastActionTime(); } public void onChatMessage(ChatMessageC2SPacket packet) { Optional<LastSeenMessageList> optional = validateAcknowledgment(packet.acknowledgment());
/* 1363 */     if (optional.isEmpty())
/* 1364 */       return;  validateMessage(packet.chatMessage(), () -> {
/*      */           SignedMessage signedMessage;
/*      */           try {
/*      */             signedMessage = getSignedMessage(chatMessageC2SPacket, optional.get());
/* 1368 */           } catch (net.minecraft.network.message.MessageChain.MessageChainException messageChainException) {
/*      */             handleMessageChainException(messageChainException);
/*      */             return;
/*      */           } 
/*      */           CompletableFuture<FilteredMessage> completableFuture = filterText(signedMessage.getSignedContent());
/*      */           Text text = this.server.getMessageDecorator().decorate(this.player, signedMessage.getContent());
/*      */           this.messageChainTaskQueue.append(completableFuture, ());
/*      */         }); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onCommandExecution(CommandExecutionC2SPacket packet) {
/* 1385 */     validateMessage(packet.command(), () -> {
/*      */           executeCommand(commandExecutionC2SPacket.command());
/*      */           checkForSpam();
/*      */         });
/*      */   }
/*      */   
/*      */   private void executeCommand(String command) {
/* 1392 */     ParseResults<ServerCommandSource> parseResults = parse(command);
/* 1393 */     if (this.server.shouldEnforceSecureProfile() && SignedArgumentList.isNotEmpty(parseResults)) {
/* 1394 */       LOGGER.error("Received unsigned command packet from {}, but the command requires signable arguments: {}", this.player.getGameProfile().getName(), command);
/* 1395 */       this.player.sendMessage(INVALID_COMMAND_SIGNATURE_TEXT); return;
/*      */     } 
/* 1397 */     this.server.getCommandManager().execute(parseResults, command);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onChatCommandSigned(ChatCommandSignedC2SPacket packet) {
/* 1403 */     Optional<LastSeenMessageList> optional = validateAcknowledgment(packet.lastSeenMessages());
/* 1404 */     if (optional.isEmpty())
/* 1405 */       return;  validateMessage(packet.command(), () -> {
/*      */           handleCommandExecution(chatCommandSignedC2SPacket, optional.get());
/*      */           checkForSpam();
/*      */         });
/*      */   }
/*      */   
/*      */   private void handleCommandExecution(ChatCommandSignedC2SPacket packet, LastSeenMessageList lastSeenMessages) {
/*      */     Map<String, SignedMessage> map;
/* 1413 */     ParseResults<ServerCommandSource> parseResults = parse(packet.command());
/*      */ 
/*      */     
/*      */     try {
/* 1417 */       map = collectArgumentMessages(packet, SignedArgumentList.of(parseResults), lastSeenMessages);
/* 1418 */     } catch (net.minecraft.network.message.MessageChain.MessageChainException messageChainException) {
/* 1419 */       handleMessageChainException(messageChainException);
/*      */       
/*      */       return;
/*      */     } 
/* 1423 */     SignedCommandArguments.Impl impl = new SignedCommandArguments.Impl(map);
/* 1424 */     parseResults = CommandManager.withCommandSource(parseResults, source -> source.withSignedArguments(signedCommandArguments, (FutureQueue)this.messageChainTaskQueue));
/* 1425 */     this.server.getCommandManager().execute(parseResults, packet.command());
/*      */   }
/*      */   
/*      */   private void handleMessageChainException(MessageChain.MessageChainException exception) {
/* 1429 */     LOGGER.warn("Failed to update secure chat state for {}: '{}'", this.player.getGameProfile().getName(), exception.getMessageText().getString());
/* 1430 */     this.player.sendMessage((Text)exception.getMessageText().copy().formatted(Formatting.RED));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private <S> Map<String, SignedMessage> collectArgumentMessages(ChatCommandSignedC2SPacket packet, SignedArgumentList<S> arguments, LastSeenMessageList lastSeenMessages) throws MessageChain.MessageChainException {
/* 1439 */     List<ArgumentSignatureDataMap.Entry> list = packet.argumentSignatures().entries();
/* 1440 */     List<SignedArgumentList.ParsedArgument<S>> list2 = arguments.arguments();
/* 1441 */     if (list.isEmpty()) {
/* 1442 */       return toUnsignedSignatures(list2);
/*      */     }
/* 1444 */     Object2ObjectOpenHashMap<String, SignedMessage> object2ObjectOpenHashMap = new Object2ObjectOpenHashMap();
/*      */     
/* 1446 */     for (ArgumentSignatureDataMap.Entry entry : list) {
/* 1447 */       SignedArgumentList.ParsedArgument<S> parsedArgument = arguments.get(entry.name());
/* 1448 */       if (parsedArgument == null) {
/* 1449 */         this.messageUnpacker.setChainBroken();
/* 1450 */         throw createInvalidCommandSignatureException(packet.command(), list, list2);
/*      */       } 
/*      */       
/* 1453 */       MessageBody messageBody = new MessageBody(parsedArgument.value(), packet.timestamp(), packet.salt(), lastSeenMessages);
/* 1454 */       object2ObjectOpenHashMap.put(parsedArgument.getNodeName(), this.messageUnpacker.unpack(entry.signature(), messageBody));
/*      */     } 
/*      */     
/* 1457 */     for (SignedArgumentList.ParsedArgument<S> parsedArgument2 : list2) {
/* 1458 */       if (!object2ObjectOpenHashMap.containsKey(parsedArgument2.getNodeName())) {
/* 1459 */         throw createInvalidCommandSignatureException(packet.command(), list, list2);
/*      */       }
/*      */     } 
/*      */     
/* 1463 */     return (Map<String, SignedMessage>)object2ObjectOpenHashMap;
/*      */   }
/*      */ 
/*      */   
/*      */   private <S> Map<String, SignedMessage> toUnsignedSignatures(List<SignedArgumentList.ParsedArgument<S>> arguments) throws MessageChain.MessageChainException {
/* 1468 */     Map<String, SignedMessage> map = new HashMap<>();
/*      */     
/* 1470 */     for (SignedArgumentList.ParsedArgument<S> parsedArgument : arguments) {
/* 1471 */       MessageBody messageBody = MessageBody.ofUnsigned(parsedArgument.value());
/* 1472 */       map.put(parsedArgument.getNodeName(), this.messageUnpacker.unpack(null, messageBody));
/*      */     } 
/*      */     
/* 1475 */     return map;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static <S> MessageChain.MessageChainException createInvalidCommandSignatureException(String command, List<ArgumentSignatureDataMap.Entry> actual, List<SignedArgumentList.ParsedArgument<S>> expected) {
/* 1481 */     String string = actual.stream().map(ArgumentSignatureDataMap.Entry::name).collect(Collectors.joining(", "));
/* 1482 */     String string2 = expected.stream().map(SignedArgumentList.ParsedArgument::getNodeName).collect(Collectors.joining(", "));
/* 1483 */     LOGGER.error("Signed command mismatch between server and client ('{}'): got [{}] from client, but expected [{}]", new Object[] { command, string, string2 });
/* 1484 */     return new MessageChain.MessageChainException(INVALID_COMMAND_SIGNATURE_TEXT);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ParseResults<ServerCommandSource> parse(String command) {
/* 1493 */     CommandDispatcher<ServerCommandSource> commandDispatcher = this.server.getCommandManager().getDispatcher();
/* 1494 */     return commandDispatcher.parse(command, this.player.getCommandSource());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void validateMessage(String message, Runnable callback) {
/* 1505 */     if (hasIllegalCharacter(message)) {
/* 1506 */       disconnect((Text)Text.translatable("multiplayer.disconnect.illegal_characters")); return;
/* 1507 */     }  if (this.player.getClientChatVisibility() == ChatVisibility.HIDDEN) {
/* 1508 */       sendPacket((Packet<?>)new GameMessageS2CPacket((Text)Text.translatable("chat.disabled.options").formatted(Formatting.RED), false)); return;
/*      */     } 
/* 1510 */     this.player.updateLastActionTime();
/* 1511 */     this.server.execute(callback);
/*      */   }
/*      */ 
/*      */   
/*      */   private Optional<LastSeenMessageList> validateAcknowledgment(LastSeenMessageList.Acknowledgment acknowledgment) {
/* 1516 */     synchronized (this.acknowledgmentValidator) {
/*      */ 
/*      */       
/* 1519 */       LastSeenMessageList lastSeenMessageList = this.acknowledgmentValidator.validate(acknowledgment);
/* 1520 */       return Optional.of(lastSeenMessageList);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean hasIllegalCharacter(String message) {
/* 1537 */     for (int i = 0; i < message.length(); i++) {
/* 1538 */       if (!StringHelper.isValidChar(message.charAt(i))) {
/* 1539 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1543 */     return false;
/*      */   }
/*      */   
/*      */   private SignedMessage getSignedMessage(ChatMessageC2SPacket packet, LastSeenMessageList lastSeenMessages) throws MessageChain.MessageChainException {
/* 1547 */     MessageBody messageBody = new MessageBody(packet.chatMessage(), packet.timestamp(), packet.salt(), lastSeenMessages);
/* 1548 */     return this.messageUnpacker.unpack(packet.signature(), messageBody);
/*      */   }
/*      */   
/*      */   private void handleDecoratedMessage(SignedMessage message) {
/* 1552 */     this.server.getPlayerManager().broadcast(message, this.player, MessageType.params(MessageType.CHAT, (Entity)this.player));
/* 1553 */     checkForSpam();
/*      */   }
/*      */   
/*      */   private void checkForSpam() {
/* 1557 */     this.messageCooldown.increment();
/* 1558 */     if (!this.messageCooldown.canUse() && !this.server.getPlayerManager().isOperator(this.player.getGameProfile()) && !this.server.isHost(this.player.getGameProfile()))
/*      */     {
/*      */       
/* 1561 */       disconnect((Text)Text.translatable("disconnect.spam"));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onMessageAcknowledgment(MessageAcknowledgmentC2SPacket packet) {
/* 1567 */     synchronized (this.acknowledgmentValidator) {
/*      */       try {
/* 1569 */         this.acknowledgmentValidator.removeUntil(packet.offset());
/* 1570 */       } catch (net.minecraft.network.message.AcknowledgmentValidator.ValidationException validationException) {
/* 1571 */         LOGGER.error("Failed to validate message acknowledgement offset from {}: {}", this.player.getName().getString(), validationException.getMessage());
/* 1572 */         disconnect(CHAT_VALIDATION_FAILED_TEXT);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHandSwing(HandSwingC2SPacket packet) {
/* 1579 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1580 */     this.player.updateLastActionTime();
/* 1581 */     this.player.swingHand(packet.getHand());
/*      */   }
/*      */   
/*      */   public void onClientCommand(ClientCommandC2SPacket packet) {
/*      */     Entity entity;
/* 1586 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1587 */     if (!this.player.isLoaded())
/* 1588 */       return;  this.player.updateLastActionTime();
/* 1589 */     switch (null.field_28966[packet.getMode().ordinal()]) {
/*      */       case 1:
/* 1591 */         this.player.setSprinting(true);
/*      */         return;
/*      */       case 2:
/* 1594 */         this.player.setSprinting(false);
/*      */         return;
/*      */       case 3:
/* 1597 */         if (this.player.isSleeping()) {
/* 1598 */           this.player.wakeUp(false, true);
/* 1599 */           this.requestedTeleportPos = this.player.getPos();
/*      */         } 
/*      */         return;
/*      */       case 4:
/* 1603 */         entity = this.player.getControllingVehicle(); if (entity instanceof JumpingMount) { JumpingMount jumpingMount = (JumpingMount)entity;
/* 1604 */           int i = packet.getMountJumpHeight();
/* 1605 */           if (jumpingMount.canJump() && i > 0) {
/* 1606 */             jumpingMount.startJumping(i);
/*      */           } }
/*      */         
/*      */         return;
/*      */       case 5:
/* 1611 */         entity = this.player.getControllingVehicle(); if (entity instanceof JumpingMount) { JumpingMount jumpingMount = (JumpingMount)entity;
/* 1612 */           jumpingMount.stopJumping(); }
/*      */         
/*      */         return;
/*      */       case 6:
/* 1616 */         entity = this.player.getVehicle(); if (entity instanceof RideableInventory) { RideableInventory rideableInventory = (RideableInventory)entity;
/* 1617 */           rideableInventory.openInventory(this.player); }
/*      */         
/*      */         return;
/*      */       case 7:
/* 1621 */         if (!this.player.checkGliding()) {
/* 1622 */           this.player.stopGliding();
/*      */         }
/*      */         return;
/*      */     } 
/* 1626 */     throw new IllegalArgumentException("Invalid client command!");
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendChatMessage(SignedMessage message, MessageType.Parameters params) {
/*      */     int i;
/* 1632 */     sendPacket((Packet<?>)new ChatMessageS2CPacket(this.globalChatMessageIndex++, message
/*      */ 
/*      */           
/* 1635 */           .link().sender(), message
/* 1636 */           .link().index(), message
/* 1637 */           .signature(), message
/* 1638 */           .signedBody().toSerialized(this.signatureStorage), message
/* 1639 */           .unsignedContent(), message
/* 1640 */           .filterMask(), params));
/*      */ 
/*      */ 
/*      */     
/* 1644 */     MessageSignatureData messageSignatureData = message.signature();
/* 1645 */     if (messageSignatureData == null)
/* 1646 */       return;  this.signatureStorage.add(message.signedBody(), message.signature());
/*      */     
/* 1648 */     synchronized (this.acknowledgmentValidator) {
/* 1649 */       this.acknowledgmentValidator.addPending(messageSignatureData);
/* 1650 */       i = this.acknowledgmentValidator.getMessageCount();
/*      */     } 
/*      */     
/* 1653 */     if (i > 4096) {
/* 1654 */       disconnect((Text)Text.translatable("multiplayer.disconnect.too_many_pending_chats"));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendProfilelessChatMessage(Text message, MessageType.Parameters params) {
/* 1660 */     sendPacket((Packet<?>)new ProfilelessChatMessageS2CPacket(message, params));
/*      */   }
/*      */   
/*      */   public SocketAddress getConnectionAddress() {
/* 1664 */     return this.connection.getAddress();
/*      */   }
/*      */   
/*      */   public void reconfigure() {
/* 1668 */     this.requestedReconfiguration = true;
/* 1669 */     cleanUp();
/* 1670 */     sendPacket((Packet<?>)EnterReconfigurationS2CPacket.INSTANCE);
/* 1671 */     this.connection.transitionOutbound(ConfigurationStates.S2C);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onQueryPing(QueryPingC2SPacket packet) {
/* 1676 */     this.connection.send((Packet)new PingResultS2CPacket(packet.getStartTime()));
/*      */   }
/*      */ 
/*      */   
/*      */   public void onPlayerInteractEntity(PlayerInteractEntityC2SPacket packet) {
/* 1681 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1682 */     if (!this.player.isLoaded())
/* 1683 */       return;  ServerWorld serverWorld = this.player.getWorld();
/* 1684 */     Entity entity = packet.getEntity(serverWorld);
/* 1685 */     this.player.updateLastActionTime();
/* 1686 */     this.player.setSneaking(packet.isPlayerSneaking());
/* 1687 */     if (entity != null) {
/* 1688 */       if (!serverWorld.getWorldBorder().contains(entity.getBlockPos())) {
/*      */         return;
/*      */       }
/*      */       
/* 1692 */       Box box = entity.getBoundingBox();
/* 1693 */       if (this.player.canInteractWithEntityIn(box, 3.0D))
/* 1694 */         packet.handle(new PlayerInteractEntityC2SPacket.Handler(this, serverWorld, entity)
/*      */             {
/*      */               private void processInteract(Hand hand, ServerPlayNetworkHandler.Interaction action) {
/* 1697 */                 ItemStack itemStack = this.field_28963.player.getStackInHand(hand);
/* 1698 */                 if (!itemStack.isItemEnabled(this.field_39991.getEnabledFeatures()))
/* 1699 */                   return;  ItemStack itemStack2 = itemStack.copy();
/* 1700 */                 ActionResult actionResult = action.run(this.field_28963.player, this.field_28962, hand); if (actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult;
/* 1701 */                   ItemStack itemStack3 = success.shouldIncrementStat() ? itemStack2 : ItemStack.EMPTY;
/* 1702 */                   Criteria.PLAYER_INTERACTED_WITH_ENTITY.trigger(this.field_28963.player, itemStack3, this.field_28962);
/* 1703 */                   if (success.swingSource() == ActionResult.SwingSource.SERVER) {
/* 1704 */                     this.field_28963.player.swingHand(hand, true);
/*      */                   } }
/*      */               
/*      */               }
/*      */ 
/*      */ 
/*      */               
/*      */               public void interact(Hand hand) {
/* 1712 */                 processInteract(hand, PlayerEntity::interact);
/*      */               }
/*      */ 
/*      */               
/*      */               public void interactAt(Hand hand, Vec3d pos) {
/* 1717 */                 processInteract(hand, (player, entity, handx) -> entity.interactAt(player, vec3d, handx));
/*      */               }
/*      */ 
/*      */               
/*      */               public void attack() {
/* 1722 */                 if (!(this.field_28962 instanceof net.minecraft.entity.ItemEntity) && !(this.field_28962 instanceof net.minecraft.entity.ExperienceOrbEntity) && this.field_28962 != this.field_28963.player) { if (this.field_28962 instanceof PersistentProjectileEntity)
/*      */                   
/*      */                   { 
/* 1725 */                     PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)this.field_28962; if (!persistentProjectileEntity.isAttackable())
/*      */                     
/*      */                     { 
/*      */ 
/*      */ 
/*      */                       
/* 1731 */                       this.field_28963.disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_entity_attacked"));
/* 1732 */                       ServerPlayNetworkHandler.LOGGER.warn("Player {} tried to attack an invalid entity", this.field_28963.player.getName().getString()); return; }  }  ItemStack itemStack = this.field_28963.player.getStackInHand(Hand.MAIN_HAND); if (!itemStack.isItemEnabled(this.field_39991.getEnabledFeatures())) return;  this.field_28963.player.attack(this.field_28962); return; }  this.field_28963.disconnect((Text)Text.translatable("multiplayer.disconnect.invalid_entity_attacked")); ServerPlayNetworkHandler.LOGGER.warn("Player {} tried to attack an invalid entity", this.field_28963.player.getName().getString());
/*      */               }
/*      */             }); 
/*      */     } 
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   private static interface Interaction {
/*      */     ActionResult run(ServerPlayerEntity param1ServerPlayerEntity, Entity param1Entity, Hand param1Hand);
/*      */   }
/*      */   
/*      */   public void onClientStatus(ClientStatusC2SPacket packet) {
/* 1744 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1745 */     this.player.updateLastActionTime();
/* 1746 */     ClientStatusC2SPacket.Mode mode = packet.getMode();
/* 1747 */     switch (null.field_28967[mode.ordinal()]) {
/*      */       case 1:
/* 1749 */         if (this.player.notInAnyWorld) {
/* 1750 */           this.player.notInAnyWorld = false;
/* 1751 */           this.player = this.server.getPlayerManager().respawnPlayer(this.player, true, Entity.RemovalReason.CHANGED_DIMENSION);
/* 1752 */           syncWithPlayerPosition();
/* 1753 */           Criteria.CHANGED_DIMENSION.trigger(this.player, World.END, World.OVERWORLD); break;
/*      */         } 
/* 1755 */         if (this.player.getHealth() > 0.0F) {
/*      */           return;
/*      */         }
/*      */         
/* 1759 */         this.player = this.server.getPlayerManager().respawnPlayer(this.player, false, Entity.RemovalReason.KILLED);
/* 1760 */         syncWithPlayerPosition();
/* 1761 */         if (this.server.isHardcore()) {
/* 1762 */           this.player.changeGameMode(GameMode.SPECTATOR);
/* 1763 */           ((GameRules.BooleanRule)this.player.getWorld().getGameRules().get(GameRules.SPECTATORS_GENERATE_CHUNKS)).set(false, this.server);
/*      */         } 
/*      */         break;
/*      */       
/*      */       case 2:
/* 1768 */         this.player.getStatHandler().sendStats(this.player);
/*      */         break;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void onCloseHandledScreen(CloseHandledScreenC2SPacket packet) {
/* 1774 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1775 */     this.player.onHandledScreenClosed();
/*      */   }
/*      */ 
/*      */   
/*      */   public void onClickSlot(ClickSlotC2SPacket packet) {
/* 1780 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1781 */     this.player.updateLastActionTime();
/* 1782 */     if (this.player.currentScreenHandler.syncId != packet.syncId())
/* 1783 */       return;  if (this.player.isSpectator()) {
/* 1784 */       this.player.currentScreenHandler.syncState(); return;
/* 1785 */     }  if (!this.player.currentScreenHandler.canUse(this.player)) {
/* 1786 */       LOGGER.debug("Player {} interacted with invalid menu {}", this.player, this.player.currentScreenHandler); return;
/*      */     } 
/* 1788 */     int i = packet.slot();
/* 1789 */     if (!this.player.currentScreenHandler.isValid(i)) {
/* 1790 */       LOGGER.debug("Player {} clicked invalid slot index: {}, available slots: {}", new Object[] { this.player.getName(), Integer.valueOf(i), Integer.valueOf(this.player.currentScreenHandler.slots.size()) }); return;
/*      */     } 
/* 1792 */     boolean bl = (packet.revision() != this.player.currentScreenHandler.getRevision());
/* 1793 */     this.player.currentScreenHandler.disableSyncing();
/* 1794 */     this.player.currentScreenHandler.onSlotClick(i, packet.button(), packet.actionType(), this.player);
/*      */     
/* 1796 */     for (ObjectIterator<Int2ObjectMap.Entry<ItemStackHash>> objectIterator = Int2ObjectMaps.fastIterable(packet.modifiedStacks()).iterator(); objectIterator.hasNext(); ) { Int2ObjectMap.Entry<ItemStackHash> entry = objectIterator.next();
/* 1797 */       this.player.currentScreenHandler.setReceivedHash(entry.getIntKey(), (ItemStackHash)entry.getValue()); }
/*      */ 
/*      */     
/* 1800 */     this.player.currentScreenHandler.setReceivedCursorHash(packet.cursor());
/* 1801 */     this.player.currentScreenHandler.enableSyncing();
/* 1802 */     if (bl) {
/* 1803 */       this.player.currentScreenHandler.updateToClient();
/*      */     } else {
/* 1805 */       this.player.currentScreenHandler.sendContentUpdates();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onCraftRequest(CraftRequestC2SPacket packet) {
/* 1814 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1815 */     this.player.updateLastActionTime();
/* 1816 */     if (this.player.isSpectator() || this.player.currentScreenHandler.syncId != packet.syncId())
/* 1817 */       return;  if (!this.player.currentScreenHandler.canUse(this.player)) {
/* 1818 */       LOGGER.debug("Player {} interacted with invalid menu {}", this.player, this.player.currentScreenHandler); return;
/*      */     } 
/* 1820 */     ServerRecipeManager.ServerRecipe serverRecipe = this.server.getRecipeManager().get(packet.recipeId());
/* 1821 */     if (serverRecipe == null)
/* 1822 */       return;  RecipeEntry<?> recipeEntry = serverRecipe.parent();
/* 1823 */     if (!this.player.getRecipeBook().isUnlocked(recipeEntry.id()))
/* 1824 */       return;  ScreenHandler screenHandler = this.player.currentScreenHandler; if (screenHandler instanceof AbstractRecipeScreenHandler) { AbstractRecipeScreenHandler abstractRecipeScreenHandler = (AbstractRecipeScreenHandler)screenHandler;
/* 1825 */       if (recipeEntry.value().getIngredientPlacement().hasNoPlacement()) {
/* 1826 */         LOGGER.debug("Player {} tried to place impossible recipe {}", this.player, recipeEntry.id().getValue());
/*      */         
/*      */         return;
/*      */       } 
/* 1830 */       AbstractRecipeScreenHandler.PostFillAction postFillAction = abstractRecipeScreenHandler.fillInputSlots(packet.craftAll(), this.player.isCreative(), recipeEntry, this.player.getWorld(), this.player.getInventory());
/*      */ 
/*      */       
/* 1833 */       if (postFillAction == AbstractRecipeScreenHandler.PostFillAction.PLACE_GHOST_RECIPE) {
/* 1834 */         sendPacket((Packet<?>)new CraftFailedResponseS2CPacket(this.player.currentScreenHandler.syncId, serverRecipe.display().display()));
/*      */       } }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onButtonClick(ButtonClickC2SPacket packet) {
/* 1845 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1846 */     this.player.updateLastActionTime();
/* 1847 */     if (this.player.currentScreenHandler.syncId != packet.syncId() || this.player.isSpectator())
/* 1848 */       return;  if (!this.player.currentScreenHandler.canUse(this.player)) {
/* 1849 */       LOGGER.debug("Player {} interacted with invalid menu {}", this.player, this.player.currentScreenHandler); return;
/*      */     } 
/* 1851 */     boolean bl = this.player.currentScreenHandler.onButtonClick(this.player, packet.buttonId());
/* 1852 */     if (bl) {
/* 1853 */       this.player.currentScreenHandler.sendContentUpdates();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onCreativeInventoryAction(CreativeInventoryActionC2SPacket packet) {
/* 1861 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1862 */     if (this.player.isInCreativeMode()) {
/* 1863 */       boolean bl = (packet.slot() < 0);
/* 1864 */       ItemStack itemStack = packet.stack();
/* 1865 */       if (!itemStack.isItemEnabled(this.player.getWorld().getEnabledFeatures())) {
/*      */         return;
/*      */       }
/*      */       
/* 1869 */       boolean bl2 = (packet.slot() >= 1 && packet.slot() <= 45);
/* 1870 */       boolean bl3 = (itemStack.isEmpty() || itemStack.getCount() <= itemStack.getMaxCount());
/* 1871 */       if (bl2 && bl3) {
/* 1872 */         this.player.playerScreenHandler.getSlot(packet.slot()).setStack(itemStack);
/* 1873 */         this.player.playerScreenHandler.setReceivedStack(packet.slot(), itemStack);
/* 1874 */         this.player.playerScreenHandler.sendContentUpdates();
/* 1875 */       } else if (bl && bl3) {
/* 1876 */         if (this.creativeItemDropCooldown.canUse()) {
/* 1877 */           this.creativeItemDropCooldown.increment();
/* 1878 */           this.player.dropItem(itemStack, true);
/*      */         } else {
/* 1880 */           LOGGER.warn("Player {} was dropping items too fast in creative mode, ignoring.", this.player.getName().getString());
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onUpdateSign(UpdateSignC2SPacket packet) {
/* 1888 */     List<String> list = (List<String>)Stream.<String>of(packet.getText()).map(Formatting::strip).collect(Collectors.toList());
/* 1889 */     filterTexts(list).thenAcceptAsync(texts -> onSignUpdate(updateSignC2SPacket, texts), (Executor)this.server);
/*      */   }
/*      */   
/*      */   private void onSignUpdate(UpdateSignC2SPacket packet, List<FilteredMessage> signText) {
/* 1893 */     this.player.updateLastActionTime();
/* 1894 */     ServerWorld serverWorld = this.player.getWorld();
/* 1895 */     BlockPos blockPos = packet.getPos();
/* 1896 */     if (serverWorld.isChunkLoaded(blockPos)) {
/* 1897 */       SignBlockEntity signBlockEntity; BlockEntity blockEntity = serverWorld.getBlockEntity(blockPos); if (blockEntity instanceof SignBlockEntity) { signBlockEntity = (SignBlockEntity)blockEntity; }
/*      */       else
/*      */       { return; }
/*      */       
/* 1901 */       signBlockEntity.tryChangeText(this.player, packet.isFront(), signText);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onUpdatePlayerAbilities(UpdatePlayerAbilitiesC2SPacket packet) {
/* 1907 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1908 */     (this.player.getAbilities()).flying = (packet.isFlying() && (this.player.getAbilities()).allowFlying);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onClientOptions(ClientOptionsC2SPacket packet) {
/* 1913 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1914 */     boolean bl = this.player.isPartVisible(PlayerModelPart.HAT);
/* 1915 */     this.player.setClientOptions(packet.options());
/* 1916 */     if (this.player.isPartVisible(PlayerModelPart.HAT) != bl) {
/* 1917 */       this.server.getPlayerManager().sendToAll((Packet)new PlayerListS2CPacket(PlayerListS2CPacket.Action.UPDATE_HAT, this.player));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onUpdateDifficulty(UpdateDifficultyC2SPacket packet) {
/* 1923 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1924 */     if (!this.player.hasPermissionLevel(2) && !isHost()) {
/* 1925 */       LOGGER.warn("Player {} tried to change difficulty to {} without required permissions", this.player.getGameProfile().getName(), packet.difficulty().getTranslatableName());
/*      */ 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1931 */     this.server.setDifficulty(packet.difficulty(), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onChangeGameMode(ChangeGameModeC2SPacket packet) {
/* 1937 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1938 */     if (!this.player.hasPermissionLevel(2)) {
/* 1939 */       LOGGER.warn("Player {} tried to change game mode to {} without required permissions", this.player.getGameProfile().getName(), packet.mode().getSimpleTranslatableName());
/*      */       
/*      */       return;
/*      */     } 
/* 1943 */     GameModeCommand.execute(this.player, packet.mode());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onUpdateDifficultyLock(UpdateDifficultyLockC2SPacket packet) {
/* 1949 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1950 */     if (!this.player.hasPermissionLevel(2) && !isHost())
/* 1951 */       return;  this.server.setDifficultyLocked(packet.isDifficultyLocked());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerSession(PlayerSessionC2SPacket packet) {
/* 1957 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1958 */     PublicPlayerSession.Serialized serialized = packet.chatSession();
/* 1959 */     PlayerPublicKey.PublicKeyData publicKeyData = (this.session != null) ? this.session.publicKeyData().data() : null;
/* 1960 */     PlayerPublicKey.PublicKeyData publicKeyData2 = serialized.publicKeyData();
/* 1961 */     if (Objects.equals(publicKeyData, publicKeyData2))
/* 1962 */       return;  if (publicKeyData != null && publicKeyData2.expiresAt().isBefore(publicKeyData.expiresAt())) {
/* 1963 */       disconnect(PlayerPublicKey.EXPIRED_PUBLIC_KEY_TEXT); return;
/*      */     } 
/*      */     try {
/* 1966 */       SignatureVerifier signatureVerifier = this.server.getServicesSignatureVerifier();
/* 1967 */       if (signatureVerifier == null) {
/* 1968 */         LOGGER.warn("Ignoring chat session from {} due to missing Services public key", this.player.getGameProfile().getName());
/*      */         
/*      */         return;
/*      */       } 
/* 1972 */       setSession(serialized.toSession(this.player.getGameProfile(), signatureVerifier));
/* 1973 */     } catch (net.minecraft.network.encryption.PlayerPublicKey.PublicKeyException publicKeyException) {
/* 1974 */       LOGGER.error("Failed to validate profile key: {}", publicKeyException.getMessage());
/* 1975 */       disconnect(publicKeyException.getMessageText());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onAcknowledgeReconfiguration(AcknowledgeReconfigurationC2SPacket packet) {
/* 1983 */     if (!this.requestedReconfiguration) {
/* 1984 */       throw new IllegalStateException("Client acknowledged config, but none was requested");
/*      */     }
/* 1986 */     this.connection.transitionInbound(ConfigurationStates.C2S, (PacketListener)new ServerConfigurationNetworkHandler(this.server, this.connection, createClientData(this.player.getClientOptions())));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onAcknowledgeChunks(AcknowledgeChunksC2SPacket packet) {
/* 1995 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 1996 */     this.chunkDataSender.onAcknowledgeChunks(packet.desiredChunksPerTick());
/*      */   }
/*      */ 
/*      */   
/*      */   public void onDebugSampleSubscription(DebugSampleSubscriptionC2SPacket packet) {
/* 2001 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 2002 */     this.server.subscribeToDebugSample(this.player, packet.sampleType());
/*      */   }
/*      */   
/*      */   private void setSession(PublicPlayerSession session) {
/* 2006 */     this.session = session;
/* 2007 */     this.messageUnpacker = session.createUnpacker(this.player.getUuid());
/* 2008 */     this.messageChainTaskQueue.append(() -> {
/*      */           this.player.setSession(publicPlayerSession);
/*      */           this.server.getPlayerManager().sendToAll((Packet)new PlayerListS2CPacket(EnumSet.of(PlayerListS2CPacket.Action.INITIALIZE_CHAT), List.of(this.player)));
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onCustomPayload(CustomPayloadC2SPacket packet) {}
/*      */ 
/*      */   
/*      */   public void onClientTickEnd(ClientTickEndC2SPacket packet) {
/* 2020 */     NetworkThreadUtils.forceMainThread((Packet)packet, (PacketListener)this, this.player.getWorld());
/* 2021 */     if (!this.movedThisTick) {
/* 2022 */       this.player.setMovement(Vec3d.ZERO);
/*      */     }
/*      */     
/* 2025 */     this.movedThisTick = false;
/*      */   }
/*      */   
/*      */   private void handleMovement(Vec3d movement) {
/* 2029 */     if (movement.lengthSquared() > 9.999999747378752E-6D) {
/* 2030 */       this.player.updateLastActionTime();
/*      */     }
/*      */     
/* 2033 */     this.player.setMovement(movement);
/* 2034 */     this.movedThisTick = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInCreativeMode() {
/* 2039 */     return this.player.isInCreativeMode();
/*      */   }
/*      */ 
/*      */   
/*      */   public ServerPlayerEntity getPlayer() {
/* 2044 */     return this.player;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayNetworkHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */