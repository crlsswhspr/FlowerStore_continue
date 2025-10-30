package ua.edu.ucu.apps.lab7.flower;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import ua.edu.ucu.apps.lab7.delivery.Delivery;


@Data
public class Order {

    private List<Item> items;

    private Delivery delivery;

    public Order(){
        this.items = new ArrayList<>();
    }

    public double getOrderFinalPrice(){
        double FinalPrice = items.stream()
        .mapToDouble(Item::getPrice)
        .sum();
                return FinalPrice;
    }

}
