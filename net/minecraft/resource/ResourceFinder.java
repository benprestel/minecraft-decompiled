/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class ResourceFinder {
/*    */   private final String directoryName;
/*    */   private final String fileExtension;
/*    */   
/*    */   public ResourceFinder(String directoryName, String fileExtension) {
/* 15 */     this.directoryName = directoryName;
/* 16 */     this.fileExtension = fileExtension;
/*    */   }
/*    */   
/*    */   public static ResourceFinder json(String directoryName) {
/* 20 */     return new ResourceFinder(directoryName, ".json");
/*    */   }
/*    */   
/*    */   public static ResourceFinder json(RegistryKey<? extends Registry<?>> registryRef) {
/* 24 */     return json(RegistryKeys.getPath(registryRef));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Identifier toResourcePath(Identifier id) {
/* 31 */     return id.withPath(this.directoryName + "/" + this.directoryName + id.getPath());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Identifier toResourceId(Identifier path) {
/* 38 */     String string = path.getPath();
/* 39 */     return path.withPath(string.substring(this.directoryName.length() + 1, string.length() - this.fileExtension.length()));
/*    */   }
/*    */   
/*    */   public Map<Identifier, Resource> findResources(ResourceManager resourceManager) {
/* 43 */     return resourceManager.findResources(this.directoryName, path -> path.getPath().endsWith(this.fileExtension));
/*    */   }
/*    */   
/*    */   public Map<Identifier, List<Resource>> findAllResources(ResourceManager resourceManager) {
/* 47 */     return resourceManager.findAllResources(this.directoryName, path -> path.getPath().endsWith(this.fileExtension));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceFinder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */