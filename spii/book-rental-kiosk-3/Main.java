import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String[] user = login(input);
            if (user == null) {
                System.out.println("Thank you for using the service.");
                return;
            }

            String[] nameParts = user[1].trim().split("\\s+", 2);
            String displayName = nameParts[0].substring(0, 1) + "."
                    + (nameParts.length > 1 ? " " + nameParts[1] : "");
            String phone = user[4];
            String maskedPhone = phone.length() >= 4
                    ? phone.substring(0, phone.length() - 4) + "xxxx" : "xxxx";
            System.out.println("Welcome : " + displayName);
            System.out.println("Email : " + user[2]);
            System.out.println("Tel. : " + maskedPhone);

            while (true) {
                System.out.println("-------------------");
                System.out.println("        Menu");
                System.out.println("-------------------");
                System.out.println("1. Store details");
                System.out.println("2. Member details");
                System.out.println("3. Exit");
                System.out.println("-------------------");
                System.out.println("Enter Number :");
                System.out.println("-------------------");

                if (!input.hasNextLine()) return;
                String choice = input.nextLine().trim();
                if (choice.equals("1")) {
                    showStores();
                } else if (choice.equals("2")) {
                    showMembers();
                } else if (choice.equals("3")) {
                    System.out.println("Thank you for using the service.");
                    return;
                } else {
                    System.out.println("Invalid Input. Please try again.\n");
                }
            }
        }
    }

    private static String[] login(Scanner input) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.println("-------------------");
            System.out.println("        Login");
            System.out.println("-------------------");
            System.out.println("Username :");
            System.out.println("Password :");
            System.out.println("-------------------");

            if (!input.hasNextLine()) return null;
            String username = input.nextLine();
            if (!input.hasNextLine()) return null;
            String password = input.nextLine();

            try (Scanner users = new Scanner(new File("Login.txt"))) {
                while (users.hasNextLine()) {
                    String[] fields = users.nextLine().split("\\t", -1);
                    if (fields.length >= 5 && username.equals(fields[2])
                            && password.equals(fields[3])) {
                        return fields;
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error: Cannot find or read Login.txt");
                return null;
            }
            System.out.println("The username or password is incorrect. (" + attempt + ")");
        }
        return null;
    }

    private static void showStores() {
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.println("ID              City            Position                        Account Number     Balance");
        System.out.println("--------------------------------------------------------------------------------------------------");
        try (Scanner stores = new Scanner(new File("Store.txt"))) {
            while (stores.hasNextLine()) {
                String[] fields = stores.nextLine().split("\\t", -1);
                if (fields.length >= 5) {
                    System.out.printf("%-16s%-16s%-32s%-19s%s%n",
                            fields[0], fields[1], fields[2], fields[3], fields[4]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Cannot find or read Store.txt");
        }
        System.out.println();
    }

    private static void showMembers() {
        System.out.println("---------------------------------------------------------");
        System.out.println("ID      Name            Tel.            Application Date");
        System.out.println("---------------------------------------------------------");
        try (Scanner members = new Scanner(new File("Member.txt"))) {
            while (members.hasNextLine()) {
                String[] fields = members.nextLine().split("\\t", -1);
                if (fields.length >= 4) {
                    String[] date = fields[3].split("\\.");
                    String displayDate = date.length == 3
                            ? date[2] + "." + date[1] + "." + date[0] : fields[3];
                    System.out.printf("%-8s%-16s%-16s%s%n",
                            fields[0], fields[1], fields[2], displayDate);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Cannot find or read Member.txt");
        }
        System.out.println("---------------------------------------------------------\n");
    }
}
