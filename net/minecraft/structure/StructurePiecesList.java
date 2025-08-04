/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.List;
/*    */ import java.util.Locale;
/*    */ import java.util.Map;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtList;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class StructurePiecesList
/*    */   extends Record
/*    */ {
/*    */   private final List<StructurePiece> pieces;
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final Identifier JIGSAW = Identifier.ofVanilla("jigsaw");
/*    */   private static final Map<Identifier, Identifier> ID_UPDATES = (Map<Identifier, Identifier>)ImmutableMap.builder().put(Identifier.ofVanilla("nvi"), JIGSAW).put(Identifier.ofVanilla("pcp"), JIGSAW).put(Identifier.ofVanilla("bastionremnant"), JIGSAW).put(Identifier.ofVanilla("runtime"), JIGSAW).build();
/*    */   
/*    */   public StructurePiecesList(List<StructurePiece> pieces) {
/* 33 */     this.pieces = List.copyOf(pieces);
/*    */   }
/*    */   
/*    */   public boolean isEmpty() {
/* 37 */     return this.pieces.isEmpty();
/*    */   }
/*    */   
/*    */   public boolean contains(BlockPos pos) {
/* 41 */     for (StructurePiece structurePiece : this.pieces) {
/* 42 */       if (structurePiece.getBoundingBox().contains((Vec3i)pos)) {
/* 43 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 47 */     return false;
/*    */   }
/*    */   
/*    */   public NbtElement toNbt(StructureContext context) {
/* 51 */     NbtList nbtList = new NbtList();
/*    */     
/* 53 */     for (StructurePiece structurePiece : this.pieces) {
/* 54 */       nbtList.add(structurePiece.toNbt(context));
/*    */     }
/*    */     
/* 57 */     return (NbtElement)nbtList;
/*    */   }
/*    */   
/*    */   public static StructurePiecesList fromNbt(NbtList list, StructureContext context) {
/* 61 */     List<StructurePiece> list2 = Lists.newArrayList();
/*    */     
/* 63 */     for (int i = 0; i < list.size(); i++) {
/* 64 */       NbtCompound nbtCompound = list.getCompoundOrEmpty(i);
/* 65 */       String string = nbtCompound.getString("id", "").toLowerCase(Locale.ROOT);
/* 66 */       Identifier identifier = Identifier.of(string);
/* 67 */       Identifier identifier2 = ID_UPDATES.getOrDefault(identifier, identifier);
/* 68 */       StructurePieceType structurePieceType = (StructurePieceType)Registries.STRUCTURE_PIECE.get(identifier2);
/* 69 */       if (structurePieceType == null) {
/* 70 */         LOGGER.error("Unknown structure piece id: {}", identifier2);
/*    */       } else {
/*    */         try {
/* 73 */           StructurePiece structurePiece = structurePieceType.load(context, nbtCompound);
/* 74 */           list2.add(structurePiece);
/* 75 */         } catch (Exception exception) {
/* 76 */           LOGGER.error("Exception loading structure piece with id {}", identifier2, exception);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 81 */     return new StructurePiecesList(list2);
/*    */   }
/*    */   
/*    */   public BlockBox getBoundingBox() {
/* 85 */     return StructurePiece.boundingBox(this.pieces.stream());
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructurePiecesList;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesList;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructurePiecesList;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/structure/StructurePiecesList;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructurePiecesList;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/structure/StructurePiecesList;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<StructurePiece> pieces() {
/*    */     return this.pieces;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePiecesList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */