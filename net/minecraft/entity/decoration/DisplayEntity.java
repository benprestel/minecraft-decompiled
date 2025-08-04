/*     */ package net.minecraft.entity.decoration;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemDisplayContext;
/*     */ import net.minecraft.item.ItemStack;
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
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.AffineTransformation;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.joml.Quaternionf;
/*     */ import org.joml.Vector3f;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class DisplayEntity
/*     */   extends Entity {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final int field_42384 = -1;
/*     */   private static final TrackedData<Integer> START_INTERPOLATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Integer> INTERPOLATION_DURATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Integer> TELEPORT_DURATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Vector3f> TRANSLATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.VECTOR_3F);
/*     */   private static final TrackedData<Vector3f> SCALE = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.VECTOR_3F);
/*     */   private static final TrackedData<Quaternionf> LEFT_ROTATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.QUATERNION_F);
/*     */   private static final TrackedData<Quaternionf> RIGHT_ROTATION = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.QUATERNION_F);
/*     */   private static final TrackedData<Byte> BILLBOARD = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final TrackedData<Integer> BRIGHTNESS = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Float> VIEW_RANGE = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Float> SHADOW_RADIUS = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Float> SHADOW_STRENGTH = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Float> WIDTH = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Float> HEIGHT = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Integer> GLOW_COLOR_OVERRIDE = DataTracker.registerData(DisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final IntSet RENDERING_DATA_IDS = IntSet.of(new int[] { TRANSLATION.id(), SCALE.id(), LEFT_ROTATION.id(), RIGHT_ROTATION.id(), BILLBOARD.id(), BRIGHTNESS.id(), SHADOW_RADIUS.id(), SHADOW_STRENGTH.id() });
/*     */   private static final int DEFAULT_INTERPOLATION_DURATION = 0;
/*     */   private static final int DEFAULT_START_INTERPOLATION = 0;
/*     */   private static final int field_56423 = 0;
/*     */   private static final float field_42376 = 0.0F;
/*     */   private static final float field_42377 = 1.0F;
/*     */   private static final float field_57575 = 1.0F;
/*     */   private static final float field_57576 = 0.0F;
/*     */   private static final float field_57577 = 0.0F;
/*     */   private static final int field_42378 = -1;
/*     */   public static final String TELEPORT_DURATION_KEY = "teleport_duration";
/*     */   public static final String INTERPOLATION_DURATION_KEY = "interpolation_duration";
/*     */   public static final String START_INTERPOLATION_KEY = "start_interpolation";
/*     */   public static final String TRANSFORMATION_NBT_KEY = "transformation";
/*     */   public static final String BILLBOARD_NBT_KEY = "billboard";
/*     */   public static final String BRIGHTNESS_NBT_KEY = "brightness";
/*     */   public static final String VIEW_RANGE_NBT_KEY = "view_range";
/*     */   public static final String SHADOW_RADIUS_NBT_KEY = "shadow_radius";
/*     */   public static final String SHADOW_STRENGTH_NBT_KEY = "shadow_strength";
/*     */   public static final String WIDTH_NBT_KEY = "width";
/*     */   public static final String HEIGHT_NBT_KEY = "height";
/*     */   public static final String GLOW_COLOR_OVERRIDE_NBT_KEY = "glow_color_override";
/*     */   private long interpolationStart;
/*     */   private int interpolationDuration;
/*     */   private float lerpProgress;
/*     */   private Box visibilityBoundingBox;
/*     */   private boolean tooSmallToRender;
/*     */   protected boolean renderingDataSet;
/*     */   private boolean startInterpolationSet;
/*     */   private boolean interpolationDurationSet;
/*     */   @Nullable
/*     */   private RenderState renderProperties;
/*     */   private final PositionInterpolator interpolator;
/*     */   
/*     */   public DisplayEntity(EntityType<?> entityType, World world) {
/*  97 */     super(entityType, world); this.interpolationStart = -2147483648L; this.tooSmallToRender = true; this.interpolator = new PositionInterpolator(this, 0);
/*  98 */     this.noClip = true;
/*  99 */     this.visibilityBoundingBox = getBoundingBox();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 104 */     super.onTrackedDataSet(data);
/* 105 */     if (HEIGHT.equals(data) || WIDTH.equals(data)) {
/* 106 */       updateVisibilityBoundingBox();
/*     */     }
/*     */     
/* 109 */     if (START_INTERPOLATION.equals(data)) {
/* 110 */       this.startInterpolationSet = true;
/*     */     }
/*     */     
/* 113 */     if (TELEPORT_DURATION.equals(data)) {
/* 114 */       this.interpolator.setLerpDuration(getTeleportDuration());
/*     */     }
/*     */     
/* 117 */     if (INTERPOLATION_DURATION.equals(data)) {
/* 118 */       this.interpolationDurationSet = true;
/*     */     }
/*     */     
/* 121 */     if (RENDERING_DATA_IDS.contains(data.id())) {
/* 122 */       this.renderingDataSet = true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   public static AffineTransformation getTransformation(DataTracker dataTracker) {
/* 132 */     Vector3f vector3f = (Vector3f)dataTracker.get(TRANSLATION);
/* 133 */     Quaternionf quaternionf = (Quaternionf)dataTracker.get(LEFT_ROTATION);
/* 134 */     Vector3f vector3f2 = (Vector3f)dataTracker.get(SCALE);
/* 135 */     Quaternionf quaternionf2 = (Quaternionf)dataTracker.get(RIGHT_ROTATION);
/* 136 */     return new AffineTransformation(vector3f, quaternionf, vector3f2, quaternionf2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 141 */     Entity entity = getVehicle();
/* 142 */     if (entity != null && entity.isRemoved()) {
/* 143 */       stopRiding();
/*     */     }
/*     */     
/* 146 */     if ((getWorld()).isClient) {
/* 147 */       if (this.startInterpolationSet) {
/* 148 */         this.startInterpolationSet = false;
/* 149 */         int i = getStartInterpolation();
/* 150 */         this.interpolationStart = (this.age + i);
/*     */       } 
/*     */       
/* 153 */       if (this.interpolationDurationSet) {
/* 154 */         this.interpolationDurationSet = false;
/* 155 */         this.interpolationDuration = getInterpolationDuration();
/*     */       } 
/*     */       
/* 158 */       if (this.renderingDataSet) {
/* 159 */         this.renderingDataSet = false;
/* 160 */         boolean bl = (this.interpolationDuration != 0);
/* 161 */         if (bl && this.renderProperties != null) {
/* 162 */           this.renderProperties = getLerpedRenderState(this.renderProperties, this.lerpProgress);
/*     */         } else {
/* 164 */           this.renderProperties = copyRenderState();
/*     */         } 
/*     */         
/* 167 */         refreshData(bl, this.lerpProgress);
/*     */       } 
/*     */       
/* 170 */       this.interpolator.tick();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionInterpolator getInterpolator() {
/* 176 */     return this.interpolator;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void refreshData(boolean paramBoolean, float paramFloat);
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 183 */     builder.add(TELEPORT_DURATION, Integer.valueOf(0));
/* 184 */     builder.add(START_INTERPOLATION, Integer.valueOf(0));
/* 185 */     builder.add(INTERPOLATION_DURATION, Integer.valueOf(0));
/* 186 */     builder.add(TRANSLATION, new Vector3f());
/* 187 */     builder.add(SCALE, new Vector3f(1.0F, 1.0F, 1.0F));
/* 188 */     builder.add(RIGHT_ROTATION, new Quaternionf());
/* 189 */     builder.add(LEFT_ROTATION, new Quaternionf());
/* 190 */     builder.add(BILLBOARD, Byte.valueOf(BillboardMode.FIXED.getIndex()));
/* 191 */     builder.add(BRIGHTNESS, Integer.valueOf(-1));
/* 192 */     builder.add(VIEW_RANGE, Float.valueOf(1.0F));
/* 193 */     builder.add(SHADOW_RADIUS, Float.valueOf(0.0F));
/* 194 */     builder.add(SHADOW_STRENGTH, Float.valueOf(1.0F));
/* 195 */     builder.add(WIDTH, Float.valueOf(0.0F));
/* 196 */     builder.add(HEIGHT, Float.valueOf(0.0F));
/* 197 */     builder.add(GLOW_COLOR_OVERRIDE, Integer.valueOf(-1));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 202 */     setTransformation(view.read("transformation", AffineTransformation.ANY_CODEC).orElse(AffineTransformation.identity()));
/* 203 */     setInterpolationDuration(view.getInt("interpolation_duration", 0));
/* 204 */     setStartInterpolation(view.getInt("start_interpolation", 0));
/* 205 */     int i = view.getInt("teleport_duration", 0);
/* 206 */     setTeleportDuration(MathHelper.clamp(i, 0, 59));
/* 207 */     setBillboardMode(view.read("billboard", BillboardMode.CODEC).orElse(BillboardMode.FIXED));
/* 208 */     setViewRange(view.getFloat("view_range", 1.0F));
/* 209 */     setShadowRadius(view.getFloat("shadow_radius", 0.0F));
/* 210 */     setShadowStrength(view.getFloat("shadow_strength", 1.0F));
/* 211 */     setDisplayWidth(view.getFloat("width", 0.0F));
/* 212 */     setDisplayHeight(view.getFloat("height", 0.0F));
/* 213 */     setGlowColorOverride(view.getInt("glow_color_override", -1));
/* 214 */     setBrightness(view.read("brightness", Brightness.CODEC).orElse(null));
/*     */   }
/*     */   
/*     */   public final void setTransformation(AffineTransformation transformation) {
/* 218 */     this.dataTracker.set(TRANSLATION, transformation.getTranslation());
/* 219 */     this.dataTracker.set(LEFT_ROTATION, transformation.getLeftRotation());
/* 220 */     this.dataTracker.set(SCALE, transformation.getScale());
/* 221 */     this.dataTracker.set(RIGHT_ROTATION, transformation.getRightRotation());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 226 */     view.put("transformation", AffineTransformation.ANY_CODEC, getTransformation(this.dataTracker));
/* 227 */     view.put("billboard", BillboardMode.CODEC, getBillboardMode());
/* 228 */     view.putInt("interpolation_duration", getInterpolationDuration());
/* 229 */     view.putInt("teleport_duration", getTeleportDuration());
/* 230 */     view.putFloat("view_range", getViewRange());
/* 231 */     view.putFloat("shadow_radius", getShadowRadius());
/* 232 */     view.putFloat("shadow_strength", getShadowStrength());
/* 233 */     view.putFloat("width", getDisplayWidth());
/* 234 */     view.putFloat("height", getDisplayHeight());
/* 235 */     view.putInt("glow_color_override", getGlowColorOverride());
/* 236 */     view.putNullable("brightness", Brightness.CODEC, getBrightnessUnpacked());
/*     */   }
/*     */   
/*     */   public Box getVisibilityBoundingBox() {
/* 240 */     return this.visibilityBoundingBox;
/*     */   }
/*     */   
/*     */   public boolean shouldRender() {
/* 244 */     return !this.tooSmallToRender;
/*     */   }
/*     */ 
/*     */   
/*     */   public PistonBehavior getPistonBehavior() {
/* 249 */     return PistonBehavior.IGNORE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canAvoidTraps() {
/* 254 */     return true;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public RenderState getRenderState() {
/* 259 */     return this.renderProperties;
/*     */   }
/*     */   
/*     */   public final void setInterpolationDuration(int interpolationDuration) {
/* 263 */     this.dataTracker.set(INTERPOLATION_DURATION, Integer.valueOf(interpolationDuration));
/*     */   }
/*     */   
/*     */   public final int getInterpolationDuration() {
/* 267 */     return ((Integer)this.dataTracker.get(INTERPOLATION_DURATION)).intValue();
/*     */   }
/*     */   
/*     */   public final void setStartInterpolation(int startInterpolation) {
/* 271 */     this.dataTracker.set(START_INTERPOLATION, Integer.valueOf(startInterpolation), true);
/*     */   }
/*     */   
/*     */   public final int getStartInterpolation() {
/* 275 */     return ((Integer)this.dataTracker.get(START_INTERPOLATION)).intValue();
/*     */   }
/*     */   
/*     */   public final void setTeleportDuration(int teleportDuration) {
/* 279 */     this.dataTracker.set(TELEPORT_DURATION, Integer.valueOf(teleportDuration));
/*     */   }
/*     */   
/*     */   public final int getTeleportDuration() {
/* 283 */     return ((Integer)this.dataTracker.get(TELEPORT_DURATION)).intValue();
/*     */   }
/*     */   
/*     */   public final void setBillboardMode(BillboardMode billboardMode) {
/* 287 */     this.dataTracker.set(BILLBOARD, Byte.valueOf(billboardMode.getIndex()));
/*     */   }
/*     */   
/*     */   public final BillboardMode getBillboardMode() {
/* 291 */     return BillboardMode.FROM_INDEX.apply(((Byte)this.dataTracker.get(BILLBOARD)).byteValue());
/*     */   }
/*     */   
/*     */   public final void setBrightness(@Nullable Brightness brightness) {
/* 295 */     this.dataTracker.set(BRIGHTNESS, Integer.valueOf((brightness != null) ? brightness.pack() : -1));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public final Brightness getBrightnessUnpacked() {
/* 300 */     int i = ((Integer)this.dataTracker.get(BRIGHTNESS)).intValue();
/* 301 */     return (i != -1) ? Brightness.unpack(i) : null;
/*     */   }
/*     */   
/*     */   public final int getBrightness() {
/* 305 */     return ((Integer)this.dataTracker.get(BRIGHTNESS)).intValue();
/*     */   }
/*     */   
/*     */   public final void setViewRange(float viewRange) {
/* 309 */     this.dataTracker.set(VIEW_RANGE, Float.valueOf(viewRange));
/*     */   }
/*     */   
/*     */   public final float getViewRange() {
/* 313 */     return ((Float)this.dataTracker.get(VIEW_RANGE)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setShadowRadius(float shadowRadius) {
/* 317 */     this.dataTracker.set(SHADOW_RADIUS, Float.valueOf(shadowRadius));
/*     */   }
/*     */   
/*     */   public final float getShadowRadius() {
/* 321 */     return ((Float)this.dataTracker.get(SHADOW_RADIUS)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setShadowStrength(float shadowStrength) {
/* 325 */     this.dataTracker.set(SHADOW_STRENGTH, Float.valueOf(shadowStrength));
/*     */   }
/*     */   
/*     */   public final float getShadowStrength() {
/* 329 */     return ((Float)this.dataTracker.get(SHADOW_STRENGTH)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setDisplayWidth(float width) {
/* 333 */     this.dataTracker.set(WIDTH, Float.valueOf(width));
/*     */   }
/*     */   
/*     */   public final float getDisplayWidth() {
/* 337 */     return ((Float)this.dataTracker.get(WIDTH)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setDisplayHeight(float height) {
/* 341 */     this.dataTracker.set(HEIGHT, Float.valueOf(height));
/*     */   }
/*     */   
/*     */   public final int getGlowColorOverride() {
/* 345 */     return ((Integer)this.dataTracker.get(GLOW_COLOR_OVERRIDE)).intValue();
/*     */   }
/*     */   
/*     */   public final void setGlowColorOverride(int glowColorOverride) {
/* 349 */     this.dataTracker.set(GLOW_COLOR_OVERRIDE, Integer.valueOf(glowColorOverride));
/*     */   }
/*     */   
/*     */   public float getLerpProgress(float tickProgress) {
/* 353 */     int i = this.interpolationDuration;
/* 354 */     if (i <= 0) {
/* 355 */       return 1.0F;
/*     */     }
/* 357 */     float f = (float)(this.age - this.interpolationStart);
/* 358 */     float g = f + tickProgress;
/* 359 */     float h = MathHelper.clamp(MathHelper.getLerpProgress(g, 0.0F, i), 0.0F, 1.0F);
/* 360 */     this.lerpProgress = h;
/* 361 */     return h;
/*     */   }
/*     */ 
/*     */   
/*     */   public final float getDisplayHeight() {
/* 366 */     return ((Float)this.dataTracker.get(HEIGHT)).floatValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(double x, double y, double z) {
/* 371 */     super.setPosition(x, y, z);
/* 372 */     updateVisibilityBoundingBox();
/*     */   }
/*     */   
/*     */   private void updateVisibilityBoundingBox() {
/* 376 */     float f = getDisplayWidth();
/* 377 */     float g = getDisplayHeight();
/* 378 */     this.tooSmallToRender = (f == 0.0F || g == 0.0F);
/* 379 */     float h = f / 2.0F;
/* 380 */     double d = getX();
/* 381 */     double e = getY();
/* 382 */     double i = getZ();
/* 383 */     this.visibilityBoundingBox = new Box(d - h, e, i - h, d + h, e + g, i + h);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 388 */     return (distance < MathHelper.square(getViewRange() * 64.0D * getRenderDistanceMultiplier()));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTeamColorValue() {
/* 393 */     int i = getGlowColorOverride();
/* 394 */     return (i != -1) ? i : super.getTeamColorValue();
/*     */   }
/*     */   
/*     */   private RenderState copyRenderState() {
/* 398 */     return new RenderState(
/* 399 */         AbstractInterpolator.constant(getTransformation(this.dataTracker)), 
/* 400 */         getBillboardMode(), 
/* 401 */         getBrightness(), 
/* 402 */         FloatLerper.constant(getShadowRadius()), 
/* 403 */         FloatLerper.constant(getShadowStrength()), 
/* 404 */         getGlowColorOverride());
/*     */   }
/*     */ 
/*     */   
/*     */   private RenderState getLerpedRenderState(RenderState state, float lerpProgress) {
/* 409 */     AffineTransformation affineTransformation = state.transformation.interpolate(lerpProgress);
/* 410 */     float f = state.shadowRadius.lerp(lerpProgress);
/* 411 */     float g = state.shadowStrength.lerp(lerpProgress);
/* 412 */     return new RenderState(new AffineTransformationInterpolator(affineTransformation, 
/* 413 */           getTransformation(this.dataTracker)), 
/* 414 */         getBillboardMode(), 
/* 415 */         getBrightness(), new FloatLerperImpl(f, 
/* 416 */           getShadowRadius()), new FloatLerperImpl(g, 
/* 417 */           getShadowStrength()), 
/* 418 */         getGlowColorOverride());
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface AbstractInterpolator<T>
/*     */   {
/*     */     static <T> AbstractInterpolator<T> constant(T value) {
/* 425 */       return delta -> object;
/*     */     }
/*     */     T interpolate(float param1Float); }
/*     */   private static final class AffineTransformationInterpolator extends Record implements AbstractInterpolator<AffineTransformation> { private final AffineTransformation previous; private final AffineTransformation current;
/*     */     AffineTransformationInterpolator(AffineTransformation affineTransformation, AffineTransformation affineTransformation2) {
/*     */       this.previous = affineTransformation;
/*     */       this.current = affineTransformation2;
/*     */     }
/*     */     
/* 434 */     public AffineTransformation interpolate(float f) { return (f >= 1.0D) ? this.current : this.previous.interpolate(this.current, f); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$AffineTransformationInterpolator;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public AffineTransformation previous() { return this.previous; }
/*     */     public AffineTransformation current() { return this.current; } }
/*     */   private static final class ArgbLerper extends Record implements IntLerper { private final int previous; private final int current;
/*     */     ArgbLerper(int i, int j) { this.previous = i;
/*     */       this.current = j; }
/* 441 */     public int lerp(float delta) { return ColorHelper.lerp(delta, this.previous, this.current); }
/*     */      public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ArgbLerper;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int previous() {
/*     */       return this.previous;
/*     */     }
/*     */     public int current() {
/*     */       return this.current;
/*     */     } }
/*     */   public enum BillboardMode implements StringIdentifiable { FIXED((byte)0, "fixed"),
/*     */     VERTICAL((byte)1, "vertical"),
/*     */     HORIZONTAL((byte)2, "horizontal"),
/*     */     CENTER((byte)3, "center"); public static final Codec<BillboardMode> CODEC = (Codec<BillboardMode>)StringIdentifiable.createCodec(BillboardMode::values); public static final IntFunction<BillboardMode> FROM_INDEX = ValueLists.createIndexToValueFunction(BillboardMode::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); private final byte index; private final String name;
/*     */     BillboardMode(byte index, String name) {
/* 459 */       this.name = name;
/* 460 */       this.index = index;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 465 */       return this.name;
/*     */     }
/*     */     
/*     */     byte getIndex() {
/* 469 */       return this.index;
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */   
/*     */   public static class BlockDisplayEntity extends DisplayEntity { public static final String BLOCK_STATE_NBT_KEY = "block_state";
/*     */     private static final TrackedData<BlockState> BLOCK_STATE = DataTracker.registerData(BlockDisplayEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);
/*     */     @Nullable
/*     */     private Data data;
/*     */     
/*     */     public BlockDisplayEntity(EntityType<?> entityType, World world) {
/* 482 */       super(entityType, world);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void initDataTracker(DataTracker.Builder builder) {
/* 487 */       super.initDataTracker(builder);
/* 488 */       builder.add(BLOCK_STATE, Blocks.AIR.getDefaultState());
/*     */     }
/*     */ 
/*     */     
/*     */     public void onTrackedDataSet(TrackedData<?> data) {
/* 493 */       super.onTrackedDataSet(data);
/* 494 */       if (data.equals(BLOCK_STATE)) {
/* 495 */         this.renderingDataSet = true;
/*     */       }
/*     */     }
/*     */     
/*     */     public final BlockState getBlockState() {
/* 500 */       return (BlockState)this.dataTracker.get(BLOCK_STATE);
/*     */     }
/*     */     
/*     */     public final void setBlockState(BlockState state) {
/* 504 */       this.dataTracker.set(BLOCK_STATE, state);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void readCustomData(ReadView view) {
/* 509 */       super.readCustomData(view);
/* 510 */       setBlockState(view.read("block_state", BlockState.CODEC).orElse(Blocks.AIR.getDefaultState()));
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeCustomData(WriteView view) {
/* 515 */       super.writeCustomData(view);
/* 516 */       view.put("block_state", BlockState.CODEC, getBlockState());
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Data getData() {
/* 521 */       return this.data;
/*     */     }
/*     */     
/*     */     protected void refreshData(boolean shouldLerp, float lerpProgress)
/*     */     {
/* 526 */       this.data = new Data(getBlockState());
/*     */     } public static final class Data extends Record {
/*     */       private final BlockState blockState; public Data(BlockState blockState) { this.blockState = blockState; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data; } public final boolean equals(Object object) {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;
/*     */         //   0	8	1	object	Ljava/lang/Object;
/*     */       }
/*     */       public BlockState blockState() {
/*     */         return this.blockState;
/*     */       } } }
/*     */   @FunctionalInterface
/*     */   public static interface FloatLerper { static FloatLerper constant(float value) {
/* 536 */       return delta -> f;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     float lerp(float param1Float); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface IntLerper
/*     */   {
/*     */     static IntLerper constant(int value) {
/* 552 */       return delta -> i;
/*     */     }
/*     */     int lerp(float param1Float); }
/*     */   private static final class IntLerperImpl extends Record implements IntLerper { private final int previous; private final int current;
/*     */     IntLerperImpl(int i, int j) {
/*     */       this.previous = i;
/*     */       this.current = j;
/*     */     }
/*     */     public int lerp(float delta) {
/* 561 */       return MathHelper.lerp(delta, this.previous, this.current);
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$IntLerperImpl;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int previous() {
/*     */       return this.previous;
/*     */     } public int current() {
/*     */       return this.current;
/*     */     } } public static class ItemDisplayEntity extends DisplayEntity { private static final String ITEM_NBT_KEY = "item"; private static final String ITEM_DISPLAY_NBT_KEY = "item_display"; private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(ItemDisplayEntity.class, TrackedDataHandlerRegistry.ITEM_STACK); private static final TrackedData<Byte> ITEM_DISPLAY = DataTracker.registerData(ItemDisplayEntity.class, TrackedDataHandlerRegistry.BYTE); private final StackReference stackReference; @Nullable
/*     */     private Data data;
/*     */     public ItemDisplayEntity(EntityType<?> entityType, World world) {
/* 575 */       super(entityType, world); this.stackReference = StackReference.of(this::getItemStack, this::setItemStack);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void initDataTracker(DataTracker.Builder builder) {
/* 580 */       super.initDataTracker(builder);
/* 581 */       builder.add(ITEM, ItemStack.EMPTY);
/* 582 */       builder.add(ITEM_DISPLAY, Byte.valueOf(ItemDisplayContext.NONE.getIndex()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void onTrackedDataSet(TrackedData<?> data) {
/* 587 */       super.onTrackedDataSet(data);
/* 588 */       if (ITEM.equals(data) || ITEM_DISPLAY.equals(data)) {
/* 589 */         this.renderingDataSet = true;
/*     */       }
/*     */     }
/*     */     
/*     */     public final ItemStack getItemStack() {
/* 594 */       return (ItemStack)this.dataTracker.get(ITEM);
/*     */     }
/*     */     
/*     */     public final void setItemStack(ItemStack stack) {
/* 598 */       this.dataTracker.set(ITEM, stack);
/*     */     }
/*     */     
/*     */     public final void setItemDisplayContext(ItemDisplayContext context) {
/* 602 */       this.dataTracker.set(ITEM_DISPLAY, Byte.valueOf(context.getIndex()));
/*     */     }
/*     */     
/*     */     public final ItemDisplayContext getItemDisplayContext() {
/* 606 */       return ItemDisplayContext.FROM_INDEX.apply(((Byte)this.dataTracker.get(ITEM_DISPLAY)).byteValue());
/*     */     }
/*     */ 
/*     */     
/*     */     protected void readCustomData(ReadView view) {
/* 611 */       super.readCustomData(view);
/* 612 */       setItemStack(view.read("item", ItemStack.CODEC).orElse(ItemStack.EMPTY));
/* 613 */       setItemDisplayContext(view.read("item_display", ItemDisplayContext.CODEC).orElse(ItemDisplayContext.NONE));
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeCustomData(WriteView view) {
/* 618 */       super.writeCustomData(view);
/* 619 */       ItemStack itemStack = getItemStack();
/* 620 */       if (!itemStack.isEmpty()) {
/* 621 */         view.put("item", ItemStack.CODEC, itemStack);
/*     */       }
/*     */       
/* 624 */       view.put("item_display", ItemDisplayContext.CODEC, getItemDisplayContext());
/*     */     }
/*     */ 
/*     */     
/*     */     public StackReference getStackReference(int mappedIndex) {
/* 629 */       return (mappedIndex == 0) ? this.stackReference : StackReference.EMPTY;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Data getData() {
/* 634 */       return this.data;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void refreshData(boolean shouldLerp, float lerpProgress) {
/* 639 */       ItemStack itemStack = getItemStack();
/* 640 */       itemStack.setHolder(this);
/* 641 */       this.data = new Data(itemStack, getItemDisplayContext());
/*     */     }
/*     */     public static final class Data extends Record {
/*     */       private final ItemStack itemStack; private final ItemDisplayContext itemTransform;
/*     */       public Data(ItemStack itemStack, ItemDisplayContext itemDisplayContext) {
/*     */         this.itemStack = itemStack;
/*     */         this.itemTransform = itemDisplayContext;
/*     */       }
/*     */       public final String toString() {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */       }
/*     */       public final int hashCode() {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */       }
/*     */       public final boolean equals(Object object) {
/*     */         // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */         //   0	8	1	object	Ljava/lang/Object;
/*     */       }
/*     */       public ItemStack itemStack() {
/*     */         return this.itemStack;
/*     */       }
/*     */       public ItemDisplayContext itemTransform() {
/*     */         return this.itemTransform;
/*     */       } } }
/*     */   public static class TextDisplayEntity extends DisplayEntity { public static final String TEXT_NBT_KEY = "text"; private static final String LINE_WIDTH_NBT_KEY = "line_width"; private static final String TEXT_OPACITY_NBT_KEY = "text_opacity"; private static final String BACKGROUND_NBT_KEY = "background"; private static final String SHADOW_NBT_KEY = "shadow"; private static final String SEE_THROUGH_NBT_KEY = "see_through";
/*     */     private static final String DEFAULT_BACKGROUND_NBT_KEY = "default_background";
/*     */     private static final String ALIGNMENT_NBT_KEY = "alignment";
/*     */     public static final byte SHADOW_FLAG = 1;
/*     */     public static final byte SEE_THROUGH_FLAG = 2;
/*     */     public static final byte DEFAULT_BACKGROUND_FLAG = 4;
/*     */     public static final byte LEFT_ALIGNMENT_FLAG = 8;
/*     */     public static final byte RIGHT_ALIGNMENT_FLAG = 16;
/*     */     private static final byte INITIAL_TEXT_OPACITY = -1;
/*     */     public static final int INITIAL_BACKGROUND = 1073741824;
/*     */     private static final int DEFAULT_LINE_WIDTH = 200;
/*     */     private static final TrackedData<Text> TEXT = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.TEXT_COMPONENT);
/*     */     private static final TrackedData<Integer> LINE_WIDTH = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */     private static final TrackedData<Integer> BACKGROUND = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */     private static final TrackedData<Byte> TEXT_OPACITY = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */     private static final TrackedData<Byte> TEXT_DISPLAY_FLAGS = DataTracker.registerData(TextDisplayEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */     private static final IntSet TEXT_RENDERING_DATA_IDS = IntSet.of(new int[] { TEXT.id(), LINE_WIDTH.id(), BACKGROUND.id(), TEXT_OPACITY.id(), TEXT_DISPLAY_FLAGS.id() });
/*     */     @Nullable
/*     */     private TextLines textLines;
/*     */     @Nullable
/*     */     private Data data;
/*     */     
/*     */     public TextDisplayEntity(EntityType<?> entityType, World world) {
/* 687 */       super(entityType, world);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void initDataTracker(DataTracker.Builder builder) {
/* 692 */       super.initDataTracker(builder);
/* 693 */       builder.add(TEXT, Text.empty());
/* 694 */       builder.add(LINE_WIDTH, Integer.valueOf(200));
/* 695 */       builder.add(BACKGROUND, Integer.valueOf(1073741824));
/* 696 */       builder.add(TEXT_OPACITY, Byte.valueOf((byte)-1));
/* 697 */       builder.add(TEXT_DISPLAY_FLAGS, Byte.valueOf((byte)0));
/*     */     }
/*     */ 
/*     */     
/*     */     public void onTrackedDataSet(TrackedData<?> data) {
/* 702 */       super.onTrackedDataSet(data);
/* 703 */       if (TEXT_RENDERING_DATA_IDS.contains(data.id())) {
/* 704 */         this.renderingDataSet = true;
/*     */       }
/*     */     }
/*     */     
/*     */     public final Text getText() {
/* 709 */       return (Text)this.dataTracker.get(TEXT);
/*     */     }
/*     */     
/*     */     public final void setText(Text text) {
/* 713 */       this.dataTracker.set(TEXT, text);
/*     */     }
/*     */     
/*     */     public final int getLineWidth() {
/* 717 */       return ((Integer)this.dataTracker.get(LINE_WIDTH)).intValue();
/*     */     }
/*     */     
/*     */     public final void setLineWidth(int lineWidth) {
/* 721 */       this.dataTracker.set(LINE_WIDTH, Integer.valueOf(lineWidth));
/*     */     }
/*     */     
/*     */     public final byte getTextOpacity() {
/* 725 */       return ((Byte)this.dataTracker.get(TEXT_OPACITY)).byteValue();
/*     */     }
/*     */     
/*     */     public final void setTextOpacity(byte textOpacity) {
/* 729 */       this.dataTracker.set(TEXT_OPACITY, Byte.valueOf(textOpacity));
/*     */     }
/*     */     
/*     */     public final int getBackground() {
/* 733 */       return ((Integer)this.dataTracker.get(BACKGROUND)).intValue();
/*     */     }
/*     */     
/*     */     public final void setBackground(int background) {
/* 737 */       this.dataTracker.set(BACKGROUND, Integer.valueOf(background));
/*     */     }
/*     */     
/*     */     public final byte getDisplayFlags() {
/* 741 */       return ((Byte)this.dataTracker.get(TEXT_DISPLAY_FLAGS)).byteValue();
/*     */     }
/*     */     
/*     */     public final void setDisplayFlags(byte flags) {
/* 745 */       this.dataTracker.set(TEXT_DISPLAY_FLAGS, Byte.valueOf(flags));
/*     */     }
/*     */     
/*     */     private static byte readFlag(byte flags, ReadView view, String nbtKey, byte flag) {
/* 749 */       return view.getBoolean(nbtKey, false) ? (byte)(flags | flag) : flags;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void readCustomData(ReadView view) {
/* 754 */       super.readCustomData(view);
/* 755 */       setLineWidth(view.getInt("line_width", 200));
/* 756 */       setTextOpacity(view.getByte("text_opacity", (byte)-1));
/* 757 */       setBackground(view.getInt("background", 1073741824));
/* 758 */       byte b = readFlag((byte)0, view, "shadow", (byte)1);
/* 759 */       b = readFlag(b, view, "see_through", (byte)2);
/* 760 */       b = readFlag(b, view, "default_background", (byte)4);
/* 761 */       Optional<TextAlignment> optional = view.read("alignment", TextAlignment.CODEC);
/* 762 */       if (optional.isPresent()) {
/* 763 */         switch (((TextAlignment)optional.get()).ordinal()) { default: throw new MatchException(null, null);
/*     */           case 0: 
/*     */           case 1: 
/* 766 */           case 2: break; }  b = (byte)(b | 0x10);
/*     */       } 
/*     */ 
/*     */       
/* 770 */       setDisplayFlags(b);
/* 771 */       Optional<Text> optional2 = view.read("text", TextCodecs.CODEC);
/* 772 */       if (optional2.isPresent()) {
/*     */         try {
/* 774 */           World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 775 */             ServerCommandSource serverCommandSource = getCommandSource(serverWorld).withLevel(2);
/* 776 */             MutableText mutableText = Texts.parse(serverCommandSource, optional2.get(), this, 0);
/* 777 */             setText((Text)mutableText); }
/*     */           else
/* 779 */           { setText((Text)Text.empty()); }
/*     */         
/* 781 */         } catch (Exception exception) {
/* 782 */           DisplayEntity.LOGGER.warn("Failed to parse display entity text {}", optional2, exception);
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/*     */     private static void writeFlag(byte flags, WriteView view, String nbtKey, byte flag) {
/* 788 */       view.putBoolean(nbtKey, ((flags & flag) != 0));
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeCustomData(WriteView view) {
/* 793 */       super.writeCustomData(view);
/* 794 */       view.put("text", TextCodecs.CODEC, getText());
/* 795 */       view.putInt("line_width", getLineWidth());
/* 796 */       view.putInt("background", getBackground());
/* 797 */       view.putByte("text_opacity", getTextOpacity());
/* 798 */       byte b = getDisplayFlags();
/* 799 */       writeFlag(b, view, "shadow", (byte)1);
/* 800 */       writeFlag(b, view, "see_through", (byte)2);
/* 801 */       writeFlag(b, view, "default_background", (byte)4);
/* 802 */       view.put("alignment", TextAlignment.CODEC, getAlignment(b));
/*     */     }
/*     */ 
/*     */     
/*     */     protected void refreshData(boolean shouldLerp, float lerpProgress) {
/* 807 */       if (shouldLerp && this.data != null) {
/* 808 */         this.data = getLerpedRenderState(this.data, lerpProgress);
/*     */       } else {
/* 810 */         this.data = copyData();
/*     */       } 
/*     */       
/* 813 */       this.textLines = null;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Data getData() {
/* 818 */       return this.data;
/*     */     }
/*     */     
/*     */     private Data copyData() {
/* 822 */       return new Data(
/* 823 */           getText(), 
/* 824 */           getLineWidth(), 
/* 825 */           DisplayEntity.IntLerper.constant(getTextOpacity()), 
/* 826 */           DisplayEntity.IntLerper.constant(getBackground()), 
/* 827 */           getDisplayFlags());
/*     */     }
/*     */ 
/*     */     
/*     */     private Data getLerpedRenderState(Data data, float lerpProgress) {
/* 832 */       int i = data.backgroundColor.lerp(lerpProgress);
/* 833 */       int j = data.textOpacity.lerp(lerpProgress);
/* 834 */       return new Data(
/* 835 */           getText(), 
/* 836 */           getLineWidth(), new DisplayEntity.IntLerperImpl(j, 
/* 837 */             getTextOpacity()), new DisplayEntity.ArgbLerper(i, 
/* 838 */             getBackground()), 
/* 839 */           getDisplayFlags());
/*     */     }
/*     */ 
/*     */     
/*     */     public TextLines splitLines(LineSplitter splitter) {
/* 844 */       if (this.textLines == null) {
/* 845 */         if (this.data != null) {
/* 846 */           this.textLines = splitter.split(this.data.text(), this.data.lineWidth());
/*     */         } else {
/* 848 */           this.textLines = new TextLines(List.of(), 0);
/*     */         } 
/*     */       }
/*     */       
/* 852 */       return this.textLines;
/*     */     }
/*     */     
/*     */     public static TextAlignment getAlignment(byte flags) {
/* 856 */       if ((flags & 0x8) != 0) {
/* 857 */         return TextAlignment.LEFT;
/*     */       }
/* 859 */       return ((flags & 0x10) != 0) ? TextAlignment.RIGHT : TextAlignment.CENTER;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public enum TextAlignment
/*     */       implements StringIdentifiable
/*     */     {
/*     */       CENTER("center"),
/*     */       LEFT("left"),
/*     */       RIGHT("right");
/*     */ 
/*     */ 
/*     */       
/*     */       public static final Codec<TextAlignment> CODEC = (Codec<TextAlignment>)StringIdentifiable.createCodec(TextAlignment::values);
/*     */ 
/*     */       
/*     */       private final String name;
/*     */ 
/*     */ 
/*     */       
/*     */       TextAlignment(String name) {
/* 882 */         this.name = name;
/*     */       }
/*     */       static {
/*     */       
/*     */       }
/* 887 */       public String asString() { return this.name; } } public static final class Data extends Record { private final Text text; private final int lineWidth; final DisplayEntity.IntLerper textOpacity; final DisplayEntity.IntLerper backgroundColor; private final byte flags; public Data(Text text, int i, DisplayEntity.IntLerper intLerper, DisplayEntity.IntLerper intLerper2, byte b) { this.text = text; this.lineWidth = i; this.textOpacity = intLerper; this.backgroundColor = intLerper2; this.flags = b; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$Data;
/*     */         //   0	8	1	object	Ljava/lang/Object; } public Text text() { return this.text; } public int lineWidth() { return this.lineWidth; } public DisplayEntity.IntLerper textOpacity() { return this.textOpacity; } public DisplayEntity.IntLerper backgroundColor() { return this.backgroundColor; } public byte flags() { return this.flags; } } public static final class TextLines extends Record { private final List<DisplayEntity.TextDisplayEntity.TextLine> lines; private final int width; public TextLines(List<DisplayEntity.TextDisplayEntity.TextLine> list, int i) { this.lines = list; this.width = i; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLines;
/*     */         //   0	8	1	object	Ljava/lang/Object; } public List<DisplayEntity.TextDisplayEntity.TextLine> lines() { return this.lines; } public int width() { return this.width; } } @FunctionalInterface public static interface LineSplitter { DisplayEntity.TextDisplayEntity.TextLines split(Text param2Text, int param2Int); } public static final class TextLine extends Record { private final OrderedText contents; private final int width; public TextLine(OrderedText orderedText, int i) { this.contents = orderedText; this.width = i; } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$TextDisplayEntity$TextLine;
/* 887 */         //   0	8	1	object	Ljava/lang/Object; } public OrderedText contents() { return this.contents; } public int width() { return this.width; } } } public enum TextAlignment implements StringIdentifiable { CENTER("center"), LEFT("left"), RIGHT("right"); public static final Codec<TextAlignment> CODEC = (Codec<TextAlignment>)StringIdentifiable.createCodec(TextAlignment::values); public String asString() { return this.name; } private final String name; TextAlignment(String name) { this.name = name; } static {  } } private static final class FloatLerperImpl extends Record implements FloatLerper { private final float previous; private final float current; FloatLerperImpl(float f, float g) { this.previous = f; this.current = g; } public float lerp(float delta) { return MathHelper.lerp(delta, this.previous, this.current); }
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$FloatLerperImpl;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public float previous() {
/*     */       return this.previous;
/*     */     }
/*     */     
/*     */     public float current() {
/*     */       return this.current;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class RenderState extends Record {
/*     */     final DisplayEntity.AbstractInterpolator<AffineTransformation> transformation;
/*     */     private final DisplayEntity.BillboardMode billboardConstraints;
/*     */     private final int brightnessOverride;
/*     */     final DisplayEntity.FloatLerper shadowRadius;
/*     */     final DisplayEntity.FloatLerper shadowStrength;
/*     */     private final int glowColorOverride;
/*     */     
/*     */     public RenderState(DisplayEntity.AbstractInterpolator<AffineTransformation> abstractInterpolator, DisplayEntity.BillboardMode billboardMode, int i, DisplayEntity.FloatLerper floatLerper, DisplayEntity.FloatLerper floatLerper2, int j) {
/*     */       this.transformation = abstractInterpolator;
/*     */       this.billboardConstraints = billboardMode;
/*     */       this.brightnessOverride = i;
/*     */       this.shadowRadius = floatLerper;
/*     */       this.shadowStrength = floatLerper2;
/*     */       this.glowColorOverride = j;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$RenderState;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public DisplayEntity.AbstractInterpolator<AffineTransformation> transformation() {
/*     */       return this.transformation;
/*     */     }
/*     */     
/*     */     public DisplayEntity.BillboardMode billboardConstraints() {
/*     */       return this.billboardConstraints;
/*     */     }
/*     */     
/*     */     public int brightnessOverride() {
/*     */       return this.brightnessOverride;
/*     */     }
/*     */     
/*     */     public DisplayEntity.FloatLerper shadowRadius() {
/*     */       return this.shadowRadius;
/*     */     }
/*     */     
/*     */     public DisplayEntity.FloatLerper shadowStrength() {
/*     */       return this.shadowStrength;
/*     */     }
/*     */     
/*     */     public int glowColorOverride() {
/*     */       return this.glowColorOverride;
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
/*     */   @FunctionalInterface
/*     */   public static interface LineSplitter {
/*     */     DisplayEntity.TextDisplayEntity.TextLines split(Text param1Text, int param1Int);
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
/*     */   
/*     */   public static final class Data extends Record {
/*     */     private final BlockState blockState;
/*     */     
/*     */     public Data(BlockState blockState) {
/*     */       this.blockState = blockState;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$BlockDisplayEntity$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockState blockState() {
/*     */       return this.blockState;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Data extends Record {
/*     */     private final ItemStack itemStack;
/*     */     private final ItemDisplayContext itemTransform;
/*     */     
/*     */     public Data(ItemStack itemStack, ItemDisplayContext itemDisplayContext) {
/*     */       this.itemStack = itemStack;
/*     */       this.itemTransform = itemDisplayContext;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/DisplayEntity$ItemDisplayEntity$Data;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public ItemStack itemStack() {
/*     */       return this.itemStack;
/*     */     }
/*     */     
/*     */     public ItemDisplayContext itemTransform() {
/*     */       return this.itemTransform;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\DisplayEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */