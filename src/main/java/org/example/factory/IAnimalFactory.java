package org.example.factory;

import org.example.enums.AnimalType;
import org.example.models.*;

public interface IAnimalFactory {
    Mammal.MammalBuilder createMammal();
    Bird.BirdBuilder createBird();
    Fish.FishBuilder createFish();
    Amphibian.AmphibianBuilder createAmphibian();
    Reptile.ReptileBuilder createReptile();

    default Animal.AnimalBuilder<?> createAnimal(AnimalType type) {
        switch (type) {
            case MAMMAL: return createMammal();
            case BIRD: return createBird();
            case FISH: return createFish();
            case AMPHIBIAN: return createAmphibian();
            case REPTILE: return createReptile();
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}
