/*     */ package net.minecraft.entity.damage;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.text.ClickEvent;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Urls;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DamageTracker
/*     */ {
/*     */   public static final int DAMAGE_COOLDOWN = 100;
/*     */   public static final int ATTACK_DAMAGE_COOLDOWN = 300;
/*     */   private static final Style INTENTIONAL_GAME_DESIGN_ISSUE_LINK_STYLE = Style.EMPTY.withClickEvent((ClickEvent)new ClickEvent.OpenUrl(Urls.INTENTIONAL_GAME_DESIGN_ISSUE)).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.literal("MCPE-28723")));
/*     */   private final List<DamageRecord> recentDamage;
/*     */   private final LivingEntity entity;
/*     */   private int ageOnLastDamage;
/*     */   private int ageOnLastAttacked;
/*     */   private int ageOnLastUpdate;
/*     */   private boolean recentlyAttacked;
/*     */   private boolean hasDamage;
/*     */   
/*     */   public DamageTracker(LivingEntity entity) {
/*  34 */     this.recentDamage = Lists.newArrayList(); this.entity = entity;
/*     */   }
/*     */   
/*     */   public void onDamage(DamageSource damageSource, float damage) {
/*  38 */     update();
/*  39 */     FallLocation fallLocation = FallLocation.fromEntity(this.entity);
/*  40 */     DamageRecord damageRecord = new DamageRecord(damageSource, damage, fallLocation, (float)this.entity.fallDistance);
/*  41 */     this.recentDamage.add(damageRecord);
/*  42 */     this.ageOnLastDamage = this.entity.age;
/*  43 */     this.hasDamage = true;
/*  44 */     if (!this.recentlyAttacked && this.entity.isAlive() && isAttackerLiving(damageSource)) {
/*  45 */       this.recentlyAttacked = true;
/*  46 */       this.ageOnLastAttacked = this.entity.age;
/*  47 */       this.ageOnLastUpdate = this.ageOnLastAttacked;
/*  48 */       this.entity.enterCombat();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isAttackerLiving(DamageSource damageSource) {
/*  53 */     return damageSource.getAttacker() instanceof LivingEntity;
/*     */   }
/*     */   
/*     */   private Text getAttackedFallDeathMessage(Entity attacker, Text attackerDisplayName, String itemDeathTranslationKey, String deathTranslationKey) {
/*  57 */     LivingEntity livingEntity = (LivingEntity)attacker; ItemStack itemStack = (attacker instanceof LivingEntity) ? livingEntity.getMainHandStack() : ItemStack.EMPTY;
/*  58 */     if (!itemStack.isEmpty() && itemStack.contains(DataComponentTypes.CUSTOM_NAME))
/*  59 */       return (Text)Text.translatable(itemDeathTranslationKey, new Object[] { this.entity.getDisplayName(), attackerDisplayName, itemStack.toHoverableText() }); 
/*  60 */     return (Text)Text.translatable(deathTranslationKey, new Object[] { this.entity.getDisplayName(), attackerDisplayName });
/*     */   }
/*     */   
/*     */   private Text getFallDeathMessage(DamageRecord damageRecord, @Nullable Entity attacker) {
/*  64 */     DamageSource damageSource = damageRecord.damageSource();
/*  65 */     if (damageSource.isIn(DamageTypeTags.IS_FALL) || damageSource.isIn(DamageTypeTags.ALWAYS_MOST_SIGNIFICANT_FALL)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  77 */       FallLocation fallLocation = Objects.<FallLocation>requireNonNullElse(damageRecord.fallLocation(), FallLocation.GENERIC);
/*  78 */       return (Text)Text.translatable(fallLocation.getDeathMessageKey(), new Object[] { this.entity.getDisplayName() });
/*     */     }  Text text = getDisplayName(attacker); Entity entity = damageSource.getAttacker(); Text text2 = getDisplayName(entity);
/*     */     if (text2 != null && !text2.equals(text))
/*     */       return getAttackedFallDeathMessage(entity, text2, "death.fell.assist.item", "death.fell.assist"); 
/*     */     if (text != null)
/*     */       return getAttackedFallDeathMessage(attacker, text, "death.fell.finish.item", "death.fell.finish"); 
/*  84 */     return (Text)Text.translatable("death.fell.killer", new Object[] { this.entity.getDisplayName() }); } @Nullable private static Text getDisplayName(@Nullable Entity entity) { return (entity == null) ? null : entity.getDisplayName(); }
/*     */ 
/*     */   
/*     */   public Text getDeathMessage() {
/*  88 */     if (this.recentDamage.isEmpty()) {
/*  89 */       return (Text)Text.translatable("death.attack.generic", new Object[] { this.entity.getDisplayName() });
/*     */     }
/*  91 */     DamageRecord damageRecord = this.recentDamage.get(this.recentDamage.size() - 1);
/*  92 */     DamageSource damageSource = damageRecord.damageSource();
/*  93 */     DamageRecord damageRecord2 = getBiggestFall();
/*  94 */     DeathMessageType deathMessageType = damageSource.getType().deathMessageType();
/*  95 */     if (deathMessageType == DeathMessageType.FALL_VARIANTS && damageRecord2 != null)
/*  96 */       return getFallDeathMessage(damageRecord2, damageSource.getAttacker()); 
/*  97 */     if (deathMessageType == DeathMessageType.INTENTIONAL_GAME_DESIGN) {
/*  98 */       String string = "death.attack." + damageSource.getName();
/*  99 */       MutableText mutableText = Texts.bracketed((Text)Text.translatable(string + ".link")).fillStyle(INTENTIONAL_GAME_DESIGN_ISSUE_LINK_STYLE);
/* 100 */       return (Text)Text.translatable(string + ".message", new Object[] { this.entity.getDisplayName(), mutableText });
/*     */     } 
/* 102 */     return damageSource.getDeathMessage(this.entity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private DamageRecord getBiggestFall() {
/* 109 */     DamageRecord damageRecord = null;
/* 110 */     DamageRecord damageRecord2 = null;
/* 111 */     float f = 0.0F;
/* 112 */     float g = 0.0F;
/*     */     
/* 114 */     for (int i = 0; i < this.recentDamage.size(); i++) {
/* 115 */       DamageRecord damageRecord3 = this.recentDamage.get(i);
/* 116 */       DamageRecord damageRecord4 = (i > 0) ? this.recentDamage.get(i - 1) : null;
/* 117 */       DamageSource damageSource = damageRecord3.damageSource();
/* 118 */       boolean bl = damageSource.isIn(DamageTypeTags.ALWAYS_MOST_SIGNIFICANT_FALL);
/* 119 */       float h = bl ? Float.MAX_VALUE : damageRecord3.fallDistance();
/* 120 */       if ((damageSource.isIn(DamageTypeTags.IS_FALL) || bl) && h > 0.0F && (damageRecord == null || h > g)) {
/* 121 */         if (i > 0) {
/* 122 */           damageRecord = damageRecord4;
/*     */         } else {
/* 124 */           damageRecord = damageRecord3;
/*     */         } 
/*     */         
/* 127 */         g = h;
/*     */       } 
/*     */       
/* 130 */       if (damageRecord3.fallLocation() != null && (damageRecord2 == null || damageRecord3.damage() > f)) {
/* 131 */         damageRecord2 = damageRecord3;
/* 132 */         f = damageRecord3.damage();
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     if (g > 5.0F && damageRecord != null) {
/* 137 */       return damageRecord;
/*     */     }
/* 139 */     return (f > 5.0F && damageRecord2 != null) ? damageRecord2 : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTimeSinceLastAttack() {
/* 144 */     return this.recentlyAttacked ? (this.entity.age - this.ageOnLastAttacked) : (this.ageOnLastUpdate - this.ageOnLastAttacked);
/*     */   }
/*     */   
/*     */   public void update() {
/* 148 */     int i = this.recentlyAttacked ? 300 : 100;
/* 149 */     if (this.hasDamage && (!this.entity.isAlive() || this.entity.age - this.ageOnLastDamage > i)) {
/* 150 */       boolean bl = this.recentlyAttacked;
/* 151 */       this.hasDamage = false;
/* 152 */       this.recentlyAttacked = false;
/* 153 */       this.ageOnLastUpdate = this.entity.age;
/* 154 */       if (bl) {
/* 155 */         this.entity.endCombat();
/*     */       }
/*     */       
/* 158 */       this.recentDamage.clear();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */