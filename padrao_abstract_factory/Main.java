public class Main {

    public static void main(String[] args) {

        System.out.println("=== Traditional Combo ===");
        ComboFactory traditionalFactory = new TraditionalComboFactory();
        OrderService traditionalOrder = new OrderService(traditionalFactory);
        traditionalOrder.createCombo();

        System.out.println();

        System.out.println("=== Fitness Combo ===");
        ComboFactory fitnessFactory = new FitnessComboFactory();
        OrderService fitnessOrder = new OrderService(fitnessFactory);
        fitnessOrder.createCombo();

        System.out.println();

        System.out.println("=== Premium Combo ===");
        ComboFactory premiumFactory = new PremiumComboFactory();
        OrderService premiumOrder = new OrderService(premiumFactory);
        premiumOrder.createCombo();

        System.out.println();

        System.out.println("=== Vegan Combo ===");
        ComboFactory veganFactory = new VeganComboFactory();
        OrderService veganOrder = new OrderService(veganFactory);
        veganOrder.createCombo();
    }
}
