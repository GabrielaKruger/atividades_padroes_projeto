public class PizzaBuilder {
    private String size = "Média";
    private String dough = "Tradicional";
    private String sauce = "Tomate";
    private boolean cheese = true;
    private boolean pepperoni = false;
    private boolean bacon = false;
    private boolean chicken = false;
    private boolean stuffedCrust = false;
    private boolean chocolate = false;
    private boolean strawberry = false;
    private boolean condensedMilk = false;

    public PizzaBuilder size(String size) {
        this.size = size;
        return this;
    }

    public PizzaBuilder dough(String dough) {
        this.dough = dough;
        return this;
    }

    public PizzaBuilder sauce(String sauce) {
        this.sauce = sauce;
        return this;
    }

    public PizzaBuilder cheese(boolean cheese) {
        this.cheese = cheese;
        return this;
    }

    public PizzaBuilder pepperoni(boolean pepperoni) {
        this.pepperoni = pepperoni;
        return this;
    }

    public PizzaBuilder bacon(boolean bacon) {
        this.bacon = bacon;
        return this;
    }

    public PizzaBuilder chicken(boolean chicken) {
        this.chicken = chicken;
        return this;
    }

    public PizzaBuilder stuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
        return this;
    }

    public PizzaBuilder chocolate(boolean chocolate) {
        this.chocolate = chocolate;
        return this;
    }

    public PizzaBuilder strawberry(boolean strawberry) {
        this.strawberry = strawberry;
        return this;
    }

    public PizzaBuilder condensedMilk(boolean condensedMilk) {
        this.condensedMilk = condensedMilk;
        return this;
    }

    public Pizza build() {
        return new Pizza(size, dough, sauce, cheese, pepperoni, bacon,
                chicken, stuffedCrust, chocolate, strawberry, condensedMilk);
    }
}
