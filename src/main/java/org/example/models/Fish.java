package org.example.models;

import org.example.enums.AnimalType;

public class Fish extends Animal {
    private final String waterType;
    private final int maxDepth;
    private final boolean hasScales;
    private final String finConfiguration;

    private Fish(FishBuilder builder) {
        super(builder);
        this.waterType= builder.waterType;
        this.maxDepth= builder.maxDepth;
        this.hasScales= builder.hasScales;
        this.finConfiguration= builder.finConfiguration;
    }

    public String getWaterType() {
        return waterType;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public boolean isHasScales() {
        return hasScales;
    }

    public String getFinConfiguration() {
        return finConfiguration;
    }

    @Override
    public String getClassificationDetails() {
        return "";
    }

    @Override
    public String getUniqueCharacteristics() {
        return "";
    }

    public static FishBuilder builder() {
        return new FishBuilder();
    }

    public static class FishBuilder extends AnimalBuilder<FishBuilder> {
        private String waterType = "Freshwater";
        private int maxDepth;
        private boolean hasScales = true;
        private String finConfiguration;

        public FishBuilder setWaterType(String waterType) {
            this.waterType = waterType;
            return this;
        }

        public FishBuilder setMaxDepth(int maxDepth) {
            this.maxDepth = maxDepth;
            return this;
        }

        public FishBuilder setHasScales(boolean hasScales) {
            this.hasScales = hasScales;
            return this;
        }

        public FishBuilder setFinConfiguration(String finConfiguration) {
            this.finConfiguration = finConfiguration;
            return this;
        }

        public FishBuilder() {
            type(AnimalType.FISH);
        }

        @Override
        protected FishBuilder self() {
            return this;
        }

        @Override
        public Fish build() {
            return new Fish(this);
        }
    }
}
