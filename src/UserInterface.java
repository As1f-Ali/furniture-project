import java.util.Scanner;

public class UserInterface{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter Customer Name: ");
            String customerName = input.nextLine();

            System.out.print("Enter Phone Number: ");
            long phoneNumber = input.nextLong();
            input.nextLine();

            System.out.print("Enter address: ");
            String address = input.nextLine();

            CustomerDetails customerDetails = new CustomerDetails(customerName, phoneNumber, address);

            System.out.println("Bero Type:");
            System.out.println("Steel Bero.");
            System.out.println("Wooden Bero.");
            System.out.print("Enter Bero Type:");
            String beroType = input.nextLine();

            double totalAmount;

            if (beroType.equals("Steel Bero")) {
                System.out.print("Enter Bero Colour: ");
                String beroColour = input.nextLine();

                System.out.println("Bero Heights Are:\n3\n5\n7");
                System.out.print("Enter Bero Height: ");
                int beroHeight = input.nextInt();

                SteelBero steelBero = new SteelBero(beroType, beroColour, beroHeight);
                steelBero.calculatePrice();

                totalAmount = steelBero.getPrice() - Discount.calculateDiscount(steelBero);
            } else if (beroType.equals("Wooden Bero")) {
                System.out.print("Enter Bero Colour: ");
                String beroColour = input.nextLine();

                System.out.println("Wood Types:\nPly Wood\nTeak Wood\nEngineered Wood");
                System.out.print("Enter Wood Type: ");
                String woodType = input.nextLine();

                WoodenBero woodenBero = new WoodenBero(beroType, beroColour, woodType);
                woodenBero.calculatePrice();

                totalAmount = woodenBero.getPrice() - Discount.calculateDiscount(woodenBero);
            } else {
                throw new IllegalArgumentException(beroType + " is an invalid bero type");
            }

            System.out.println("\n--- Details ---");
            System.out.println("Customer Name: " + customerDetails.getCustomerName());
            System.out.println("Phone Number : " + customerDetails.getPhoneNumber());
            System.out.println("Address      : " + customerDetails.getAddress());
            System.out.printf("Amount needs to be paid: %.2f\n", totalAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }
    }
}
