/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.function.UnaryOperator;
/*     */ import net.minecraft.block.AbstractSignBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.filter.FilteredMessage;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class SignBlockEntity extends BlockEntity {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int MAX_TEXT_WIDTH = 90;
/*     */   private static final int TEXT_LINE_HEIGHT = 10;
/*     */   private static final boolean DEFAULT_WAXED = false;
/*     */   @Nullable
/*     */   private UUID editor;
/*     */   private SignText frontText;
/*     */   private SignText backText;
/*     */   private boolean waxed;
/*     */   
/*     */   public SignBlockEntity(BlockPos pos, BlockState state) {
/*  47 */     this(BlockEntityType.SIGN, pos, state);
/*     */   }
/*     */   
/*     */   public SignBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  51 */     super(blockEntityType, blockPos, blockState); this.waxed = false;
/*  52 */     this.frontText = createText();
/*  53 */     this.backText = createText();
/*     */   }
/*     */   
/*     */   protected SignText createText() {
/*  57 */     return new SignText();
/*     */   }
/*     */   
/*     */   public boolean isPlayerFacingFront(PlayerEntity player) {
/*  61 */     Block block = getCachedState().getBlock(); if (block instanceof AbstractSignBlock) { AbstractSignBlock abstractSignBlock = (AbstractSignBlock)block;
/*  62 */       Vec3d vec3d = abstractSignBlock.getCenter(getCachedState());
/*  63 */       double d = player.getX() - getPos().getX() + vec3d.x;
/*  64 */       double e = player.getZ() - getPos().getZ() + vec3d.z;
/*  65 */       float f = abstractSignBlock.getRotationDegrees(getCachedState());
/*  66 */       float g = (float)(MathHelper.atan2(e, d) * 57.2957763671875D) - 90.0F;
/*  67 */       return (MathHelper.angleBetween(f, g) <= 90.0F); }
/*     */     
/*  69 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SignText getText(boolean front) {
/*  74 */     return front ? this.frontText : this.backText;
/*     */   }
/*     */   
/*     */   public SignText getFrontText() {
/*  78 */     return this.frontText;
/*     */   }
/*     */   
/*     */   public SignText getBackText() {
/*  82 */     return this.backText;
/*     */   }
/*     */   
/*     */   public int getTextLineHeight() {
/*  86 */     return 10;
/*     */   }
/*     */   
/*     */   public int getMaxTextWidth() {
/*  90 */     return 90;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  95 */     super.writeData(view);
/*  96 */     view.put("front_text", SignText.CODEC, this.frontText);
/*  97 */     view.put("back_text", SignText.CODEC, this.backText);
/*  98 */     view.putBoolean("is_waxed", this.waxed);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 103 */     super.readData(view);
/* 104 */     this.frontText = view.read("front_text", SignText.CODEC).map(this::parseLines).orElseGet(SignText::new);
/* 105 */     this.backText = view.read("back_text", SignText.CODEC).map(this::parseLines).orElseGet(SignText::new);
/* 106 */     this.waxed = view.getBoolean("is_waxed", false);
/*     */   }
/*     */   
/*     */   private SignText parseLines(SignText signText) {
/* 110 */     for (int i = 0; i < 4; i++) {
/* 111 */       Text text = parseLine(signText.getMessage(i, false));
/* 112 */       Text text2 = parseLine(signText.getMessage(i, true));
/* 113 */       signText = signText.withMessage(i, text, text2);
/*     */     } 
/*     */     
/* 116 */     return signText;
/*     */   }
/*     */   
/*     */   private Text parseLine(Text text) {
/* 120 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*     */       try {
/* 122 */         return (Text)Texts.parse(createCommandSource((PlayerEntity)null, serverWorld, this.pos), text, null, 0);
/* 123 */       } catch (CommandSyntaxException commandSyntaxException) {} }
/*     */ 
/*     */ 
/*     */     
/* 127 */     return text;
/*     */   }
/*     */   
/*     */   public void tryChangeText(PlayerEntity player, boolean front, List<FilteredMessage> messages) {
/* 131 */     if (isWaxed() || !player.getUuid().equals(getEditor()) || this.world == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 136 */       LOGGER.warn("Player {} just tried to change non-editable sign", player.getName().getString());
/*     */       return;
/*     */     } 
/*     */     changeText(text -> getTextWithMessages(playerEntity, list, text), front);
/*     */     setEditor((UUID)null);
/* 141 */     this.world.updateListeners(getPos(), getCachedState(), getCachedState(), 3); } public boolean changeText(UnaryOperator<SignText> textChanger, boolean front) { SignText signText = getText(front);
/* 142 */     return setText(textChanger.apply(signText), front); }
/*     */ 
/*     */   
/*     */   private SignText getTextWithMessages(PlayerEntity player, List<FilteredMessage> messages, SignText text) {
/* 146 */     for (int i = 0; i < messages.size(); i++) {
/* 147 */       FilteredMessage filteredMessage = messages.get(i);
/* 148 */       Style style = text.getMessage(i, player.shouldFilterText()).getStyle();
/* 149 */       if (player.shouldFilterText()) {
/* 150 */         text = text.withMessage(i, (Text)Text.literal(filteredMessage.getString()).setStyle(style));
/*     */       } else {
/* 152 */         text = text.withMessage(i, (Text)Text.literal(filteredMessage.raw()).setStyle(style), (Text)Text.literal(filteredMessage.getString()).setStyle(style));
/*     */       } 
/*     */     } 
/*     */     
/* 156 */     return text;
/*     */   }
/*     */   
/*     */   public boolean setText(SignText text, boolean front) {
/* 160 */     return front ? setFrontText(text) : setBackText(text);
/*     */   }
/*     */   
/*     */   private boolean setBackText(SignText backText) {
/* 164 */     if (backText != this.backText) {
/* 165 */       this.backText = backText;
/* 166 */       updateListeners();
/* 167 */       return true;
/*     */     } 
/* 169 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean setFrontText(SignText frontText) {
/* 174 */     if (frontText != this.frontText) {
/* 175 */       this.frontText = frontText;
/* 176 */       updateListeners();
/* 177 */       return true;
/*     */     } 
/* 179 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canRunCommandClickEvent(boolean front, PlayerEntity player) {
/* 184 */     return (isWaxed() && getText(front).hasRunCommandClickEvent(player));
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
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean runCommandClickEvent(ServerWorld world, PlayerEntity player, BlockPos pos, boolean front) {
/*     */     // Byte code:
/*     */     //   0: iconst_0
/*     */     //   1: istore #5
/*     */     //   3: aload_0
/*     */     //   4: iload #4
/*     */     //   6: invokevirtual getText : (Z)Lnet/minecraft/block/entity/SignText;
/*     */     //   9: aload_2
/*     */     //   10: invokevirtual shouldFilterText : ()Z
/*     */     //   13: invokevirtual getMessages : (Z)[Lnet/minecraft/text/Text;
/*     */     //   16: astore #6
/*     */     //   18: aload #6
/*     */     //   20: arraylength
/*     */     //   21: istore #7
/*     */     //   23: iconst_0
/*     */     //   24: istore #8
/*     */     //   26: iload #8
/*     */     //   28: iload #7
/*     */     //   30: if_icmpge -> 196
/*     */     //   33: aload #6
/*     */     //   35: iload #8
/*     */     //   37: aaload
/*     */     //   38: astore #9
/*     */     //   40: aload #9
/*     */     //   42: invokeinterface getStyle : ()Lnet/minecraft/text/Style;
/*     */     //   47: astore #10
/*     */     //   49: aload #10
/*     */     //   51: invokevirtual getClickEvent : ()Lnet/minecraft/text/ClickEvent;
/*     */     //   54: astore #11
/*     */     //   56: aload #11
/*     */     //   58: astore #12
/*     */     //   60: iconst_0
/*     */     //   61: istore #13
/*     */     //   63: aload #12
/*     */     //   65: iload #13
/*     */     //   67: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   72: tableswitch default -> 190, -1 -> 190, 0 -> 104, 1 -> 138, 2 -> 160
/*     */     //   104: aload #12
/*     */     //   106: checkcast net/minecraft/text/ClickEvent$RunCommand
/*     */     //   109: astore #14
/*     */     //   111: aload_1
/*     */     //   112: invokevirtual getServer : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   115: invokevirtual getCommandManager : ()Lnet/minecraft/server/command/CommandManager;
/*     */     //   118: aload_2
/*     */     //   119: aload_1
/*     */     //   120: aload_3
/*     */     //   121: invokestatic createCommandSource : (Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/server/command/ServerCommandSource;
/*     */     //   124: aload #14
/*     */     //   126: invokevirtual command : ()Ljava/lang/String;
/*     */     //   129: invokevirtual executeWithPrefix : (Lnet/minecraft/server/command/ServerCommandSource;Ljava/lang/String;)V
/*     */     //   132: iconst_1
/*     */     //   133: istore #5
/*     */     //   135: goto -> 190
/*     */     //   138: aload #12
/*     */     //   140: checkcast net/minecraft/text/ClickEvent$ShowDialog
/*     */     //   143: astore #15
/*     */     //   145: aload_2
/*     */     //   146: aload #15
/*     */     //   148: invokevirtual dialog : ()Lnet/minecraft/registry/entry/RegistryEntry;
/*     */     //   151: invokevirtual openDialog : (Lnet/minecraft/registry/entry/RegistryEntry;)V
/*     */     //   154: iconst_1
/*     */     //   155: istore #5
/*     */     //   157: goto -> 190
/*     */     //   160: aload #12
/*     */     //   162: checkcast net/minecraft/text/ClickEvent$Custom
/*     */     //   165: astore #16
/*     */     //   167: aload_1
/*     */     //   168: invokevirtual getServer : ()Lnet/minecraft/server/MinecraftServer;
/*     */     //   171: aload #16
/*     */     //   173: invokevirtual id : ()Lnet/minecraft/util/Identifier;
/*     */     //   176: aload #16
/*     */     //   178: invokevirtual payload : ()Ljava/util/Optional;
/*     */     //   181: invokevirtual handleCustomClickAction : (Lnet/minecraft/util/Identifier;Ljava/util/Optional;)V
/*     */     //   184: iconst_1
/*     */     //   185: istore #5
/*     */     //   187: goto -> 190
/*     */     //   190: iinc #8, 1
/*     */     //   193: goto -> 26
/*     */     //   196: iload #5
/*     */     //   198: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #188	-> 0
/*     */     //   #190	-> 3
/*     */     //   #191	-> 40
/*     */     //   #192	-> 49
/*     */     //   #192	-> 56
/*     */     //   #193	-> 104
/*     */     //   #194	-> 111
/*     */     //   #195	-> 132
/*     */     //   #196	-> 135
/*     */     //   #197	-> 138
/*     */     //   #198	-> 145
/*     */     //   #199	-> 154
/*     */     //   #200	-> 157
/*     */     //   #201	-> 160
/*     */     //   #202	-> 167
/*     */     //   #203	-> 184
/*     */     //   #204	-> 187
/*     */     //   #190	-> 190
/*     */     //   #210	-> 196
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	199	0	this	Lnet/minecraft/block/entity/SignBlockEntity;
/*     */     //   0	199	1	world	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	199	2	player	Lnet/minecraft/entity/player/PlayerEntity;
/*     */     //   0	199	3	pos	Lnet/minecraft/util/math/BlockPos;
/*     */     //   0	199	4	front	Z
/*     */     //   3	196	5	bl	Z
/*     */     //   40	150	9	text	Lnet/minecraft/text/Text;
/*     */     //   49	141	10	style	Lnet/minecraft/text/Style;
/*     */     //   56	134	11	clickEvent	Lnet/minecraft/text/ClickEvent;
/*     */     //   111	27	14	runCommand	Lnet/minecraft/text/ClickEvent$RunCommand;
/*     */     //   145	15	15	showDialog	Lnet/minecraft/text/ClickEvent$ShowDialog;
/*     */     //   167	23	16	custom	Lnet/minecraft/text/ClickEvent$Custom;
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
/*     */ 
/*     */ 
/*     */   
/*     */   private static ServerCommandSource createCommandSource(@Nullable PlayerEntity player, ServerWorld world, BlockPos pos) {
/* 214 */     String string = (player == null) ? "Sign" : player.getName().getString();
/* 215 */     Text text = (player == null) ? (Text)Text.literal("Sign") : player.getDisplayName();
/* 216 */     return new ServerCommandSource(CommandOutput.DUMMY, Vec3d.ofCenter((Vec3i)pos), Vec2f.ZERO, world, 2, string, text, world.getServer(), (Entity)player);
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 220 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 225 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public void setEditor(@Nullable UUID editor) {
/* 229 */     this.editor = editor;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public UUID getEditor() {
/* 234 */     return this.editor;
/*     */   }
/*     */   
/*     */   private void updateListeners() {
/* 238 */     markDirty();
/* 239 */     this.world.updateListeners(getPos(), getCachedState(), getCachedState(), 3);
/*     */   }
/*     */   
/*     */   public boolean isWaxed() {
/* 243 */     return this.waxed;
/*     */   }
/*     */   
/*     */   public boolean setWaxed(boolean waxed) {
/* 247 */     if (this.waxed != waxed) {
/* 248 */       this.waxed = waxed;
/* 249 */       updateListeners();
/* 250 */       return true;
/*     */     } 
/* 252 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPlayerTooFarToEdit(UUID uuid) {
/* 257 */     PlayerEntity playerEntity = this.world.getPlayerByUuid(uuid);
/* 258 */     return (playerEntity == null || !playerEntity.canInteractWithBlockAt(getPos(), 4.0D));
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, SignBlockEntity blockEntity) {
/* 262 */     UUID uUID = blockEntity.getEditor();
/* 263 */     if (uUID != null) {
/* 264 */       blockEntity.tryClearInvalidEditor(blockEntity, world, uUID);
/*     */     }
/*     */   }
/*     */   
/*     */   private void tryClearInvalidEditor(SignBlockEntity blockEntity, World world, UUID uuid) {
/* 269 */     if (blockEntity.isPlayerTooFarToEdit(uuid)) {
/* 270 */       blockEntity.setEditor((UUID)null);
/*     */     }
/*     */   }
/*     */   
/*     */   public SoundEvent getInteractionFailSound() {
/* 275 */     return SoundEvents.BLOCK_SIGN_WAXED_INTERACT_FAIL;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\SignBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */