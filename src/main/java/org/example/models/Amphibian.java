package org.example.models;

import org.example.enums.AnimalType;

public class Amphibian extends Animal {
    private final boolean hasMetamorphosis;
    private final String skinType;
    private final boolean poisonous;
    private final int eggCount;

    private Amphibian(AmphibianBuilder builder){
        super(builder);
        this.hasMetamorphosis = builder.hasMetamorphosis;
        this.skinType = builder.skinType;
        this.poisonous = builder.poisonous;
        this.eggCount = builder.eggCount;
    }

    public boolean isHasMetamorphosis() {
        return hasMetamorphosis;
    }

    public String getSkinType() {
        return skinType;
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    public int getEggCount() {
        return eggCount;
    }

    @Override
    public String getClassificationDetails() {
        return "Amphibian - Cold-blooded vertebrate, lives both in water and on land";
    }

    @Override
    public String getUniqueCharacteristics() {
        return String.format("Metamorphosis: %s, Skin: %s, Poisonous: %s, Eggs: %d",
                hasMetamorphosis, skinType, poisonous, eggCount);
    }

    public static AmphibianBuilder builder() {
        return new AmphibianBuilder();
    }

    public static class AmphibianBuilder extends AnimalBuilder<AmphibianBuilder> {
        private boolean hasMetamorphosis = true;
        private String skinType = "Moist";
        private boolean poisonous;
        private int eggCount;

        public AmphibianBuilder setHasMetamorphosis(boolean hasMetamorphosis) {
            this.hasMetamorphosis = hasMetamorphosis;
            return this;
        }

        public AmphibianBuilder setSkinType(String skinType) {
            this.skinType = skinType;
            return this;
        }

        public AmphibianBuilder setPoisonous(boolean poisonous) {
            this.poisonous = poisonous;
            return this;
        }

        public AmphibianBuilder setEggCount(int eggCount) {
            this.eggCount = eggCount;
            return this;
        }

        public AmphibianBuilder() {
            type(AnimalType.AMPHIBIAN);
        }

        @Override
        protected AmphibianBuilder self() {
            return this;
        }

        @Override
        public Amphibian build() {
            return new Amphibian(this);
        }
    }

}
