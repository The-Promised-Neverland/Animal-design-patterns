package org.example.factory;

import org.example.enums.FactoryType;

// To enhance dev experience, we expose a single API to all factories
public class AnimalFactoryProvider {
    public static IAnimalFactory getFactory(FactoryType type) {
        switch (type) {
            case DOMESTIC:
                return new DomesticAnimalFactory();
            case WILD:
                return new WildAnimalFactory();
            case GENERIC:
                return new GenericAnimalFactory();
            default:
                throw new IllegalArgumentException("Unknown factory type: " + type);
        }
    }

    public static IAnimalFactory getDomesticFactory() {
        return getFactory(FactoryType.DOMESTIC);
    }

    public static IAnimalFactory getWildFactory() {
        return getFactory(FactoryType.WILD);
    }

    public static IAnimalFactory getGenericFactory() {
        return getFactory(FactoryType.GENERIC);
    }
}
