package ua.edu.ucu.apps.lab7.flower;

import lombok.Getter;
import lombok.Setter;
import java.util.Objects;

public class Flower {

    @Getter @Setter
    private double sepalLength;
    private FlowerColor color;
    @Getter
    private double price;
    @Getter @Setter
    private FlowerType flowerType;

    
    public Flower(FlowerColor color, double price, double sepalLength, FlowerType type) {
        this.color = color;
        this.price = price;
        this.sepalLength = sepalLength;
        this.flowerType = type;
    }
    

    public void setColor(String colorStr) {
        this.color = FlowerColor.fromString(colorStr);
    }
    public FlowerColor getColorEnum() {
        return this.color == null ? FlowerColor.UNKNOWN : this.color;
    }
    public String getColor() {
        return getColorEnum().toDisplay();
    }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("price must be >= 0");
        this.price = price;
    }
    public void setColor(FlowerColor color) {
        this.color = color == null ? FlowerColor.UNKNOWN : color;
    }
    
}
