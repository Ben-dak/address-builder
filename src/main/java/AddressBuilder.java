import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        StringBuilder builder = new StringBuilder();

        System.out.println("Please provide the following info: ");

        System.out.print("Enter Full name: ");
        String input = myScanner.nextLine();

        builder.append(input + "\n\n");
        builder.append("Billing Address: ");

        System.out.println("Enter building street: ");
        input = myScanner.nextLine();

        builder.append(input + "\n");

        System.out.print("Enter city: ");
        input = myScanner.nextLine();
        builder.append(input + " , ");
        System.out.print("Enter state: ");
        input = myScanner.nextLine();
        builder.append(input + " ");
        System.out.print("Enter zip code: ");
        input = myScanner.nextLine();
        builder.append(input + "\n");

        System.out.println("------ OUTPUT ------");
        System.out.println(builder.toString());
    }
}
