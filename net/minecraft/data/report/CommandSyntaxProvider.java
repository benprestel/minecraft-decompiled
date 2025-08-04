/*    */ package net.minecraft.data.report;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.tree.CommandNode;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.argument.ArgumentHelper;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ 
/*    */ public class CommandSyntaxProvider implements DataProvider {
/*    */   private final DataOutput output;
/*    */   
/*    */   public CommandSyntaxProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 19 */     this.output = output;
/* 20 */     this.registriesFuture = registriesFuture;
/*    */   }
/*    */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 25 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("commands.json");
/* 26 */     return this.registriesFuture.thenCompose(registries -> {
/*    */           CommandDispatcher<ServerCommandSource> commandDispatcher = (new CommandManager(CommandManager.RegistrationEnvironment.ALL, CommandManager.createRegistryAccess(registries))).getDispatcher();
/*    */           return DataProvider.writeToPath(dataWriter, (JsonElement)ArgumentHelper.toJson(commandDispatcher, (CommandNode)commandDispatcher.getRoot()), path);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 40 */     return "Command Syntax";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\CommandSyntaxProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */