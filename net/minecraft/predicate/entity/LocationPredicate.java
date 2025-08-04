/*     */ package net.minecraft.predicate.entity;public final class LocationPredicate extends Record { private final Optional<PositionRange> position; private final Optional<RegistryEntryList<Biome>> biomes; private final Optional<RegistryEntryList<Structure>> structures; private final Optional<RegistryKey<World>> dimension;
/*     */   private final Optional<Boolean> smokey;
/*     */   private final Optional<LightPredicate> light;
/*     */   private final Optional<BlockPredicate> block;
/*     */   private final Optional<FluidPredicate> fluid;
/*     */   private final Optional<Boolean> canSeeSky;
/*     */   public static final Codec<LocationPredicate> CODEC;
/*     */   
/*     */   public Optional<Boolean> canSeeSky() {
/*     */     return this.canSeeSky;
/*     */   }
/*     */   
/*     */   public Optional<FluidPredicate> fluid() {
/*     */     return this.fluid;
/*     */   }
/*     */   
/*     */   public Optional<BlockPredicate> block() {
/*     */     return this.block;
/*     */   }
/*     */   
/*     */   public Optional<LightPredicate> light() {
/*     */     return this.light;
/*     */   }
/*     */   
/*     */   public Optional<Boolean> smokey() {
/*     */     return this.smokey;
/*     */   }
/*     */   
/*     */   public Optional<RegistryKey<World>> dimension() {
/*     */     return this.dimension;
/*     */   }
/*     */   
/*     */   static {
/*  34 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PositionRange.CODEC.optionalFieldOf("position").forGetter(LocationPredicate::position), (App)RegistryCodecs.entryList(RegistryKeys.BIOME).optionalFieldOf("biomes").forGetter(LocationPredicate::biomes), (App)RegistryCodecs.entryList(RegistryKeys.STRUCTURE).optionalFieldOf("structures").forGetter(LocationPredicate::structures), (App)RegistryKey.createCodec(RegistryKeys.WORLD).optionalFieldOf("dimension").forGetter(LocationPredicate::dimension), (App)Codec.BOOL.optionalFieldOf("smokey").forGetter(LocationPredicate::smokey), (App)LightPredicate.CODEC.optionalFieldOf("light").forGetter(LocationPredicate::light), (App)BlockPredicate.CODEC.optionalFieldOf("block").forGetter(LocationPredicate::block), (App)FluidPredicate.CODEC.optionalFieldOf("fluid").forGetter(LocationPredicate::fluid), (App)Codec.BOOL.optionalFieldOf("can_see_sky").forGetter(LocationPredicate::canSeeSky)).apply((Applicative)instance, LocationPredicate::new));
/*     */   } public Optional<RegistryEntryList<Structure>> structures() {
/*     */     return this.structures;
/*     */   } public Optional<RegistryEntryList<Biome>> biomes() {
/*     */     return this.biomes;
/*     */   } public Optional<PositionRange> position() {
/*     */     return this.position;
/*     */   } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/LocationPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/LocationPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   } public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/LocationPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/LocationPredicate;
/*     */   } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/LocationPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/LocationPredicate;
/*     */   }
/*     */   public boolean test(ServerWorld world, double x, double y, double z) {
/*  49 */     if (this.position.isPresent() && !((PositionRange)this.position.get()).test(x, y, z))
/*  50 */       return false; 
/*  51 */     if (this.dimension.isPresent() && this.dimension.get() != world.getRegistryKey()) {
/*  52 */       return false;
/*     */     }
/*  54 */     BlockPos blockPos = BlockPos.ofFloored(x, y, z);
/*  55 */     boolean bl = world.isPosLoaded(blockPos);
/*  56 */     if (this.biomes.isPresent() && (!bl || !((RegistryEntryList)this.biomes.get()).contains(world.getBiome(blockPos))))
/*     */     {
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  76 */       return false; }  if (this.structures.isPresent() && (!bl || !world.getStructureAccessor().getStructureContaining(blockPos, this.structures.get()).hasChildren()))
/*     */       return false; 
/*     */     if (this.smokey.isPresent() && (!bl || ((Boolean)this.smokey.get()).booleanValue() != CampfireBlock.isLitCampfireInRange((World)world, blockPos)))
/*     */       return false; 
/*     */     if (this.light.isPresent() && !((LightPredicate)this.light.get()).test(world, blockPos))
/*     */       return false; 
/*     */     if (this.block.isPresent() && !((BlockPredicate)this.block.get()).test(world, blockPos))
/*     */       return false; 
/*     */     if (this.fluid.isPresent() && !((FluidPredicate)this.fluid.get()).test(world, blockPos))
/*     */       return false; 
/*     */     return !(this.canSeeSky.isPresent() && ((Boolean)this.canSeeSky.get()).booleanValue() != world.isSkyVisible(blockPos)); } public LocationPredicate(Optional<PositionRange> optional, Optional<RegistryEntryList<Biome>> optional2, Optional<RegistryEntryList<Structure>> optional3, Optional<RegistryKey<World>> optional4, Optional<Boolean> optional5, Optional<LightPredicate> optional6, Optional<BlockPredicate> optional7, Optional<FluidPredicate> optional8, Optional<Boolean> optional9) { this.position = optional;
/*     */     this.biomes = optional2;
/*     */     this.structures = optional3;
/*     */     this.dimension = optional4;
/*     */     this.smokey = optional5;
/*     */     this.light = optional6;
/*     */     this.block = optional7;
/*     */     this.fluid = optional8;
/*     */     this.canSeeSky = optional9; } public static class Builder { private NumberRange.DoubleRange x = NumberRange.DoubleRange.ANY; private NumberRange.DoubleRange y = NumberRange.DoubleRange.ANY; private NumberRange.DoubleRange z = NumberRange.DoubleRange.ANY; private Optional<RegistryEntryList<Biome>> biome = Optional.empty(); private Optional<RegistryEntryList<Structure>> feature = Optional.empty(); private Optional<RegistryKey<World>> dimension = Optional.empty(); private Optional<Boolean> smokey = Optional.empty(); private Optional<LightPredicate> light = Optional.empty(); private Optional<BlockPredicate> block = Optional.empty(); private Optional<FluidPredicate> fluid = Optional.empty(); private Optional<Boolean> canSeeSky = Optional.empty();
/*  95 */     public static Builder create() { return new Builder(); }
/*     */ 
/*     */     
/*     */     public static Builder createBiome(RegistryEntry<Biome> biome) {
/*  99 */       return create().biome((RegistryEntryList<Biome>)RegistryEntryList.of(new RegistryEntry[] { biome }));
/*     */     }
/*     */     
/*     */     public static Builder createDimension(RegistryKey<World> dimension) {
/* 103 */       return create().dimension(dimension);
/*     */     }
/*     */     
/*     */     public static Builder createStructure(RegistryEntry<Structure> structure) {
/* 107 */       return create().structure((RegistryEntryList<Structure>)RegistryEntryList.of(new RegistryEntry[] { structure }));
/*     */     }
/*     */     
/*     */     public static Builder createY(NumberRange.DoubleRange y) {
/* 111 */       return create().y(y);
/*     */     }
/*     */     
/*     */     public Builder x(NumberRange.DoubleRange x) {
/* 115 */       this.x = x;
/* 116 */       return this;
/*     */     }
/*     */     
/*     */     public Builder y(NumberRange.DoubleRange y) {
/* 120 */       this.y = y;
/* 121 */       return this;
/*     */     }
/*     */     
/*     */     public Builder z(NumberRange.DoubleRange z) {
/* 125 */       this.z = z;
/* 126 */       return this;
/*     */     }
/*     */     
/*     */     public Builder biome(RegistryEntryList<Biome> biome) {
/* 130 */       this.biome = Optional.of(biome);
/* 131 */       return this;
/*     */     }
/*     */     
/*     */     public Builder structure(RegistryEntryList<Structure> structure) {
/* 135 */       this.feature = Optional.of(structure);
/* 136 */       return this;
/*     */     }
/*     */     
/*     */     public Builder dimension(RegistryKey<World> dimension) {
/* 140 */       this.dimension = Optional.of(dimension);
/* 141 */       return this;
/*     */     }
/*     */     
/*     */     public Builder light(LightPredicate.Builder light) {
/* 145 */       this.light = Optional.of(light.build());
/* 146 */       return this;
/*     */     }
/*     */     
/*     */     public Builder block(BlockPredicate.Builder block) {
/* 150 */       this.block = Optional.of(block.build());
/* 151 */       return this;
/*     */     }
/*     */     
/*     */     public Builder fluid(FluidPredicate.Builder fluid) {
/* 155 */       this.fluid = Optional.of(fluid.build());
/* 156 */       return this;
/*     */     }
/*     */     
/*     */     public Builder smokey(boolean smokey) {
/* 160 */       this.smokey = Optional.of(Boolean.valueOf(smokey));
/* 161 */       return this;
/*     */     }
/*     */     
/*     */     public Builder canSeeSky(boolean canSeeSky) {
/* 165 */       this.canSeeSky = Optional.of(Boolean.valueOf(canSeeSky));
/* 166 */       return this;
/*     */     }
/*     */     
/*     */     public LocationPredicate build() {
/* 170 */       Optional<LocationPredicate.PositionRange> optional = LocationPredicate.PositionRange.create(this.x, this.y, this.z);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 190 */       return new LocationPredicate(optional, this.biome, this.feature, this.dimension, this.smokey, this.light, this.block, this.fluid, this.canSeeSky); } } private static final class PositionRange extends Record { private final NumberRange.DoubleRange x; private final NumberRange.DoubleRange y; private final NumberRange.DoubleRange z; public static final Codec<PositionRange> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.DoubleRange.CODEC.optionalFieldOf("x", NumberRange.DoubleRange.ANY).forGetter(PositionRange::x), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("y", NumberRange.DoubleRange.ANY).forGetter(PositionRange::y), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("z", NumberRange.DoubleRange.ANY).forGetter(PositionRange::z)).apply((Applicative)instance, PositionRange::new)); } static Optional<PositionRange> create(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z) { return (x.isDummy() && y.isDummy() && z.isDummy()) ? Optional.empty() : Optional.of(new PositionRange(x, y, z)); } public boolean test(double x, double y, double z) { return (this.x.test(x) && this.y.test(y) && this.z.test(z)); }
/*     */ 
/*     */     
/*     */     private PositionRange(NumberRange.DoubleRange doubleRange, NumberRange.DoubleRange doubleRange2, NumberRange.DoubleRange doubleRange3) {
/*     */       this.x = doubleRange;
/*     */       this.y = doubleRange2;
/*     */       this.z = doubleRange3;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/LocationPredicate$PositionRange;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public NumberRange.DoubleRange x() {
/*     */       return this.x;
/*     */     }
/*     */     
/*     */     public NumberRange.DoubleRange y() {
/*     */       return this.y;
/*     */     }
/*     */     
/*     */     public NumberRange.DoubleRange z() {
/*     */       return this.z;
/*     */     } }
/*     */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\LocationPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */