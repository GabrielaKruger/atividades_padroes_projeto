public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pizza Calabresa ===");
        Pizza calabresa = new PizzaBuilder()
                .size("Grande")
                .dough("Tradicional")
                .sauce("Tomate")
                .cheese(true)
                .pepperoni(true)
                .bacon(true)
                .chicken(false)
                .stuffedCrust(true)
                .build();
        System.out.println(calabresa);

        System.out.println();

        System.out.println("=== Pizza Portuguesa ===");
        Pizza portuguesa = new PizzaBuilder()
                .size("Grande")
                .dough("Fina")
                .sauce("Molho de tomate")
                .cheese(true)
                .pepperoni(false)
                .bacon(false)
                .chicken(true)
                .stuffedCrust(false)
                .build();
        System.out.println(portuguesa);

        System.out.println();

        System.out.println("=== Pizza Personalizada ===");
        Pizza personalizada = new PizzaBuilder()
                .size("Média")
                .dough("Integral")
                .sauce("Molho de alho")
                .cheese(true)
                .pepperoni(true)
                .bacon(false)
                .chicken(true)
                .stuffedCrust(true)
                .build();
        System.out.println(personalizada);

        System.out.println();

        System.out.println("=== Pizza Doce (desafio adicional) ===");
        Pizza doce = new PizzaBuilder()
                .size("Grande")
                .dough("Doce")
                .sauce("Chocolate")
                .cheese(false)
                .pepperoni(false)
                .bacon(false)
                .chicken(false)
                .stuffedCrust(false)
                .chocolate(true)
                .strawberry(true)
                .condensedMilk(true)
                .build();
        System.out.println(doce);
    }
}
