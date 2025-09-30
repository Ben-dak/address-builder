import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        StringBuilder builder = new StringBuilder();

        System.out.println("Please provide the following info: ");

        System.out.println("Full name: ");
        String input = myScanner.nextLine();

        //Building output
        builder.append(input + "\n\n");
        builder.append("Billing Address: ");

        System.out.println("------ OUTPUT ------");
        System.out.println(builder.toString());
    }
}
