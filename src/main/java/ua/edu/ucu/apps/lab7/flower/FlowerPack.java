package ua.edu.ucu.apps.lab7.flower;

import java.util.Objects;

public class FlowerPack {
    private final Flower flower;
    private final int amount;

    public FlowerPack(Flower flower, int amount) {
        Objects.requireNonNull(flower, "flower must not be null");
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0");
        this.flower = flower;
        this.amount = amount;
    }

    public Flower getFlower() { return flower; }
    public int getAmount() { return amount; }

    public double getPrice() {
        return flower.getPrice() * amount;
    }
}
