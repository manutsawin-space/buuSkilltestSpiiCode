import java.io.File;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.security.CodeSource;
import java.util.Scanner;

public class Main {

    private static final File DATA_DIRECTORY = findDataDirectory();

    private static File dataFile(String name) {
        return new File(DATA_DIRECTORY, name);
    }

    private static File findDataDirectory() {
        String override = System.getProperty("kiosk.data.dir");
        if (override != null && !override.isEmpty()) {
            return new File(override).getAbsoluteFile();
        }

        File programDirectory = null;
        CodeSource source = Main.class.getProtectionDomain().getCodeSource();
        if (source != null && source.getLocation() != null
                && "file".equals(source.getLocation().getProtocol())) {
            try {
                File location = new File(source.getLocation().toURI());
                programDirectory = location.isDirectory() ? location : location.getParentFile();
            } catch (URISyntaxException ignored) {
                // A launcher without a usable file location falls back to the working directory.
            }
        }

        if (hasData(programDirectory) && new File(programDirectory, "Main.java").isFile()) {
            return programDirectory;
        }

        // IntelliJ compiles into out/production and can copy TXT files there.
        // Prefer the exercise folder so updates are made to the original data.
        File exerciseDirectory = findInCheckout(programDirectory);
        if (exerciseDirectory != null) {
            return exerciseDirectory;
        }
        if (hasData(programDirectory)) {
            return programDirectory;
        }

        File workingDirectory = new File(System.getProperty("user.dir"));
        exerciseDirectory = findInCheckout(workingDirectory);
        return exerciseDirectory != null ? exerciseDirectory : workingDirectory;
    }

    private static File findInCheckout(File start) {
        for (File directory = start; directory != null; directory = directory.getParentFile()) {
            File exercise = new File(new File(directory, "spii"), "book-rental-kiosk-3");
            if (hasData(exercise)) {
                return exercise;
            }
        }
        return null;
    }

    private static boolean hasData(File directory) {
        return directory != null && new File(directory, "Store.txt").isFile();
    }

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

            try (Scanner users = new Scanner(dataFile("Login.txt"), "UTF-8")) {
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
        try (Scanner stores = new Scanner(dataFile("Store.txt"), "UTF-8")) {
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
        try (Scanner members = new Scanner(dataFile("Member.txt"), "UTF-8")) {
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
