public class Discount {
    public static double calculateDiscount(Bero bero) {
        if (bero == null) {
            throw new IllegalArgumentException("Bero object cannot be null");
        }

        if (bero instanceof SteelBero) {
            return (bero.getPrice() * 0.1);
        } else if (bero instanceof WoodenBero) {
            return (bero.getPrice() * 0.15);
        }else {
            return 0.0;
        }
    }
}
