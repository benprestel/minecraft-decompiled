/*    */ package net.minecraft.text;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.command.argument.PosArgument;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class BlockNbtDataSource extends Record implements NbtDataSource {
/*    */   private final String rawPos;
/* 20 */   public static final NbtDataSource.Type<BlockNbtDataSource> TYPE = new NbtDataSource.Type<>(CODEC, "block"); @Nullable private final PosArgument pos; public static final MapCodec<BlockNbtDataSource> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("block").forGetter(BlockNbtDataSource::rawPos)).apply((Applicative)instance, BlockNbtDataSource::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockNbtDataSource(String rawPath) {
/* 25 */     this(rawPath, parsePos(rawPath));
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static PosArgument parsePos(String string) {
/*    */     try {
/* 31 */       return BlockPosArgumentType.blockPos().parse(new StringReader(string));
/* 32 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 33 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<NbtCompound> get(ServerCommandSource source) {
/* 39 */     if (this.pos != null) {
/* 40 */       ServerWorld serverWorld = source.getWorld();
/* 41 */       BlockPos blockPos = this.pos.toAbsoluteBlockPos(source);
/* 42 */       if (serverWorld.isPosLoaded(blockPos)) {
/* 43 */         BlockEntity blockEntity = serverWorld.getBlockEntity(blockPos);
/* 44 */         if (blockEntity != null) {
/* 45 */           return Stream.of(blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)source.getRegistryManager()));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 50 */     return Stream.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtDataSource.Type<?> getType() {
/* 55 */     return TYPE;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 59 */     return "block=" + this.rawPos;
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 63 */     if (this == o) return true;  if (o instanceof BlockNbtDataSource) { BlockNbtDataSource blockNbtDataSource = (BlockNbtDataSource)o; if (this.rawPos.equals(blockNbtDataSource.rawPos)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 67 */     return this.rawPos.hashCode();
/*    */   }
/*    */   
/*    */   public BlockNbtDataSource(String rawPath, @Nullable PosArgument posArgument) {
/*    */     this.rawPos = rawPath;
/*    */     this.pos = posArgument;
/*    */   }
/*    */   
/*    */   public String rawPos() {
/*    */     return this.rawPos;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public PosArgument pos() {
/*    */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\BlockNbtDataSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */