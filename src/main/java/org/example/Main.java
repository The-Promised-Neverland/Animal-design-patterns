package org.example;

import org.example.enums.DietType;
import org.example.enums.FactoryType;
import org.example.enums.HabitatType;
import org.example.factory.*;
import org.example.models.Animal;
import org.example.models.Mammal;

public class Main {
    public static void main(String[] args) {
        // ==================== WAY 1: Direct Builder ====================
        Animal lion = Mammal.builder()
                .name("Lion")
                .scientificName("Panthera leo")
                .habitat(HabitatType.GRASSLAND)
                .diet(DietType.CARNIVORE)
                .averageWeight(190.0)
                .averageLifespan(15.0)
                .setHasFur(true)
                .setGestationPeriod(110)
                .setNocturnal(false)
                .build();
        System.out.println(lion.getUniqueCharacteristics());

        // ==================== WAY 2: Factory with Autocomplete ====================
        IAnimalFactory factory = new GenericAnimalFactory();

        Animal eagle = factory.createBird()
                .name("Bald Eagle")
                .scientificName("Haliaeetus leucocephalus")
                .habitat(HabitatType.AERIAL)
                .diet(DietType.CARNIVORE)
                .averageWeight(6.5)
                .averageLifespan(20.0)
                .setCanFly(true)
                .setWingspan(2.3)
                .setBeakType("Hooked")
                .setMigratory(false)
                .build();
        System.out.println(eagle.getUniqueCharacteristics());

        // Creating Fish (your example!)
        Animal salmon = factory.createFish()
                .name("Atlantic Salmon")
                .scientificName("Salmo salar")
                .habitat(HabitatType.AQUATIC)
                .diet(DietType.CARNIVORE)
                .averageWeight(5.4)
                .averageLifespan(8.0)
                .setWaterType("Freshwater/Saltwater")
                .setMaxDepth(200)
                .setHasScales(true)
                .setFinConfiguration("Adipose fin present")
                .build();
        System.out.println(salmon.getUniqueCharacteristics());

        Animal frog = factory.createAmphibian()
                .name("Poison Dart Frog")
                .scientificName("Dendrobates tinctorius")
                .habitat(HabitatType.RAINFOREST)
                .diet(DietType.INSECTIVORE)
                .averageWeight(0.003)
                .averageLifespan(3.0)
                .setHasMetamorphosis(true)
                .setSkinType("Moist, permeable")
                .setPoisonous(true)
                .setEggCount(6)
                .build();
        System.out.println(frog.getUniqueCharacteristics());

        Animal cobra = factory.createReptile()
                .name("King Cobra")
                .scientificName("Ophiophagus hannah")
                .habitat(HabitatType.RAINFOREST)
                .diet(DietType.CARNIVORE)
                .averageWeight(6.0)
                .averageLifespan(20.0)
                .setHasScales(true)
                .setScaleType("Smooth, overlapping")
                .setVenomous(true)
                .setReproductionType("Oviparous")
                .build();
        System.out.println(cobra.getUniqueCharacteristics());

        // ==================== DEMONSTRATING INTERFACE VALUE ====================
        IAnimalFactory wildFactory = new WildAnimalFactory();
        Animal wildTiger = wildFactory.createMammal()
                .name("Bengal Tiger")
                .scientificName("Panthera tigris")
                .setGestationPeriod(112)
                .build();
        System.out.println(wildTiger.getUniqueCharacteristics());

        IAnimalFactory domesticFactory = new DomesticAnimalFactory();
        Animal domesticChicken = domesticFactory.createBird()
                .name("Chicken")
                .scientificName("Gallus gallus domesticus")
                .setWingspan(2.34)
                .setCanFly(false)
                .setBeakType("crooked")
                .build();
        System.out.println(domesticChicken.getUniqueCharacteristics());

        IAnimalFactory getFactory = AnimalFactoryProvider.getFactory(FactoryType.DOMESTIC);
        Animal cow = getFactory.createMammal()
                .name("Cow")
                .setGestationPeriod(283)
                .scientificName("Bos taurus")
                .diet(DietType.HERBIVORE)
                .setHasFur(true)
                .build();
        System.out.println(cow.getUniqueCharacteristics());
    }
}