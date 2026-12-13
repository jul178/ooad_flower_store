package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** TODO: see the price in the README. */
public class RibbonDecorator extends ItemDecorator {
    private static final double RIBBON_PRICE = 40.0;

    public RibbonDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + RIBBON_PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", tied with a ribbon";
    }
}
