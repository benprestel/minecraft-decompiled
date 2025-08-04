/*     */ package net.minecraft.entity.decoration;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.OrderedText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.world.World;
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
/*     */ public class TextDisplayEntity
/*     */   extends DisplayEntity
/*     */ {
/*     */   public static final String TEXT_NBT_KEY = "text";
/*     */   private static final String LINE_WIDTH_NBT_KEY = "line_width";
/*     */   private static final String TEXT_OPACITY_NBT_KEY = "text_opacity";
/*     */   private static final String BACKGROUND_NBT_KEY = "background";
/*     */   private static final String SHADOW_NBT_KEY = "shadow";
/*     */   private static final String SEE_THROUGH_NBT_KEY = "see_through";
/*     */   private static final String DEFAULT_BACKGROUND_NBT_KEY = "default_background";
/*     */   private static final String ALIGNMENT_NBT_KEY = "alignment";
/*     */   public static final byte SHADOW_FLAG = 1;
/*     */   public static final byte SEE_THROUGH_FLAG = 2;
/*     */   public static final byte DEFAULT_BACKGROUND_FLAG = 4;
/*     */   public static final byte LEFT_ALIGNMENT_FLAG = 8;
/*     */   public static final byte RIGHT_ALIGNMENT_FLAG = 16;
/*     */   private static final byte INITIAL_TEXT_OPACITY = -1;
/*     */   public static final int INITIAL_BACKGROUND = 1073741824;
/*     */   private static final int DEFAULT_LINE_WIDTH = 200;
/*     */   private static final TrackedData<Text> TEXT = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.TEXT_COMPONENT);
/*     */   private static final TrackedData<Integer> LINE_WIDTH = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Integer> BACKGROUND = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Byte> TEXT_OPACITY = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final TrackedData<Byte> TEXT_DISPLAY_FLAGS = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final IntSet TEXT_RENDERING_DATA_IDS = IntSet.of(new int[] { TEXT.id(), LINE_WIDTH.id(), BACKGROUND.id(), TEXT_OPACITY.id(), TEXT_DISPLAY_FLAGS.id() });
/*     */   @Nullable
/*     */   private TextLines textLines;
/*     */   @Nullable
/*     */   private Data data;
/*     */   
/*     */   public TextDisplayEntity(EntityType<?> entityType, World world) {
/* 687 */     super(entityType, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 692 */     super.initDataTracker(builder);
/* 693 */     builder.add(TEXT, Text.empty());
/* 694 */     builder.add(LINE_WIDTH, Integer.valueOf(200));
/* 695 */     builder.add(BACKGROUND, Integer.valueOf(1073741824));
/* 696 */     builder.add(TEXT_OPACITY, Byte.valueOf((byte)-1));
/* 697 */     builder.add(TEXT_DISPLAY_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 702 */     super.onTrackedDataSet(data);
/* 703 */     if (TEXT_RENDERING_DATA_IDS.contains(data.id())) {
/* 704 */       this.renderingDataSet = true;
/*     */     }
/*     */   }
/*     */   
/*     */   public final Text getText() {
/* 709 */     return (Text)this.dataTracker.get(TEXT);
/*     */   }
/*     */   
/*     */   public final void setText(Text text) {
/* 713 */     this.dataTracker.set(TEXT, text);
/*     */   }
/*     */   
/*     */   public final int getLineWidth() {
/* 717 */     return ((Integer)this.dataTracker.get(LINE_WIDTH)).intValue();
/*     */   }
/*     */   
/*     */   public final void setLineWidth(int lineWidth) {
/* 721 */     this.dataTracker.set(LINE_WIDTH, Integer.valueOf(lineWidth));
/*     */   }
/*     */   
/*     */   public final byte getTextOpacity() {
/* 725 */     return ((Byte)this.dataTracker.get(TEXT_OPACITY)).byteValue();
/*     */   }
/*     */   
/*     */   public final void setTextOpacity(byte textOpacity) {
/* 729 */     this.dataTracker.set(TEXT_OPACITY, Byte.valueOf(textOpacity));
/*     */   }
/*     */   
/*     */   public final int getBackground() {
/* 733 */     return ((Integer)this.dataTracker.get(BACKGROUND)).intValue();
/*     */   }
/*     */   
/*     */   public final void setBackground(int background) {
/* 737 */     this.dataTracker.set(BACKGROUND, Integer.valueOf(background));
/*     */   }
/*     */   
/*     */   public final byte getDisplayFlags() {
/* 741 */     return ((Byte)this.dataTracker.get(TEXT_DISPLAY_FLAGS)).byteValue();
/*     */   }
/*     */   
/*     */   public final void setDisplayFlags(byte flags) {
/* 745 */     this.dataTracker.set(TEXT_DISPLAY_FLAGS, Byte.valueOf(flags));
/*     */   }
/*     */   
/*     */   private static byte readFlag(byte flags, ReadView view, String nbtKey, byte flag) {
/* 749 */     return view.getBoolean(nbtKey, false) ? (byte)(flags | flag) : flags;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 754 */     super.readCustomData(view);
/* 755 */     setLineWidth(view.getInt("line_width", 200));
/* 756 */     setTextOpacity(view.getByte("text_opacity", (byte)-1));
/* 757 */     setBackground(view.getInt("background", 1073741824));
/* 758 */     byte b = readFlag((byte)0, view, "shadow", (byte)1);
/* 759 */     b = readFlag(b, view, "see_through", (byte)2);
/* 760 */     b = readFlag(b, view, "default_background", (byte)4);
/* 761 */     Optional<TextAlignment> optional = view.read("alignment", TextAlignment.CODEC);
/* 762 */     if (optional.isPresent()) {
/* 763 */       switch (((TextAlignment)optional.get()).ordinal()) { default: throw new MatchException(null, null);
/*     */         case 0: 
/*     */         case 1: 
/* 766 */         case 2: break; }  b = (byte)(b | 0x10);
/*     */     } 
/*     */ 
/*     */     
/* 770 */     setDisplayFlags(b);
/* 771 */     Optional<Text> optional2 = view.read("text", TextCodecs.CODEC);
/* 772 */     if (optional2.isPresent()) {
/*     */       try {
/* 774 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 775 */           ServerCommandSource serverCommandSource = getCommandSource(serverWorld).withLevel(2);
/* 776 */           MutableText mutableText = Texts.parse(serverCommandSource, optional2.get(), this, 0);
/* 777 */           setText((Text)mutableText); }
/*     */         else
/* 779 */         { setText((Text)Text.empty()); }
/*     */       
/* 781 */       } catch (Exception exception) {
/* 782 */         DisplayEntity.LOGGER.warn("Failed to parse display entity text {}", optional2, exception);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static void writeFlag(byte flags, WriteView view, String nbtKey, byte flag) {
/* 788 */     view.putBoolean(nbtKey, ((flags & flag) != 0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 793 */     super.writeCustomData(view);
/* 794 */     view.put("text", TextCodecs.CODEC, getText());
/* 795 */     view.putInt("line_width", getLineWidth());
/* 796 */     view.putInt("background", getBackground());
/* 797 */     view.putByte("text_opacity", getTextOpacity());
/* 798 */     byte b = getDisplayFlags();
/* 799 */     writeFlag(b, view, "shadow", (byte)1);
/* 800 */     writeFlag(b, view, "see_through", (byte)2);
/* 801 */     writeFlag(b, view, "default_background", (byte)4);
/* 802 */     view.put("alignment", TextAlignment.CODEC, getAlignment(b));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void refreshData(boolean shouldLerp, float lerpProgress) {
/* 807 */     if (shouldLerp && this.data != null) {
/* 808 */       this.data = getLerpedRenderState(this.data, lerpProgress);
/*     */     } else {
/* 810 */       this.data = copyData();
/*     */     } 
/*     */     
/* 813 */     this.textLines = null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Data getData() {
/* 818 */     return this.data;
/*     */   }
/*     */   
/*     */   private Data copyData() {
/* 822 */     return new Data(
/* 823 */         getText(), 
/* 824 */         getLineWidth(), 
/* 825 */         DisplayEntity.IntLerper.constant(getTextOpacity()), 
/* 826 */         DisplayEntity.IntLerper.constant(getBackground()), 
/* 827 */         getDisplayFlags());
/*     */   }
/*     */ 
/*     */   
/*     */   private Data getLerpedRenderState(Data data, float lerpProgress) {
/* 832 */     int i = data.backgroundColor.lerp(lerpProgress);
/* 833 */     int j = data.textOpacity.lerp(lerpProgress);
/* 834 */     return new Data(
/* 835 */         getText(), 
/* 836 */         getLineWidth(), new DisplayEntity.IntLerperImpl(j, 
/* 837 */           getTextOpacity()), new DisplayEntity.ArgbLerper(i, 
/* 838 */           getBackground()), 
/* 839 */         getDisplayFlags());
/*     */   }
/*     */ 
/*     */   
/*     */   public TextLines splitLines(LineSplitter splitter) {
/* 844 */     if (this.textLines == null) {
/* 845 */       if (this.data != null) {
/* 846 */         this.textLines = splitter.split(this.data.text(), this.data.lineWidth());
/*     */       } else {
/* 848 */         this.textLines = new TextLines(List.of(), 0);
/*     */       } 
/*     */     }
/*     */     
/* 852 */     return this.textLines;
/*     */   }
/*     */   
/*     */   public static TextAlignment getAlignment(byte flags) {
/* 856 */     if ((flags & 0x8) != 0) {
/* 857 */       return TextAlignment.LEFT;
/*     */     }
/* 859 */     return ((flags & 0x10) != 0) ? TextAlignment.RIGHT : TextAlignment.CENTER;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public enum TextAlignment
/*     */     implements StringIdentifiable
/*     */   {
/*     */     CENTER("center"),
/*     */     LEFT("left"),
/*     */     RIGHT("right");
/*     */ 
/*     */ 
/*     */     
/*     */     public static final Codec<TextAlignment> CODEC = (Codec<TextAlignment>)StringIdentifiable.createCodec(TextAlignment::values);
/*     */ 
/*     */     
/*     */     private final String name;
/*     */ 
/*     */ 
/*     */     
/*     */     TextAlignment(String name) {
/* 882 */       this.name = name;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 887 */       return this.name;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Data extends Record {
/*     */     private final Text text;
/*     */     private final int lineWidth;
/*     */     final DisplayEntity.IntLerper textOpacity;
/*     */     final DisplayEntity.IntLerper backgroundColor;
/*     */     private final byte flags;
/*     */     
/*     */     public Data(Text text, int i, DisplayEntity.IntLerper intLerper, DisplayEntity.IntLerper intLerper2, byte b) {
/*     */       this.text = text;
/*     */       this.lineWidth = i;
/*     */       this.textOpacity = intLerper;
/*     */       this.backgroundColor = intLerper2;
/*     */       this.flags = b;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Text text() {
/*     */       return this.text;
/*     */     }
/*     */     
/*     */     public int lineWidth() {
/*     */       return this.lineWidth;
/*     */     }
/*     */     
/*     */     public DisplayEntity.IntLerper textOpacity() {
/*     */       return this.textOpacity;
/*     */     }
/*     */     
/*     */     public DisplayEntity.IntLerper backgroundColor() {
/*     */       return this.backgroundColor;
/*     */     }
/*     */     
/*     */     public byte flags() {
/*     */       return this.flags;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class TextLines extends Record {
/*     */     private final List<DisplayEntity.TextDisplayEntity.TextLine> lines;
/*     */     private final int width;
/*     */     
/*     */     public TextLines(List<DisplayEntity.TextDisplayEntity.TextLine> list, int i) {
/*     */       this.lines = list;
/*     */       this.width = i;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public List<DisplayEntity.TextDisplayEntity.TextLine> lines() {
/*     */       return this.lines;
/*     */     }
/*     */     
/*     */     public int width() {
/*     */       return this.width;
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface LineSplitter {
/*     */     DisplayEntity.TextDisplayEntity.TextLines split(Text param2Text, int param2Int);
/*     */   }
/*     */   
/*     */   public static final class TextLine extends Record {
/*     */     private final OrderedText contents;
/*     */     private final int width;
/*     */     
/*     */     public TextLine(OrderedText orderedText, int i) {
/*     */       this.contents = orderedText;
/*     */       this.width = i;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public OrderedText contents() {
/*     */       return this.contents;
/*     */     }
/*     */     
/*     */     public int width() {
/*     */       return this.width;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity$TextDisplayEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */