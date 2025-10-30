package ua.edu.ucu.apps.lab7.flower;

import lombok.Data;
import ua.edu.ucu.apps.lab7.delivery.Delivery;


public class Item {
    private FlowerBucket flowerBucket;

    double getPrice(){
        return flowerBucket.getPrice();
    }

}
