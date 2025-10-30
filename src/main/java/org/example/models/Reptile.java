package org.example.models;


import org.example.enums.AnimalType;

public class Reptile extends Animal {
    private final boolean hasScales;
    private final String scaleType;
    private final boolean venomous;
    private final String reproductionType;

    private Reptile(ReptileBuilder builder) {
        super(builder);
        this.hasScales = builder.hasScales;
        this.scaleType = builder.scaleType;
        this.venomous = builder.venomous;
        this.reproductionType = builder.reproductionType;
    }

    @Override
    public String getClassificationDetails() {
        return "Reptile - Cold-blooded vertebrate with scales or scutes";
    }

    @Override
    public String getUniqueCharacteristics() {
        return String.format("Has scales: %s, Scale type: %s, Venomous: %s, Reproduction: %s",
                hasScales, scaleType, venomous, reproductionType);
    }

    public static ReptileBuilder builder() {
        return new ReptileBuilder();
    }

    public static class ReptileBuilder extends AnimalBuilder<ReptileBuilder> {
        private boolean hasScales = true;
        private String scaleType = "Keratinous";
        private boolean venomous;
        private String reproductionType = "Oviparous";

        public ReptileBuilder setHasScales(boolean hasScales) {
            this.hasScales = hasScales;
            return this;
        }

        public ReptileBuilder setScaleType(String scaleType) {
            this.scaleType = scaleType;
            return this;
        }

        public ReptileBuilder setVenomous(boolean venomous) {
            this.venomous = venomous;
            return this;
        }

        public ReptileBuilder setReproductionType(String reproductionType) {
            this.reproductionType = reproductionType;
            return this;
        }

        public ReptileBuilder() {
            type(AnimalType.REPTILE);
        }

        @Override
        protected ReptileBuilder self() {
            return this;
        }

        @Override
        public Reptile build() {
            return new Reptile(this);
        }
    }
}
