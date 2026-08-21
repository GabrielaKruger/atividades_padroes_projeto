public class Pizza {
    private final String size;
    private final String dough;
    private final String sauce;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean bacon;
    private final boolean chicken;
    private final boolean stuffedCrust;
    private final boolean chocolate;
    private final boolean strawberry;
    private final boolean condensedMilk;

    public Pizza(String size, String dough, String sauce, boolean cheese,
                 boolean pepperoni, boolean bacon, boolean chicken,
                 boolean stuffedCrust, boolean chocolate,
                 boolean strawberry, boolean condensedMilk) {
        this.size = size;
        this.dough = dough;
        this.sauce = sauce;
        this.cheese = cheese;
        this.pepperoni = pepperoni;
        this.bacon = bacon;
        this.chicken = chicken;
        this.stuffedCrust = stuffedCrust;
        this.chocolate = chocolate;
        this.strawberry = strawberry;
        this.condensedMilk = condensedMilk;
    }

    public String getSize() {
        return size;
    }

    public String getDough() {
        return dough;
    }

    public String getSauce() {
        return sauce;
    }

    public boolean isCheese() {
        return cheese;
    }

    public boolean isPepperoni() {
        return pepperoni;
    }

    public boolean isBacon() {
        return bacon;
    }

    public boolean isChicken() {
        return chicken;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public boolean isChocolate() {
        return chocolate;
    }

    public boolean isStrawberry() {
        return strawberry;
    }

    public boolean isCondensedMilk() {
        return condensedMilk;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "size='" + size + '\'' +
                ", dough='" + dough + '\'' +
                ", sauce='" + sauce + '\'' +
                ", cheese=" + cheese +
                ", pepperoni=" + pepperoni +
                ", bacon=" + bacon +
                ", chicken=" + chicken +
                ", stuffedCrust=" + stuffedCrust +
                ", chocolate=" + chocolate +
                ", strawberry=" + strawberry +
                ", condensedMilk=" + condensedMilk +
                '}';
    }
}
