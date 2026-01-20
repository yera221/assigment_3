package model;

import util.Discountable;

public class Shirt extends Product implements Discountable {

    private String size;

    public Shirt(int id, String name, double price, String size) {
        super(id, name, price);
        setSize(size);
    }

    @Override
    public String getType() {
        return "Shirt";
    }

    @Override
    public double getDiscountedPrice() {
        return price * 0.90;
    }

    public void setSize(String size) {
        if (size == null || size.isEmpty()) {
            throw new IllegalArgumentException("Size cannot be empty");
        }
        this.size = size;
    }
}
