/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface ResourceManager
/*    */   extends ResourceFactory
/*    */ {
/*    */   Set<String> getAllNamespaces();
/*    */   
/*    */   List<Resource> getAllResources(Identifier paramIdentifier);
/*    */   
/*    */   Map<Identifier, Resource> findResources(String paramString, Predicate<Identifier> paramPredicate);
/*    */   
/*    */   Map<Identifier, List<Resource>> findAllResources(String paramString, Predicate<Identifier> paramPredicate);
/*    */   
/*    */   Stream<ResourcePack> streamResourcePacks();
/*    */   
/*    */   public enum Empty
/*    */     implements ResourceManager
/*    */   {
/*    */     INSTANCE;
/*    */     
/*    */     public Set<String> getAllNamespaces() {
/* 60 */       return Set.of();
/*    */     }
/*    */ 
/*    */     
/*    */     public Optional<Resource> getResource(Identifier identifier) {
/* 65 */       return Optional.empty();
/*    */     }
/*    */ 
/*    */     
/*    */     public List<Resource> getAllResources(Identifier id) {
/* 70 */       return List.of();
/*    */     }
/*    */ 
/*    */     
/*    */     public Map<Identifier, Resource> findResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 75 */       return Map.of();
/*    */     }
/*    */ 
/*    */     
/*    */     public Map<Identifier, List<Resource>> findAllResources(String startingPath, Predicate<Identifier> allowedPathPredicate) {
/* 80 */       return Map.of();
/*    */     }
/*    */ 
/*    */     
/*    */     public Stream<ResourcePack> streamResourcePacks() {
/* 85 */       return Stream.of(new ResourcePack[0]);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourceManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */