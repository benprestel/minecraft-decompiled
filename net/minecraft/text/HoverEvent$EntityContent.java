/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.Uuids;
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
/*     */ public class EntityContent
/*     */ {
/*     */   public static final MapCodec<EntityContent> CODEC;
/*     */   public final EntityType<?> entityType;
/*     */   public final UUID uuid;
/*     */   public final Optional<Text> name;
/*     */   @Nullable
/*     */   private List<Text> tooltip;
/*     */   
/*     */   static {
/*  61 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.ENTITY_TYPE.getCodec().fieldOf("id").forGetter(()), (App)Uuids.STRICT_CODEC.fieldOf("uuid").forGetter(()), (App)TextCodecs.CODEC.optionalFieldOf("name").forGetter(())).apply((Applicative)instance, EntityContent::new));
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
/*     */   public EntityContent(EntityType<?> entityType, UUID uuid, @Nullable Text name) {
/*  75 */     this(entityType, uuid, Optional.ofNullable(name));
/*     */   }
/*     */   
/*     */   public EntityContent(EntityType<?> entityType, UUID uuid, Optional<Text> name) {
/*  79 */     this.entityType = entityType;
/*  80 */     this.uuid = uuid;
/*  81 */     this.name = name;
/*     */   }
/*     */   
/*     */   public List<Text> asTooltip() {
/*  85 */     if (this.tooltip == null) {
/*  86 */       this.tooltip = new ArrayList<>();
/*  87 */       Objects.requireNonNull(this.tooltip); this.name.ifPresent(this.tooltip::add);
/*  88 */       this.tooltip.add(Text.translatable("gui.entity_tooltip.type", new Object[] { this.entityType.getName() }));
/*  89 */       this.tooltip.add(Text.literal(this.uuid.toString()));
/*     */     } 
/*     */     
/*  92 */     return this.tooltip;
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  96 */     if (this == o)
/*  97 */       return true; 
/*  98 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/* 102 */       return false; } 
/*     */     EntityContent entityContent = (EntityContent)o;
/*     */     return (this.entityType.equals(entityContent.entityType) && this.uuid.equals(entityContent.uuid) && this.name.equals(entityContent.name));
/*     */   }
/*     */   public int hashCode() {
/* 107 */     i = this.entityType.hashCode();
/* 108 */     i = 31 * i + this.uuid.hashCode();
/* 109 */     return 31 * i + this.name.hashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\HoverEvent$EntityContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */