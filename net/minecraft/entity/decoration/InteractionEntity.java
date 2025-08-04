/*     */ package net.minecraft.entity.decoration;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.entity.Attackable;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Targeter;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class InteractionEntity extends Entity implements Attackable, Targeter {
/*     */   private static final TrackedData<Float> WIDTH = DataTracker.registerData(InteractionEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Float> HEIGHT = DataTracker.registerData(InteractionEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*     */   private static final TrackedData<Boolean> RESPONSE = DataTracker.registerData(InteractionEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final String WIDTH_KEY = "width";
/*     */   private static final String HEIGHT_KEY = "height";
/*     */   private static final String ATTACK_KEY = "attack";
/*     */   private static final String INTERACTION_KEY = "interaction";
/*     */   private static final String RESPONSE_KEY = "response";
/*     */   private static final float DEFAULT_WIDTH = 1.0F;
/*     */   private static final float DEFAULT_HEIGHT = 1.0F;
/*     */   private static final boolean DEFAULT_RESPONSE = false;
/*     */   @Nullable
/*     */   private Interaction attack;
/*     */   @Nullable
/*     */   private Interaction interaction;
/*     */   
/*     */   public InteractionEntity(EntityType<?> entityType, World world) {
/*  50 */     super(entityType, world);
/*  51 */     this.noClip = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  56 */     builder.add(WIDTH, Float.valueOf(1.0F));
/*  57 */     builder.add(HEIGHT, Float.valueOf(1.0F));
/*  58 */     builder.add(RESPONSE, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  63 */     setInteractionWidth(view.getFloat("width", 1.0F));
/*  64 */     setInteractionHeight(view.getFloat("height", 1.0F));
/*  65 */     this.attack = view.read("attack", Interaction.CODEC).orElse(null);
/*  66 */     this.interaction = view.read("interaction", Interaction.CODEC).orElse(null);
/*  67 */     setResponse(view.getBoolean("response", false));
/*  68 */     setBoundingBox(calculateBoundingBox());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  73 */     view.putFloat("width", getInteractionWidth());
/*  74 */     view.putFloat("height", getInteractionHeight());
/*  75 */     view.putNullable("attack", Interaction.CODEC, this.attack);
/*  76 */     view.putNullable("interaction", Interaction.CODEC, this.interaction);
/*  77 */     view.putBoolean("response", shouldRespond());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/*  82 */     super.onTrackedDataSet(data);
/*  83 */     if (HEIGHT.equals(data) || WIDTH.equals(data)) {
/*  84 */       calculateDimensions();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeHitByProjectile() {
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/*  95 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public PistonBehavior getPistonBehavior() {
/* 100 */     return PistonBehavior.IGNORE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canAvoidTraps() {
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleAttack(Entity attacker) {
/* 110 */     if (attacker instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)attacker;
/* 111 */       this.attack = new Interaction(playerEntity.getUuid(), getWorld().getTime());
/* 112 */       if (playerEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)playerEntity;
/* 113 */         Criteria.PLAYER_HURT_ENTITY.trigger(serverPlayerEntity, this, playerEntity.getDamageSources().generic(), 1.0F, 1.0F, false); }
/*     */ 
/*     */       
/* 116 */       return !shouldRespond(); }
/*     */     
/* 118 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/* 129 */     if ((getWorld()).isClient) {
/* 130 */       return shouldRespond() ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.CONSUME;
/*     */     }
/* 132 */     this.interaction = new Interaction(player.getUuid(), getWorld().getTime());
/* 133 */     return (ActionResult)ActionResult.CONSUME;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {}
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getLastAttacker() {
/* 144 */     return (LivingEntity)((this.attack != null) ? getWorld().getPlayerByUuid(this.attack.player()) : null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget() {
/* 150 */     return (LivingEntity)((this.interaction != null) ? getWorld().getPlayerByUuid(this.interaction.player()) : null);
/*     */   }
/*     */   
/*     */   public final void setInteractionWidth(float width) {
/* 154 */     this.dataTracker.set(WIDTH, Float.valueOf(width));
/*     */   }
/*     */   
/*     */   public final float getInteractionWidth() {
/* 158 */     return ((Float)this.dataTracker.get(WIDTH)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setInteractionHeight(float height) {
/* 162 */     this.dataTracker.set(HEIGHT, Float.valueOf(height));
/*     */   }
/*     */   
/*     */   public final float getInteractionHeight() {
/* 166 */     return ((Float)this.dataTracker.get(HEIGHT)).floatValue();
/*     */   }
/*     */   
/*     */   public final void setResponse(boolean response) {
/* 170 */     this.dataTracker.set(RESPONSE, Boolean.valueOf(response));
/*     */   }
/*     */   
/*     */   public final boolean shouldRespond() {
/* 174 */     return ((Boolean)this.dataTracker.get(RESPONSE)).booleanValue();
/*     */   }
/*     */   
/*     */   private EntityDimensions getDimensions() {
/* 178 */     return EntityDimensions.changing(getInteractionWidth(), getInteractionHeight());
/*     */   }
/*     */   
/*     */   public EntityDimensions getDimensions(EntityPose pose)
/*     */   {
/* 183 */     return getDimensions();
/*     */   } private static final class Interaction extends Record { private final UUID player; private final long timestamp; public static final Codec<Interaction> CODEC; Interaction(UUID uUID, long l) {
/*     */       this.player = uUID;
/*     */       this.timestamp = l;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/decoration/InteractionEntity$Interaction;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/* 193 */     } static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.INT_STREAM_CODEC.fieldOf("player").forGetter(Interaction::player), (App)Codec.LONG.fieldOf("timestamp").forGetter(Interaction::timestamp)).apply((Applicative)instance, Interaction::new)); } public UUID player() { return this.player; } public long timestamp() {
/*     */       return this.timestamp;
/*     */     } }
/*     */    protected Box calculateDefaultBoundingBox(Vec3d pos) {
/* 197 */     return getDimensions().getBoxAt(pos);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\decoration\InteractionEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */