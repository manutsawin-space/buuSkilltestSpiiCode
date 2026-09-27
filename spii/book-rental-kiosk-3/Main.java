import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        System.out.println("-------------------\n" +
                "        Login\n" +
                "-------------------\n" +
                "Username :\n" +
                "Password :\n" +
                "-------------------");

        String User = input.nextLine();
        String Pass = input.nextLine();

        try {
            File myFile = new File("Login.txt");
            Scanner fileReader = new Scanner(myFile);


            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();

                String[] data = line.split("\t");
                if (User.contentEquals(data[2]) && Pass.contentEquals(data[3])) {
                    System.out.println("Welcome : " + data[1].substring(0, 1) + "." + " " + data[1].substring(10, 16));
                    System.out.println("Email : " + data[2]);
                    System.out.println("Tel. : " + data[4].substring(0, 8) + "xxxx");
                    //System.out.println(data[5]);
                    /*System.out.println("-------------------");
                    System.out.println("        Menu");
                    System.out.println("-------------------");
                    System.out.println("1. Store details");
                    System.out.println("2. Member details");
                    System.out.println("3. Exit");
                    System.out.println("-------------------");
                    System.out.print("Enter Number : ");*/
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
                                File myFile2 = new File("Store.txt");
                                Scanner fileReader2 = new Scanner(myFile2);


                                while (fileReader2.hasNextLine()) {
                                    String line2 = fileReader2.nextLine();

                                    String[] data2 = line2.split("\t");

                                    if (data2.length >= 5) {
                                        String id = data2[0];
                                        String city = data2[1];
                                        String position = data2[2];
                                        String account = data2[3];
                                        String balance = data2[4];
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
                                File myFile3 = new File("Member.txt");
                                Scanner fileReader3 = new Scanner(myFile3);


                                while (fileReader3.hasNextLine()) {
                                    String line3 = fileReader3.nextLine();

                                    String[] data3 = line3.split("\t");

                                    if (data3.length >= 4) {
                                        String id = data3[0];
                                        String name = data3[1];
                                        String Tel = data3[2];
                                        String ApplicationDate = data3[3].substring(8, 10) + "." + data3[3].substring(5, 7) + "." + data3[3].substring(0, 4);
                                        String ApplicationDate = data3[3].substring(8, 10) + "." + data3[3].substring(5, 7) + "." + data3[3].substring(0, 4);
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
                }
            }

            fileReader.close();

        } catch (Exception e) {

            System.out.println("Error: Cannot find or read Login.txt");
        }


        input.close();
    }
