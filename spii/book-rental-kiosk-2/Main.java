import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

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
                    File myFile = new File("Store.txt");
                    Scanner fileReader = new Scanner(myFile);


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
                    File myFile = new File("Member.txt");
                    Scanner fileReader = new Scanner(myFile);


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
