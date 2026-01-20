package model;

import util.Discountable;

public class Pants extends Product implements Discountable {

    private int length;

    public Pants(int id, String name, double price, int length) {
        super(id, name, price);
        setLength(length);
    }

    @Override
    public String getType() {
        return "Pants";
    }

    @Override
    public double getDiscountedPrice() {
        return price * 0.85;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be positive");
        }
        this.length = length;
    }
}

