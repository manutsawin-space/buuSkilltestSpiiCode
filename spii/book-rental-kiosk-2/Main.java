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
            File exercise = new File(new File(directory, "spii"), "book-rental-kiosk-2");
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
        Scanner input = new Scanner(System.in);
        int choice = 0;


        while (choice != 3) {

            System.out.println("-------------------");
            System.out.println("        Menu");
            System.out.println("-------------------");
            System.out.println("1. Store details");
            System.out.println("2. Member details");
            System.out.println("3. Exit");
            System.out.println("-------------------");
            System.out.print("Enter Number : ");


            choice = input.nextInt();


            if (choice == 1) {
                System.out.println();
                System.out.println("--------------------------------------------------------------------------------------------------\n" +
                        "ID              City            Position                        Account Number     Balance\n" +
                        "--------------------------------------------------------------------------------------------------");
                try {
                    File myFile = dataFile("Store.txt");
                    Scanner fileReader = new Scanner(myFile, "UTF-8");


                    while (fileReader.hasNextLine()) {
                        String line = fileReader.nextLine();

                        String[] data = line.split("\t");

                        if (data.length >= 5) {
                            String id = data[0];
                            String city = data[1];
                            String position = data[2];
                            String account = data[3];
                            String balance = data[4];
                            System.out.printf("%-16s%-16s%-32s%-19s%s\n", id, city, position, account, balance);
                        }
                    }

                    fileReader.close();

                } catch (Exception e) {

                    System.out.println("Error: Cannot find or read Store.txt");
                }

                System.out.println();
            } else if (choice == 2) {
                System.out.println();
                System.out.println("---------------------------------------------------------\n" +
                        "ID      Name            Tel.            Application Date\n" +
                        "---------------------------------------------------------");

                try {
                    File myFile = dataFile("Member.txt");
                    Scanner fileReader = new Scanner(myFile, "UTF-8");


                    while (fileReader.hasNextLine()) {
                        String line = fileReader.nextLine();

                        String[] data = line.split("\t");

                        if (data.length >= 4) {
                            String id = data[0];
                            String name = data[1];
                            String Tel = data[2];
                            String ApplicationDate = data[3].substring(8, 10) + "." + data[3].substring(5, 7) + "." + data[3].substring(0, 4);
                            System.out.printf("%-8s%-16s%-16s%s\n", id, name, Tel, ApplicationDate);
                        }


                    }

                    fileReader.close();

                } catch (Exception e) {

                    System.out.println("Error: Cannot find or read Member.txt");
                }
                System.out.println("---------------------------------------------------------\n");


            } else if (choice == 3) {
                System.out.println("Thank you for using the service.");
            } else {
                System.out.println("Invalid Input. Please try again.\n");
            }
        }

        input.close();
    }
}
