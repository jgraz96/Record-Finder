import java.util.Scanner;

public class ViewVinyl {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the record finder!");
        System.out.println("We are here to help you complete your record collection or add a few more to it! :)");

        Vinyl vinyl = new Vinyl();

        int op;

        do {
            System.out.println("Choose one of the options: 1 - Search for a record, 2 - View record, 0 - Exit program: ");
            op = scanner.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Type the the title of the record you are looking for: ");
                    String name = scanner.next() + scanner.nextLine();
                    System.out.println("Type the name of the artist: ");
                    String artistName = scanner.next() + scanner.nextLine();
                    System.out.println("Describe the condition you want the record, new, used, with inserts etc: ");
                    String describe = scanner.next() + scanner.nextLine();
                    System.out.println("is it rare? true for yes/false for no: ");
                    boolean rare = scanner.nextBoolean();
                    System.out.println("How much are you willing to pay: ");
                    float price = scanner.nextFloat();
                    vinyl = new Vinyl(name, artistName, describe, rare, price);
                    break;
                case 2:
                    if (vinyl != null) {
                        System.out.println("Record: " + vinyl.name + " Artist: " + vinyl.artistName + " Condition: " + vinyl.description + " Rare: " + vinyl.rare + " Price: " + vinyl.price);
                    } else {
                        System.out.println("Register your request first. Thank you");
                    }
                    break;
                case 0:
                    System.out.println("Finishing the program");
                    break;
                default:
                    System.out.println("Invalid option!");

            }

        }while (op != 0);
         scanner.close();



    }
}