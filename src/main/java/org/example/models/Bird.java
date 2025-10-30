package org.example.models;


import org.example.enums.AnimalType;

public class Bird extends Animal {
    private final boolean canFly;
    private final double wingspan;
    private final String beakType;
    private final boolean migratory;

    public boolean isCanFly() {
        return canFly;
    }

    public double getWingspan() {
        return wingspan;
    }

    public String getBeakType() {
        return beakType;
    }

    public boolean isMigratory() {
        return migratory;
    }

    private Bird(BirdBuilder builder) {
        super(builder);
        this.beakType= builder.beakType;
        this.canFly= builder.canFly;
        this.wingspan= builder.wingspan;
        this.migratory= builder.migratory;
    }

    @Override
    public String getClassificationDetails() {
        return "Bird - Warm-blooded vertebrate with feathers, wings, and beak";
    }

    @Override
    public String getUniqueCharacteristics() {
        return String.format("Can fly: %s, Wingspan: %.2fm, Beak: %s, Migratory: %s",
                canFly, wingspan, beakType, migratory);
    }

    public static BirdBuilder builder() {
        return new BirdBuilder();
    }

    public static class BirdBuilder extends AnimalBuilder<BirdBuilder> {
        private boolean canFly = true;
        private double wingspan;
        private String beakType;
        private boolean migratory;

        public BirdBuilder() {
            type(AnimalType.BIRD);
        }

        @Override
        protected BirdBuilder self() {
            return this;
        }

        public BirdBuilder setCanFly(boolean canFly) {
            this.canFly = canFly;
            return this;
        }

        public BirdBuilder setWingspan(double wingspan) {
            this.wingspan = wingspan;
            return this;
        }

        public BirdBuilder setBeakType(String beakType) {
            this.beakType = beakType;
            return this;
        }

        public BirdBuilder setMigratory(boolean migratory) {
            this.migratory = migratory;
            return this;
        }

        @Override
        public Bird build() {
            return new Bird(this);
        }
    }

}
