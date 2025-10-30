package org.example.factory;

import org.example.models.*;

public class GenericAnimalFactory implements IAnimalFactory {

    @Override
    public Mammal.MammalBuilder createMammal() {
        return Mammal.builder();
    }

    @Override
    public Bird.BirdBuilder createBird() {
        return Bird.builder();
    }

    @Override
    public Fish.FishBuilder createFish() {
        return Fish.builder();
    }

    @Override
    public Amphibian.AmphibianBuilder createAmphibian() {
        return Amphibian.builder();
    }

    @Override
    public Reptile.ReptileBuilder createReptile() {
        return Reptile.builder();
    }
}
