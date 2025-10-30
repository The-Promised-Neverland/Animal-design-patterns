package org.example.models;

import org.example.enums.AnimalType;

public class Mammal extends Animal {
    private final boolean hasFur;
    private final int gestationPeriod;
    private final boolean isNocturnal;

    private Mammal(MammalBuilder builder) {
        super(builder);
        this.hasFur = builder.hasFur;
        this.gestationPeriod = builder.gestationPeriod;
        this.isNocturnal = builder.isNocturnal;
    }

    public int getGestationPeriod() {
        return gestationPeriod;
    }

    public boolean isHasFur() {
        return hasFur;
    }

    public boolean isNocturnal() {
        return isNocturnal;
    }

    @Override
    public String getClassificationDetails() {
        return "Mammal - Warm-blooded vertebrate with fur/hair, gives live birth, nurses young";
    }

    @Override
    public String getUniqueCharacteristics() {
        return String.format("Has fur: %s, Gestation: %d days, Nocturnal: %s",
                hasFur, gestationPeriod, isNocturnal);
    }

    public static MammalBuilder builder() {
        return new MammalBuilder();
    }

    public static class MammalBuilder extends AnimalBuilder<MammalBuilder> {
        private boolean hasFur = true;
        private int gestationPeriod;
        private boolean isNocturnal;

        public MammalBuilder() {
            type(AnimalType.MAMMAL);
        }

        @Override
        protected MammalBuilder self() {
            return this;
        }

        @Override
        public Mammal build() {
            return new Mammal(this);
        }

        public MammalBuilder setHasFur(boolean hasFur) {
            this.hasFur = hasFur;
            return this;
        }

        public MammalBuilder setGestationPeriod(int gestationPeriod) {
            this.gestationPeriod = gestationPeriod;
            return this;
        }

        public MammalBuilder setNocturnal(boolean nocturnal) {
            isNocturnal = nocturnal;
            return this;
        }
    }

}
