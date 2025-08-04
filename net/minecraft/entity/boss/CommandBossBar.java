/*     */ package net.minecraft.entity.boss;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function10;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.HoverEvent;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class CommandBossBar extends ServerBossBar {
/*     */   private static final int DEFAULT_MAX_VALUE = 100;
/*     */   private final Identifier id;
/*     */   
/*     */   public CommandBossBar(Identifier id, Text displayName) {
/*  26 */     super(displayName, BossBar.Color.WHITE, BossBar.Style.PROGRESS); this.playerUuids = Sets.newHashSet(); this.maxValue = 100;
/*  27 */     this.id = id;
/*  28 */     setPercent(0.0F);
/*     */   }
/*     */   private final Set<UUID> playerUuids; private int value; private int maxValue;
/*     */   public Identifier getId() {
/*  32 */     return this.id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addPlayer(ServerPlayerEntity player) {
/*  37 */     super.addPlayer(player);
/*  38 */     this.playerUuids.add(player.getUuid());
/*     */   }
/*     */   
/*     */   public void addPlayer(UUID uuid) {
/*  42 */     this.playerUuids.add(uuid);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removePlayer(ServerPlayerEntity player) {
/*  47 */     super.removePlayer(player);
/*  48 */     this.playerUuids.remove(player.getUuid());
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearPlayers() {
/*  53 */     super.clearPlayers();
/*  54 */     this.playerUuids.clear();
/*     */   }
/*     */   
/*     */   public int getValue() {
/*  58 */     return this.value;
/*     */   }
/*     */   
/*     */   public int getMaxValue() {
/*  62 */     return this.maxValue;
/*     */   }
/*     */   
/*     */   public void setValue(int value) {
/*  66 */     this.value = value;
/*  67 */     setPercent(MathHelper.clamp(value / this.maxValue, 0.0F, 1.0F));
/*     */   }
/*     */   
/*     */   public void setMaxValue(int maxValue) {
/*  71 */     this.maxValue = maxValue;
/*  72 */     setPercent(MathHelper.clamp(this.value / maxValue, 0.0F, 1.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final Text toHoverableText() {
/*  78 */     return (Text)Texts.bracketed(getName()).styled(style -> style.withColor(getColor().getTextFormat()).withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.literal(getId().toString()))).withInsertion(getId().toString()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addPlayers(Collection<ServerPlayerEntity> players) {
/*  85 */     Set<UUID> set = Sets.newHashSet();
/*  86 */     Set<ServerPlayerEntity> set2 = Sets.newHashSet();
/*     */     
/*  88 */     for (UUID uUID : this.playerUuids) {
/*  89 */       boolean bl = false;
/*     */       
/*  91 */       for (ServerPlayerEntity serverPlayerEntity : players) {
/*  92 */         if (serverPlayerEntity.getUuid().equals(uUID)) {
/*  93 */           bl = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*  98 */       if (!bl) {
/*  99 */         set.add(uUID);
/*     */       }
/*     */     } 
/*     */     
/* 103 */     for (ServerPlayerEntity serverPlayerEntity2 : players) {
/* 104 */       boolean bl = false;
/*     */       
/* 106 */       for (UUID uUID2 : this.playerUuids) {
/* 107 */         if (serverPlayerEntity2.getUuid().equals(uUID2)) {
/* 108 */           bl = true;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 113 */       if (!bl) {
/* 114 */         set2.add(serverPlayerEntity2);
/*     */       }
/*     */     } 
/*     */     
/* 118 */     for (UUID uUID : set) {
/* 119 */       for (ServerPlayerEntity serverPlayerEntity3 : getPlayers()) {
/* 120 */         if (serverPlayerEntity3.getUuid().equals(uUID)) {
/* 121 */           removePlayer(serverPlayerEntity3);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 126 */       this.playerUuids.remove(uUID);
/*     */     } 
/*     */     
/* 129 */     for (ServerPlayerEntity serverPlayerEntity2 : set2) {
/* 130 */       addPlayer(serverPlayerEntity2);
/*     */     }
/*     */     
/* 133 */     return (!set.isEmpty() || !set2.isEmpty());
/*     */   }
/*     */   
/*     */   public static CommandBossBar fromSerialized(Identifier id, Serialized serialized) {
/* 137 */     CommandBossBar commandBossBar = new CommandBossBar(id, serialized.name);
/* 138 */     commandBossBar.setVisible(serialized.visible);
/* 139 */     commandBossBar.setValue(serialized.value);
/* 140 */     commandBossBar.setMaxValue(serialized.max);
/* 141 */     commandBossBar.setColor(serialized.color);
/* 142 */     commandBossBar.setStyle(serialized.overlay);
/* 143 */     commandBossBar.setDarkenSky(serialized.darkenScreen);
/* 144 */     commandBossBar.setDragonMusic(serialized.playBossMusic);
/* 145 */     commandBossBar.setThickenFog(serialized.createWorldFog);
/* 146 */     Objects.requireNonNull(commandBossBar); serialized.players.forEach(commandBossBar::addPlayer);
/* 147 */     return commandBossBar;
/*     */   }
/*     */ 
/*     */   
/*     */   public Serialized toSerialized() {
/* 152 */     return new Serialized(getName(), isVisible(), getValue(), getMaxValue(), getColor(), getStyle(), shouldDarkenSky(), hasDragonMusic(), shouldThickenFog(), Set.copyOf(this.playerUuids));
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
/*     */   public void onPlayerConnect(ServerPlayerEntity player) {
/* 166 */     if (this.playerUuids.contains(player.getUuid())) {
/* 167 */       addPlayer(player);
/*     */     }
/*     */   }
/*     */   
/*     */   public void onPlayerDisconnect(ServerPlayerEntity player) {
/* 172 */     super.removePlayer(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public static final class Serialized
/*     */     extends Record
/*     */   {
/*     */     final Text name;
/*     */     
/*     */     final boolean visible;
/*     */     final int value;
/*     */     final int max;
/*     */     final BossBar.Color color;
/*     */     final BossBar.Style overlay;
/*     */     
/*     */     static {
/* 188 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("Name").forGetter(Serialized::name), (App)Codec.BOOL.optionalFieldOf("Visible", Boolean.valueOf(false)).forGetter(Serialized::visible), (App)Codec.INT.optionalFieldOf("Value", Integer.valueOf(0)).forGetter(Serialized::value), (App)Codec.INT.optionalFieldOf("Max", Integer.valueOf(100)).forGetter(Serialized::max), (App)BossBar.Color.CODEC.optionalFieldOf("Color", BossBar.Color.WHITE).forGetter(Serialized::color), (App)BossBar.Style.CODEC.optionalFieldOf("Overlay", BossBar.Style.PROGRESS).forGetter(Serialized::overlay), (App)Codec.BOOL.optionalFieldOf("DarkenScreen", Boolean.valueOf(false)).forGetter(Serialized::darkenScreen), (App)Codec.BOOL.optionalFieldOf("PlayBossMusic", Boolean.valueOf(false)).forGetter(Serialized::playBossMusic), (App)Codec.BOOL.optionalFieldOf("CreateWorldFog", Boolean.valueOf(false)).forGetter(Serialized::createWorldFog), (App)Uuids.SET_CODEC.optionalFieldOf("Players", Set.of()).forGetter(Serialized::players)).apply((Applicative)instance, Serialized::new));
/*     */     }
/*     */     
/*     */     final boolean darkenScreen;
/*     */     final boolean playBossMusic;
/*     */     final boolean createWorldFog;
/*     */     final Set<UUID> players;
/*     */     public static final Codec<Serialized> CODEC;
/*     */     
/*     */     public Serialized(Text text, boolean bl, int i, int j, BossBar.Color color, BossBar.Style style, boolean bl2, boolean bl3, boolean bl4, Set<UUID> set) {
/*     */       this.name = text;
/*     */       this.visible = bl;
/*     */       this.value = i;
/*     */       this.max = j;
/*     */       this.color = color;
/*     */       this.overlay = style;
/*     */       this.darkenScreen = bl2;
/*     */       this.playBossMusic = bl3;
/*     */       this.createWorldFog = bl4;
/*     */       this.players = set;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/boss/CommandBossBar$Serialized;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/boss/CommandBossBar$Serialized;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Text name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public boolean visible() {
/*     */       return this.visible;
/*     */     }
/*     */     
/*     */     public int value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public int max() {
/*     */       return this.max;
/*     */     }
/*     */     
/*     */     public BossBar.Color color() {
/*     */       return this.color;
/*     */     }
/*     */     
/*     */     public BossBar.Style overlay() {
/*     */       return this.overlay;
/*     */     }
/*     */     
/*     */     public boolean darkenScreen() {
/*     */       return this.darkenScreen;
/*     */     }
/*     */     
/*     */     public boolean playBossMusic() {
/*     */       return this.playBossMusic;
/*     */     }
/*     */     
/*     */     public boolean createWorldFog() {
/*     */       return this.createWorldFog;
/*     */     }
/*     */     
/*     */     public Set<UUID> players() {
/*     */       return this.players;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\boss\CommandBossBar.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */