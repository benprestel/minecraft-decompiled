/*     */ package net.minecraft.entity.damage;
/*     */ 
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DamageSource {
/*     */   private final RegistryEntry<DamageType> type;
/*     */   @Nullable
/*     */   private final Entity attacker;
/*     */   @Nullable
/*     */   private final Entity source;
/*     */   @Nullable
/*     */   private final Vec3d position;
/*     */   
/*     */   public String toString() {
/*  25 */     return "DamageSource (" + getType().msgId() + ")";
/*     */   }
/*     */   
/*     */   public float getExhaustion() {
/*  29 */     return getType().exhaustion();
/*     */   }
/*     */   
/*     */   public boolean isDirect() {
/*  33 */     return (this.attacker == this.source);
/*     */   }
/*     */   
/*     */   private DamageSource(RegistryEntry<DamageType> type, @Nullable Entity source, @Nullable Entity attacker, @Nullable Vec3d position) {
/*  37 */     this.type = type;
/*  38 */     this.attacker = attacker;
/*  39 */     this.source = source;
/*  40 */     this.position = position;
/*     */   }
/*     */   
/*     */   public DamageSource(RegistryEntry<DamageType> type, @Nullable Entity source, @Nullable Entity attacker) {
/*  44 */     this(type, source, attacker, null);
/*     */   }
/*     */   
/*     */   public DamageSource(RegistryEntry<DamageType> type, Vec3d position) {
/*  48 */     this(type, null, null, position);
/*     */   }
/*     */   
/*     */   public DamageSource(RegistryEntry<DamageType> type, @Nullable Entity attacker) {
/*  52 */     this(type, attacker, attacker);
/*     */   }
/*     */   
/*     */   public DamageSource(RegistryEntry<DamageType> type) {
/*  56 */     this(type, null, null, null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getSource() {
/*  61 */     return this.source;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getAttacker() {
/*  66 */     return this.attacker;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ItemStack getWeaponStack() {
/*  71 */     return (this.source != null) ? this.source.getWeaponStack() : null;
/*     */   }
/*     */   
/*     */   public Text getDeathMessage(LivingEntity killed) {
/*  75 */     String string = "death.attack." + getType().msgId();
/*  76 */     if (this.attacker != null || this.source != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  83 */       Text text = (this.attacker == null) ? this.source.getDisplayName() : this.attacker.getDisplayName();
/*  84 */       Entity entity = this.attacker; LivingEntity livingEntity = (LivingEntity)entity; ItemStack itemStack = (entity instanceof LivingEntity) ? livingEntity.getMainHandStack() : ItemStack.EMPTY;
/*  85 */       if (!itemStack.isEmpty() && itemStack.contains(DataComponentTypes.CUSTOM_NAME))
/*  86 */         return (Text)Text.translatable(string + ".item", new Object[] { killed.getDisplayName(), text, itemStack.toHoverableText() }); 
/*  87 */       return (Text)Text.translatable(string, new Object[] { killed.getDisplayName(), text });
/*     */     }  LivingEntity livingEntity2 = killed.getPrimeAdversary();
/*     */     String string2 = string + ".player";
/*     */     if (livingEntity2 != null)
/*     */       return (Text)Text.translatable(string2, new Object[] { killed.getDisplayName(), livingEntity2.getDisplayName() }); 
/*  92 */     return (Text)Text.translatable(string, new Object[] { killed.getDisplayName() }); } public String getName() { return getType().msgId(); }
/*     */ 
/*     */   
/*     */   public boolean isScaledWithDifficulty() {
/*  96 */     switch (null.field_42295[getType().scaling().ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: return 
/*     */           
/*  98 */           (this.attacker instanceof LivingEntity && !(this.attacker instanceof PlayerEntity));
/*     */       case 3:
/*     */         break; }
/*     */     
/*     */     return true;
/*     */   } public boolean isSourceCreativePlayer() {
/* 104 */     Entity entity = getAttacker(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if ((playerEntity.getAbilities()).creativeMode); }  return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getPosition() {
/* 109 */     if (this.position != null) {
/* 110 */       return this.position;
/*     */     }
/* 112 */     return (this.source != null) ? this.source.getPos() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Vec3d getStoredPosition() {
/* 118 */     return this.position;
/*     */   }
/*     */   
/*     */   public boolean isIn(TagKey<DamageType> tag) {
/* 122 */     return this.type.isIn(tag);
/*     */   }
/*     */   
/*     */   public boolean isOf(RegistryKey<DamageType> typeKey) {
/* 126 */     return this.type.matchesKey(typeKey);
/*     */   }
/*     */   
/*     */   public DamageType getType() {
/* 130 */     return (DamageType)this.type.value();
/*     */   }
/*     */   
/*     */   public RegistryEntry<DamageType> getTypeRegistryEntry() {
/* 134 */     return this.type;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */