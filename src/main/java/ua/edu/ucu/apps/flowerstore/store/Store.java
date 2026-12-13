package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final List<Flower> inventory = new ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("Flower must not be null");
        }
        inventory.add(flower);
    }

    public List<Flower> search(FlowerSpec spec) {
        if (spec == null) {
            return new ArrayList<>(inventory);
        }
        return inventory.stream()
                .filter(spec::matches)
                .toList();
    }
}
