/*    */ package net.minecraft;
/*    */ 
/*    */ import java.util.Date;
/*    */ import net.minecraft.resource.ResourceType;
/*    */ 
/*    */ public interface GameVersion {
/*    */   SaveVersion dataVersion();
/*    */   
/*    */   String id();
/*    */   
/*    */   String name();
/*    */   
/*    */   int protocolVersion();
/*    */   
/*    */   int packVersion(ResourceType paramResourceType);
/*    */   
/*    */   Date buildTime();
/*    */   
/*    */   boolean stable();
/*    */   
/*    */   public static final class Impl
/*    */     extends Record
/*    */     implements GameVersion {
/*    */     private final String id;
/*    */     private final String name;
/*    */     private final SaveVersion dataVersion;
/*    */     private final int protocolVersion;
/*    */     
/*    */     public int packVersion(ResourceType type) {
/* 30 */       switch (GameVersion.null.field_59620[type.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: break; }  return 
/*    */         
/* 32 */         this.datapackVersion;
/*    */     }
/*    */     
/*    */     private final int resourcePackVersion;
/*    */     private final int datapackVersion;
/*    */     private final Date buildTime;
/*    */     private final boolean stable;
/*    */     
/*    */     public Impl(String string, String string2, SaveVersion saveVersion, int i, int j, int k, Date date, boolean bl) {
/*    */       this.id = string;
/*    */       this.name = string2;
/*    */       this.dataVersion = saveVersion;
/*    */       this.protocolVersion = i;
/*    */       this.resourcePackVersion = j;
/*    */       this.datapackVersion = k;
/*    */       this.buildTime = date;
/*    */       this.stable = bl;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/GameVersion$Impl;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/GameVersion$Impl;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/GameVersion$Impl;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/GameVersion$Impl;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/GameVersion$Impl;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/GameVersion$Impl;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public String id() {
/*    */       return this.id;
/*    */     }
/*    */     
/*    */     public String name() {
/*    */       return this.name;
/*    */     }
/*    */     
/*    */     public SaveVersion dataVersion() {
/*    */       return this.dataVersion;
/*    */     }
/*    */     
/*    */     public int protocolVersion() {
/*    */       return this.protocolVersion;
/*    */     }
/*    */     
/*    */     public int resourcePackVersion() {
/*    */       return this.resourcePackVersion;
/*    */     }
/*    */     
/*    */     public int datapackVersion() {
/*    */       return this.datapackVersion;
/*    */     }
/*    */     
/*    */     public Date buildTime() {
/*    */       return this.buildTime;
/*    */     }
/*    */     
/*    */     public boolean stable() {
/*    */       return this.stable;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\GameVersion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */