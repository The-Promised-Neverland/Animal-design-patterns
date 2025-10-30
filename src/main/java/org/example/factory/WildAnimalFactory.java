package org.example.factory;

import org.example.enums.DietType;
import org.example.enums.HabitatType;
import org.example.models.*;

// A factory that creates animals with pre-configured defaults for wild animals.
public class WildAnimalFactory implements IAnimalFactory{
    @Override
    public Mammal.MammalBuilder createMammal() {
        return Mammal.builder()
                .habitat(HabitatType.TERRESTRIAL)  // Wild animals default to terrestrial
                .diet(DietType.CARNIVORE);          // Most wild mammals are carnivores
    }

    @Override
    public Bird.BirdBuilder createBird() {
        return Bird.builder()
                .habitat(HabitatType.AERIAL)
                .setMigratory(true);  // Wild birds often migrate
    }

    @Override
    public Fish.FishBuilder createFish() {
        return Fish.builder()
                .habitat(HabitatType.AQUATIC)
                .setWaterType("OceanWater");
    }

    @Override
    public Amphibian.AmphibianBuilder createAmphibian() {
        return Amphibian.builder()
                .habitat(HabitatType.WETLAND)
                .setHasMetamorphosis(true);
    }

    @Override
    public Reptile.ReptileBuilder createReptile() {
        return Reptile.builder()
                .habitat(HabitatType.DESERT)
                .setVenomous(false);
    }
}
