/*     */ package net.minecraft.resource;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ResourcePackManager
/*     */ {
/*     */   private final Set<ResourcePackProvider> providers;
/*     */   private Map<String, ResourcePackProfile> profiles;
/*     */   private List<ResourcePackProfile> enabled;
/*     */   
/*     */   public ResourcePackManager(ResourcePackProvider... providers) {
/*  30 */     this.profiles = (Map<String, ResourcePackProfile>)ImmutableMap.of(); this.enabled = (List<ResourcePackProfile>)ImmutableList.of(); this.providers = (Set<ResourcePackProvider>)ImmutableSet.copyOf((Object[])providers);
/*     */   }
/*     */ 
/*     */   
/*     */   public static String listPacks(Collection<ResourcePackProfile> profiles) {
/*  35 */     return profiles.stream().map(profile -> profile.getId() + profile.getId()).collect(Collectors.joining(", "));
/*     */   }
/*     */ 
/*     */   
/*     */   public void scanPacks() {
/*  40 */     List<String> list = (List<String>)this.enabled.stream().map(ResourcePackProfile::getId).collect(ImmutableList.toImmutableList());
/*  41 */     this.profiles = providePackProfiles();
/*  42 */     this.enabled = buildEnabledProfiles(list);
/*     */   }
/*     */   
/*     */   private Map<String, ResourcePackProfile> providePackProfiles() {
/*  46 */     Map<String, ResourcePackProfile> map = Maps.newTreeMap();
/*     */     
/*  48 */     for (ResourcePackProvider resourcePackProvider : this.providers) {
/*  49 */       resourcePackProvider.register(profile -> map.put(profile.getId(), profile));
/*     */     }
/*     */     
/*  52 */     return (Map<String, ResourcePackProfile>)ImmutableMap.copyOf(map);
/*     */   }
/*     */   
/*     */   public boolean hasOptionalProfilesEnabled() {
/*  56 */     List<ResourcePackProfile> list = buildEnabledProfiles(List.of());
/*  57 */     return !this.enabled.equals(list);
/*     */   }
/*     */   
/*     */   public void setEnabledProfiles(Collection<String> enabled) {
/*  61 */     this.enabled = buildEnabledProfiles(enabled);
/*     */   }
/*     */   
/*     */   public boolean enable(String profile) {
/*  65 */     ResourcePackProfile resourcePackProfile = this.profiles.get(profile);
/*  66 */     if (resourcePackProfile != null && !this.enabled.contains(resourcePackProfile)) {
/*  67 */       List<ResourcePackProfile> list = Lists.newArrayList(this.enabled);
/*  68 */       list.add(resourcePackProfile);
/*  69 */       this.enabled = list;
/*  70 */       return true;
/*     */     } 
/*  72 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean disable(String profile) {
/*  77 */     ResourcePackProfile resourcePackProfile = this.profiles.get(profile);
/*  78 */     if (resourcePackProfile != null && this.enabled.contains(resourcePackProfile)) {
/*  79 */       List<ResourcePackProfile> list = Lists.newArrayList(this.enabled);
/*  80 */       list.remove(resourcePackProfile);
/*  81 */       this.enabled = list;
/*  82 */       return true;
/*     */     } 
/*  84 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<ResourcePackProfile> buildEnabledProfiles(Collection<String> enabledNames) {
/*  89 */     List<ResourcePackProfile> list = streamProfilesById(enabledNames).collect(Util.toArrayList());
/*     */     
/*  91 */     for (ResourcePackProfile resourcePackProfile : this.profiles.values()) {
/*  92 */       if (resourcePackProfile.isRequired() && !list.contains(resourcePackProfile)) {
/*  93 */         resourcePackProfile.getInitialPosition().insert(list, resourcePackProfile, ResourcePackProfile::getPosition, false);
/*     */       }
/*     */     } 
/*     */     
/*  97 */     return (List<ResourcePackProfile>)ImmutableList.copyOf(list);
/*     */   }
/*     */   
/*     */   private Stream<ResourcePackProfile> streamProfilesById(Collection<String> ids) {
/* 101 */     Objects.requireNonNull(this.profiles); return ids.stream().map(this.profiles::get).filter(Objects::nonNull);
/*     */   }
/*     */   
/*     */   public Collection<String> getIds() {
/* 105 */     return this.profiles.keySet();
/*     */   }
/*     */   
/*     */   public Collection<ResourcePackProfile> getProfiles() {
/* 109 */     return this.profiles.values();
/*     */   }
/*     */   
/*     */   public Collection<String> getEnabledIds() {
/* 113 */     return (Collection<String>)this.enabled.stream().map(ResourcePackProfile::getId).collect(ImmutableSet.toImmutableSet());
/*     */   }
/*     */   
/*     */   public FeatureSet getRequestedFeatures() {
/* 117 */     return getEnabledProfiles().stream().map(ResourcePackProfile::getRequestedFeatures).reduce(FeatureSet::combine).orElse(FeatureSet.empty());
/*     */   }
/*     */   
/*     */   public Collection<ResourcePackProfile> getEnabledProfiles() {
/* 121 */     return this.enabled;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ResourcePackProfile getProfile(String id) {
/* 126 */     return this.profiles.get(id);
/*     */   }
/*     */   
/*     */   public boolean hasProfile(String id) {
/* 130 */     return this.profiles.containsKey(id);
/*     */   }
/*     */   
/*     */   public List<ResourcePack> createResourcePacks() {
/* 134 */     return (List<ResourcePack>)this.enabled.stream().map(ResourcePackProfile::createResourcePack).collect(ImmutableList.toImmutableList());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\ResourcePackManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */