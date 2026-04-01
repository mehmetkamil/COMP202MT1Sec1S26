package q3;

public class CoffeeFactory {

    public static Coffee createCoffee(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Coffee cannot be null");
        }


        switch (type.trim().toUpperCase()) {
            case "ESPRESSO":
                return new Espresso();
            case "LATTE":
                return new Latte();
            case "CAPPUCCINO":
                return new Cappuccino();



        }
    }
}