package org.example.models;

import org.example.enums.AnimalType;
import org.example.enums.DietType;
import org.example.enums.HabitatType;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Animal {
    private final String id;
    private final String name;
    private final String scientificName;
    private final AnimalType type;
    private final HabitatType habitat;
    private final DietType diet;
    private final double averageWeight;
    private final double averageLifespan;
    private final LocalDateTime createdAt;

    /**
     * Protected constructor - only for subclasses
     * @param builder The builder containing all animal properties
     */
    protected Animal(AnimalBuilder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.scientificName = builder.scientificName;
        this.type = builder.type;
        this.habitat = builder.habitat;
        this.diet = builder.diet;
        this.averageWeight = builder.averageWeight;
        this.averageLifespan = builder.averageLifespan;
        this.createdAt = builder.createdAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public double getAverageLifespan() {
        return averageLifespan;
    }

    public DietType getDiet() {
        return diet;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public HabitatType getHabitat() {
        return habitat;
    }

    public AnimalType getType() {
        return type;
    }

    public String getScientificName() {
        return scientificName;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public abstract String getClassificationDetails();
    public abstract String getUniqueCharacteristics();

    public abstract static class AnimalBuilder<T extends AnimalBuilder<T>> {
        private String id = UUID.randomUUID().toString();
        private String name;
        private String scientificName;
        private AnimalType type;
        private HabitatType habitat;
        private DietType diet;
        private double averageWeight;
        private double averageLifespan;
        private LocalDateTime createdAt = LocalDateTime.now();

        // Return the builder of the animal. Like MammalBuilder, FishBuilder etc
        protected abstract T self();
        public abstract Animal build();

        public T id(String id) {
            this.id = id;
            return self();
        }

        public T name(String name){
            this.name = name;
            return self();
        }

        public T scientificName(String scientificName) {
            this.scientificName = scientificName;
            return self();
        }

        public T type(AnimalType type) {
            this.type = type;
            return self();
        }

        public T habitat(HabitatType habitat) {
            this.habitat = habitat;
            return self();
        }

        public T diet(DietType diet) {
            this.diet = diet;
            return self();
        }

        public T averageWeight(double averageWeight) {
            this.averageWeight = averageWeight;
            return self();
        }

        public T averageLifespan(double averageLifespan) {
            this.averageLifespan = averageLifespan;
            return self();
        }
    }
}
