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
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.NbtPathArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.predicate.NbtPredicate;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.DataCommand;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.storage.NbtReadView;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class EntityDataObject implements DataCommandObject {
/* 30 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final SimpleCommandExceptionType INVALID_ENTITY_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.data.entity.invalid")); public static final Function<String, DataCommand.ObjectType> TYPE_FACTORY; private final Entity entity; static { TYPE_FACTORY = (argumentName -> new DataCommand.ObjectType(argumentName)
/*    */       {
/*    */         public DataCommandObject getObject(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 33 */           return new EntityDataObject(EntityArgumentType.getEntity(context, this.argumentName));
/*    */         }
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         public ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder) {
/* 40 */           return argument.then(CommandManager.literal("entity").then(argumentAdder.apply(CommandManager.argument(this.argumentName, (ArgumentType)EntityArgumentType.entity()))));
/*    */         }
/*    */       }); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EntityDataObject(Entity entity) {
/* 49 */     this.entity = entity;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNbt(NbtCompound nbt) throws CommandSyntaxException {
/* 54 */     if (this.entity instanceof net.minecraft.entity.player.PlayerEntity) {
/* 55 */       throw INVALID_ENTITY_EXCEPTION.create();
/*    */     }
/* 57 */     UUID uUID = this.entity.getUuid();
/*    */     
/* 59 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(this.entity.getErrorReporterContext(), LOGGER); 
/* 60 */     try { this.entity.readData(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)this.entity.getRegistryManager(), nbt));
/* 61 */       this.entity.setUuid(uUID);
/*    */ 
/*    */       
/* 64 */       logging.close(); }
/*    */     catch (Throwable throwable) { try { logging.close(); }
/*    */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*    */        throw throwable; }
/* 68 */      } public NbtCompound getNbt() { return NbtPredicate.entityToNbt(this.entity); }
/*    */ 
/*    */ 
/*    */   
/*    */   public Text feedbackModify() {
/* 73 */     return (Text)Text.translatable("commands.data.entity.modified", new Object[] { this.entity.getDisplayName() });
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackQuery(NbtElement element) {
/* 78 */     return (Text)Text.translatable("commands.data.entity.query", new Object[] { this.entity.getDisplayName(), NbtHelper.toPrettyPrintedText(element) });
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) {
/* 83 */     return (Text)Text.translatable("commands.data.entity.get", new Object[] { path.getString(), this.entity.getDisplayName(), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(scale) }), Integer.valueOf(result) });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\EntityDataObject.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */