package org.example.factory;

import org.example.enums.DietType;
import org.example.enums.HabitatType;
import org.example.models.*;

// A factory that creates animals with pre-configured defaults for domestic animals.
public class DomesticAnimalFactory implements IAnimalFactory {
    @Override
    public Mammal.MammalBuilder createMammal() {
        return Mammal.builder()
                .habitat(HabitatType.TERRESTRIAL)
                .diet(DietType.OMNIVORE)           // Domestic animals often omnivores
                .setNocturnal(false);               // Most domesticated animals sleep at night
    }

    @Override
    public Bird.BirdBuilder createBird() {
        return Bird.builder()
                .habitat(HabitatType.TERRESTRIAL)  // Domestic birds on ground
                .setCanFly(false)                     // Often can't fly (chickens, etc.)
                .setMigratory(false);                 // Don't migrate
    }

    @Override
    public Fish.FishBuilder createFish() {
        return Fish.builder()
                .habitat(HabitatType.AQUATIC)
                .setWaterType("Freshwater")           // Most aquarium fish
                .setMaxDepth(5);                      // Aquariums or farming tanks
    }

    @Override
    public Amphibian.AmphibianBuilder createAmphibian() {
        return Amphibian.builder()
                .habitat(HabitatType.WETLAND)
                .setHasMetamorphosis(true)
                .setPoisonous(false);                 // Domestic ones not poisonous
    }

    @Override
    public Reptile.ReptileBuilder createReptile() {
        return Reptile.builder()
                .habitat(HabitatType.TERRESTRIAL)
                .setVenomous(false);                  // Domestic reptiles not venomous (pet snakes)
    }
}
