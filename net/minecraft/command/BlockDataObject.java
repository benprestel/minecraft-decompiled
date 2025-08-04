/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.Locale;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.command.argument.NbtPathArgumentType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.DataCommand;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.storage.NbtReadView;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class BlockDataObject implements DataCommandObject {
/* 30 */   private static final Logger LOGGER = LogUtils.getLogger(); static final SimpleCommandExceptionType INVALID_BLOCK_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.data.block.invalid")); public static final Function<String, DataCommand.ObjectType> TYPE_FACTORY; private final BlockEntity blockEntity; private final BlockPos pos; static { TYPE_FACTORY = (argumentName -> new DataCommand.ObjectType(argumentName)
/*    */       {
/*    */         public DataCommandObject getObject(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 33 */           BlockPos blockPos = BlockPosArgumentType.getLoadedBlockPos(context, this.argumentName + "Pos");
/* 34 */           BlockEntity blockEntity = ((ServerCommandSource)context.getSource()).getWorld().getBlockEntity(blockPos);
/* 35 */           if (blockEntity == null) {
/* 36 */             throw BlockDataObject.INVALID_BLOCK_EXCEPTION.create();
/*    */           }
/* 38 */           return new BlockDataObject(blockEntity, blockPos);
/*    */         }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         public ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder) {
/* 46 */           return argument.then(CommandManager.literal("block").then(argumentAdder.apply(CommandManager.argument(this.argumentName + "Pos", (ArgumentType)BlockPosArgumentType.blockPos()))));
/*    */         }
/*    */       }); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockDataObject(BlockEntity blockEntity, BlockPos pos) {
/* 56 */     this.blockEntity = blockEntity;
/* 57 */     this.pos = pos;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNbt(NbtCompound nbt) {
/* 62 */     BlockState blockState = this.blockEntity.getWorld().getBlockState(this.pos);
/*    */     
/* 64 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(this.blockEntity.getReporterContext(), LOGGER); 
/* 65 */     try { this.blockEntity.read(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)this.blockEntity.getWorld().getRegistryManager(), nbt));
/* 66 */       this.blockEntity.markDirty();
/* 67 */       this.blockEntity.getWorld().updateListeners(this.pos, blockState, blockState, 3);
/*    */       
/* 69 */       logging.close(); }
/*    */     catch (Throwable throwable) { try { logging.close(); }
/*    */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*    */        throw throwable; }
/* 73 */      } public NbtCompound getNbt() { return this.blockEntity.createNbtWithIdentifyingData((RegistryWrapper.WrapperLookup)this.blockEntity.getWorld().getRegistryManager()); }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text feedbackModify() {
/* 78 */     return (Text)Text.translatable("commands.data.block.modified", new Object[] { Integer.valueOf(this.pos.getX()), Integer.valueOf(this.pos.getY()), Integer.valueOf(this.pos.getZ()) });
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackQuery(NbtElement element) {
/* 83 */     return (Text)Text.translatable("commands.data.block.query", new Object[] { Integer.valueOf(this.pos.getX()), Integer.valueOf(this.pos.getY()), Integer.valueOf(this.pos.getZ()), NbtHelper.toPrettyPrintedText(element) });
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) {
/* 89 */     return (Text)Text.translatable("commands.data.block.get", new Object[] { path.getString(), Integer.valueOf(this.pos.getX()), Integer.valueOf(this.pos.getY()), Integer.valueOf(this.pos.getZ()), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(scale) }), Integer.valueOf(result) });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\BlockDataObject.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */