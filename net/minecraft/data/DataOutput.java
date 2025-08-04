/*    */ package net.minecraft.data;
/*    */ 
/*    */ import java.nio.file.Path;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class DataOutput {
/*    */   private final Path path;
/*    */   
/*    */   public DataOutput(Path path) {
/* 13 */     this.path = path;
/*    */   }
/*    */   
/*    */   public Path getPath() {
/* 17 */     return this.path;
/*    */   }
/*    */   
/*    */   public Path resolvePath(OutputType outputType) {
/* 21 */     return getPath().resolve(outputType.path);
/*    */   }
/*    */   
/*    */   public PathResolver getResolver(OutputType outputType, String directoryName) {
/* 25 */     return new PathResolver(this, outputType, directoryName);
/*    */   }
/*    */   
/*    */   public PathResolver getResolver(RegistryKey<? extends Registry<?>> registryRef) {
/* 29 */     return getResolver(OutputType.DATA_PACK, RegistryKeys.getPath(registryRef));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public enum OutputType
/*    */   {
/*    */     DATA_PACK("data"),
/*    */     RESOURCE_PACK("assets"),
/*    */     REPORTS("reports");
/*    */     
/*    */     final String path;
/*    */ 
/*    */     
/*    */     OutputType(String path) {
/* 44 */       this.path = path;
/*    */     }
/*    */   }
/*    */   
/*    */   public static class PathResolver {
/*    */     private final Path rootPath;
/*    */     private final String directoryName;
/*    */     
/*    */     PathResolver(DataOutput dataGenerator, DataOutput.OutputType outputType, String directoryName) {
/* 53 */       this.rootPath = dataGenerator.resolvePath(outputType);
/* 54 */       this.directoryName = directoryName;
/*    */     }
/*    */     
/*    */     public Path resolve(Identifier id, String fileExtension) {
/* 58 */       return this.rootPath.resolve(id.getNamespace()).resolve(this.directoryName).resolve(id.getPath() + "." + id.getPath());
/*    */     }
/*    */     
/*    */     public Path resolveJson(Identifier id) {
/* 62 */       return this.rootPath.resolve(id.getNamespace()).resolve(this.directoryName).resolve(id.getPath() + ".json");
/*    */     }
/*    */     
/*    */     public Path resolveJson(RegistryKey<?> key) {
/* 66 */       return this.rootPath.resolve(key.getValue().getNamespace()).resolve(this.directoryName).resolve(key.getValue().getPath() + ".json"); } } public PathResolver getTagResolver(RegistryKey<? extends Registry<?>> registryRef) { return getResolver(OutputType.DATA_PACK, RegistryKeys.getTagPath(registryRef)); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataOutput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */