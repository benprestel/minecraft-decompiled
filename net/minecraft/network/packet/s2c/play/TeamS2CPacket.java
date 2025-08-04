/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.scoreboard.AbstractTeam;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Formatting;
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
/*     */ public class TeamS2CPacket
/*     */   implements Packet<ClientPlayPacketListener>
/*     */ {
/*     */   public static final PacketCodec<RegistryByteBuf, TeamS2CPacket> CODEC = Packet.createCodec(TeamS2CPacket::write, TeamS2CPacket::new);
/*     */   private static final int ADD = 0;
/*     */   private static final int REMOVE = 1;
/*     */   private static final int UPDATE = 2;
/*     */   private static final int ADD_PLAYERS = 3;
/*     */   private static final int REMOVE_PLAYERS = 4;
/*     */   private static final int FIRST_MAX_VISIBILITY_OR_COLLISION_RULE_LENGTH = 40;
/*     */   private static final int SECOND_MAX_VISIBILITY_OR_COLLISION_RULE_LENGTH = 40;
/*     */   private final int packetType;
/*     */   private final String teamName;
/*     */   private final Collection<String> playerNames;
/*     */   private final Optional<SerializableTeam> team;
/*     */   
/*     */   private TeamS2CPacket(String teamName, int packetType, Optional<SerializableTeam> team, Collection<String> playerNames) {
/*  63 */     this.teamName = teamName;
/*  64 */     this.packetType = packetType;
/*  65 */     this.team = team;
/*  66 */     this.playerNames = (Collection<String>)ImmutableList.copyOf(playerNames);
/*     */   }
/*     */   
/*     */   public static TeamS2CPacket updateTeam(Team team, boolean updatePlayers) {
/*  70 */     return new TeamS2CPacket(team
/*  71 */         .getName(), 
/*  72 */         updatePlayers ? 0 : 2, 
/*  73 */         Optional.of(new SerializableTeam(team)), 
/*  74 */         updatePlayers ? team.getPlayerList() : (Collection<String>)ImmutableList.of());
/*     */   }
/*     */ 
/*     */   
/*     */   public static TeamS2CPacket updateRemovedTeam(Team team) {
/*  79 */     return new TeamS2CPacket(team.getName(), 1, Optional.empty(), (Collection<String>)ImmutableList.of());
/*     */   }
/*     */   
/*     */   public static TeamS2CPacket changePlayerTeam(Team team, String playerName, Operation operation) {
/*  83 */     return new TeamS2CPacket(team
/*  84 */         .getName(), (operation == Operation.ADD) ? 3 : 4, Optional.empty(), (Collection<String>)ImmutableList.of(playerName));
/*     */   }
/*     */ 
/*     */   
/*     */   private TeamS2CPacket(RegistryByteBuf buf) {
/*  89 */     this.teamName = buf.readString();
/*  90 */     this.packetType = buf.readByte();
/*  91 */     if (containsTeamInfo(this.packetType)) {
/*  92 */       this.team = Optional.of(new SerializableTeam(buf));
/*     */     } else {
/*  94 */       this.team = Optional.empty();
/*     */     } 
/*     */     
/*  97 */     if (containsPlayers(this.packetType)) {
/*  98 */       this.playerNames = buf.readList(PacketByteBuf::readString);
/*     */     } else {
/* 100 */       this.playerNames = (Collection<String>)ImmutableList.of();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void write(RegistryByteBuf buf) {
/* 105 */     buf.writeString(this.teamName);
/* 106 */     buf.writeByte(this.packetType);
/* 107 */     if (containsTeamInfo(this.packetType)) {
/* 108 */       ((SerializableTeam)this.team.<Throwable>orElseThrow(() -> new IllegalStateException("Parameters not present, but method is" + this.packetType))).write(buf);
/*     */     }
/*     */ 
/*     */     
/* 112 */     if (containsPlayers(this.packetType)) {
/* 113 */       buf.writeCollection(this.playerNames, PacketByteBuf::writeString);
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean containsPlayers(int packetType) {
/* 118 */     return (packetType == 0 || packetType == 3 || packetType == 4);
/*     */   }
/*     */   
/*     */   private static boolean containsTeamInfo(int packetType) {
/* 122 */     return (packetType == 0 || packetType == 2);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Operation getPlayerListOperation() {
/* 127 */     switch (this.packetType) { case 0: case 3: case 4:  }  return 
/*     */       
/* 129 */       null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Operation getTeamOperation() {
/* 136 */     switch (this.packetType) { case 0: case 1:  }  return 
/*     */ 
/*     */       
/* 139 */       null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PacketType<TeamS2CPacket> getPacketType() {
/* 145 */     return PlayPackets.SET_PLAYER_TEAM;
/*     */   }
/*     */   
/*     */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 149 */     clientPlayPacketListener.onTeam(this);
/*     */   }
/*     */   
/*     */   public String getTeamName() {
/* 153 */     return this.teamName;
/*     */   }
/*     */   
/*     */   public Collection<String> getPlayerNames() {
/* 157 */     return this.playerNames;
/*     */   }
/*     */   
/*     */   public Optional<SerializableTeam> getTeam() {
/* 161 */     return this.team;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class SerializableTeam
/*     */   {
/*     */     private final Text displayName;
/*     */     
/*     */     private final Text prefix;
/*     */     
/*     */     private final Text suffix;
/*     */     
/*     */     private final AbstractTeam.VisibilityRule nameTagVisibilityRule;
/*     */     private final AbstractTeam.CollisionRule collisionRule;
/*     */     private final Formatting color;
/*     */     private final int friendlyFlags;
/*     */     
/*     */     public SerializableTeam(Team team) {
/* 179 */       this.displayName = team.getDisplayName();
/* 180 */       this.friendlyFlags = team.getFriendlyFlagsBitwise();
/* 181 */       this.nameTagVisibilityRule = team.getNameTagVisibilityRule();
/* 182 */       this.collisionRule = team.getCollisionRule();
/* 183 */       this.color = team.getColor();
/* 184 */       this.prefix = team.getPrefix();
/* 185 */       this.suffix = team.getSuffix();
/*     */     }
/*     */     
/*     */     public SerializableTeam(RegistryByteBuf buf) {
/* 189 */       this.displayName = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 190 */       this.friendlyFlags = buf.readByte();
/* 191 */       this.nameTagVisibilityRule = (AbstractTeam.VisibilityRule)AbstractTeam.VisibilityRule.PACKET_CODEC.decode(buf);
/* 192 */       this.collisionRule = (AbstractTeam.CollisionRule)AbstractTeam.CollisionRule.PACKET_CODEC.decode(buf);
/* 193 */       this.color = (Formatting)buf.readEnumConstant(Formatting.class);
/* 194 */       this.prefix = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/* 195 */       this.suffix = (Text)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.decode(buf);
/*     */     }
/*     */     
/*     */     public Text getDisplayName() {
/* 199 */       return this.displayName;
/*     */     }
/*     */     
/*     */     public int getFriendlyFlagsBitwise() {
/* 203 */       return this.friendlyFlags;
/*     */     }
/*     */     
/*     */     public Formatting getColor() {
/* 207 */       return this.color;
/*     */     }
/*     */     
/*     */     public AbstractTeam.VisibilityRule getNameTagVisibilityRule() {
/* 211 */       return this.nameTagVisibilityRule;
/*     */     }
/*     */     
/*     */     public AbstractTeam.CollisionRule getCollisionRule() {
/* 215 */       return this.collisionRule;
/*     */     }
/*     */     
/*     */     public Text getPrefix() {
/* 219 */       return this.prefix;
/*     */     }
/*     */     
/*     */     public Text getSuffix() {
/* 223 */       return this.suffix;
/*     */     }
/*     */     
/*     */     public void write(RegistryByteBuf buf) {
/* 227 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.displayName);
/* 228 */       buf.writeByte(this.friendlyFlags);
/* 229 */       AbstractTeam.VisibilityRule.PACKET_CODEC.encode(buf, this.nameTagVisibilityRule);
/* 230 */       AbstractTeam.CollisionRule.PACKET_CODEC.encode(buf, this.collisionRule);
/* 231 */       buf.writeEnumConstant((Enum)this.color);
/* 232 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.prefix);
/* 233 */       TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC.encode(buf, this.suffix);
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Operation {
/*     */     ADD, REMOVE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\TeamS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */