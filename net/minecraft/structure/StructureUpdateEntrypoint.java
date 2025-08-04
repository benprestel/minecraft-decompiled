/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.Paths;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.Bootstrap;
/*    */ import net.minecraft.MinecraftVersion;
/*    */ import net.minecraft.SharedConstants;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.data.dev.NbtProvider;
/*    */ import net.minecraft.data.validate.StructureValidatorProvider;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ 
/*    */ public class StructureUpdateEntrypoint {
/*    */   public static void main(String[] args) throws IOException {
/* 20 */     SharedConstants.setGameVersion(MinecraftVersion.CURRENT);
/* 21 */     Bootstrap.initialize();
/*    */     
/* 23 */     for (String string : args) {
/* 24 */       update(string);
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void update(String directory) throws IOException {
/* 42 */     Stream<Path> stream = Files.walk(Paths.get(directory, new String[0]), new java.nio.file.FileVisitOption[0]);
/*    */     try {
/*    */       stream.filter(path -> path.toString().endsWith(".snbt")).forEach(path -> {
/*    */             try {
/*    */               String string = Files.readString(path);
/*    */               NbtCompound nbtCompound = NbtHelper.fromNbtProviderString(string);
/*    */               NbtCompound nbtCompound2 = StructureValidatorProvider.update(path.toString(), nbtCompound);
/*    */               NbtProvider.writeTo(DataWriter.UNCACHED, path, NbtHelper.toNbtProviderString(nbtCompound2));
/*    */             } catch (CommandSyntaxException|IOException exception) {
/*    */               throw new RuntimeException(exception);
/*    */             } 
/*    */           });
/* 54 */       if (stream != null) stream.close(); 
/*    */     } catch (Throwable throwable) {
/*    */       if (stream != null)
/*    */         try {
/*    */           stream.close();
/*    */         } catch (Throwable throwable1) {
/*    */           throwable.addSuppressed(throwable1);
/*    */         }  
/*    */       throw throwable;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureUpdateEntrypoint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */