package ua.edu.ucu.apps.lab7.flower;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Store {
    private final List<FlowerBucket> buckets;

    public Store(List<FlowerBucket> buckets) {
        this.buckets = buckets == null ? List.of() : List.copyOf(buckets);
    }

    public List<FlowerBucket> search(Predicate<FlowerBucket> predicate) {
        Objects.requireNonNull(predicate);
        return buckets.stream().filter(predicate).collect(Collectors.toList());
    }

    public List<FlowerBucket> searchByMaxPrice(double maxPrice) {
        return search(b -> b.price() <= maxPrice);
    }

    public List<FlowerBucket> searchByColor(FlowerColor color) {
        return search(b -> b.getPacks().stream().anyMatch(p -> {
            Flower f = p.getFlower();
            FlowerColor c;
            String colStr = f.getColor();
            c = FlowerColor.fromString(colStr);
            return c == color;
        }));
    }
}
