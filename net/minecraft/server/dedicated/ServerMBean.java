/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.lang.management.ManagementFactory;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import javax.management.Attribute;
/*     */ import javax.management.AttributeList;
/*     */ import javax.management.DynamicMBean;
/*     */ import javax.management.JMException;
/*     */ import javax.management.MBeanAttributeInfo;
/*     */ import javax.management.MBeanInfo;
/*     */ import javax.management.MalformedObjectNameException;
/*     */ import javax.management.ObjectName;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ServerMBean
/*     */   implements DynamicMBean
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final MinecraftServer server;
/*     */   private final MBeanInfo mBeanInfo;
/*     */   private final Map<String, Entry> entries;
/*     */   
/*     */   private ServerMBean(MinecraftServer server) {
/*  44 */     this.entries = (Map<String, Entry>)Stream.<Entry>of(new Entry[] { new Entry("tickTimes", this::getTickTimes, "Historical tick times (ms)", long[].class), new Entry("averageTickTime", this::getAverageTickTime, "Current average tick time (ms)", long.class) }).collect(Collectors.toMap(entry -> entry.name, Function.identity()));
/*     */ 
/*     */     
/*  47 */     this.server = server;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  52 */     MBeanAttributeInfo[] mBeanAttributeInfos = (MBeanAttributeInfo[])this.entries.values().stream().map(Entry::createInfo).toArray(i -> new MBeanAttributeInfo[i]);
/*  53 */     this.mBeanInfo = new MBeanInfo(ServerMBean.class.getSimpleName(), "metrics for dedicated server", mBeanAttributeInfos, null, null, new javax.management.MBeanNotificationInfo[0]);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(MinecraftServer server) {
/*     */     try {
/*  65 */       ManagementFactory.getPlatformMBeanServer().registerMBean(new ServerMBean(server), new ObjectName("net.minecraft.server:type=Server"));
/*  66 */     } catch (MalformedObjectNameException|javax.management.InstanceAlreadyExistsException|javax.management.MBeanRegistrationException|javax.management.NotCompliantMBeanException jMException) {
/*  67 */       LOGGER.warn("Failed to initialise server as JMX bean", jMException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float getAverageTickTime() {
/*  75 */     return this.server.getAverageTickTime();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private long[] getTickTimes() {
/*  82 */     return this.server.getTickTimes();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Object getAttribute(String attribute) {
/*  87 */     Entry entry = this.entries.get(attribute);
/*  88 */     return (entry == null) ? null : entry.getter.get();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAttribute(Attribute attribute) {}
/*     */ 
/*     */   
/*     */   public AttributeList getAttributes(String[] attributes) {
/*  96 */     Objects.requireNonNull(this.entries);
/*     */ 
/*     */     
/*  99 */     List<Attribute> list = (List<Attribute>)Arrays.<String>stream(attributes).map(this.entries::get).filter(Objects::nonNull).map(entry -> new Attribute(entry.name, entry.getter.get())).collect(Collectors.toList());
/* 100 */     return new AttributeList(list);
/*     */   }
/*     */   
/*     */   public AttributeList setAttributes(AttributeList attributes) {
/* 104 */     return new AttributeList();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Object invoke(String actionName, Object[] params, String[] signature) {
/* 109 */     return null;
/*     */   }
/*     */   
/*     */   public MBeanInfo getMBeanInfo() {
/* 113 */     return this.mBeanInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   private static final class Entry
/*     */   {
/*     */     final String name;
/*     */     
/*     */     final Supplier<Object> getter;
/*     */     private final String description;
/*     */     private final Class<?> type;
/*     */     
/*     */     Entry(String name, Supplier<Object> getter, String description, Class<?> type) {
/* 126 */       this.name = name;
/* 127 */       this.getter = getter;
/* 128 */       this.description = description;
/* 129 */       this.type = type;
/*     */     }
/*     */     
/*     */     private MBeanAttributeInfo createInfo() {
/* 133 */       return new MBeanAttributeInfo(this.name, this.type.getSimpleName(), this.description, true, false, false);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\ServerMBean.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */