import java.io.*;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.security.CodeSource;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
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
            File exercise = new File(new File(directory, "spii"), "book-rental-kiosk-6");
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

        boolean loginSuccess = false;
        String[] loginData = null;

        // ==================== LOGIN ====================

        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.println("-------------------");
            System.out.println("       Login");
            System.out.println("-------------------");
            System.out.println("Username : ");
            System.out.println("Password : ");
            System.out.println("-------------------");

            String user = input.nextLine();
            String pass = input.nextLine();

            try {
                File loginFile = dataFile("Login.txt");
                Scanner fileReader = new Scanner(loginFile, "UTF-8");

                while (fileReader.hasNextLine()) {

                    String line = fileReader.nextLine();
                    String[] data = line.split("\t");

                    // Login.txt
                    // UserID, Name, Email, Password, Tel.

                    if (data.length >= 5) {

                        String email = data[2];
                        String password = data[3];

                        if (user.equals(email) && pass.equals(password)) {
                            loginSuccess = true;
                            loginData = data;
                            break;
                        }
                    }
                }

                fileReader.close();

            } catch (Exception e) {
                System.out.println("Error: Cannot find or read Login.txt");
                input.close();
                return;
            }

            if (loginSuccess) {
                break;
            }

            System.out.println(
                    "The username or password is incorrect. (" + attempt + ")"
            );
        }

        // ผิดครบ 3 ครั้ง
        if (!loginSuccess) {
            System.out.println("Thank you for using the service.");
            input.close();
            return;
        }


        // ==================== USER INFORMATION ====================

        String fullName = loginData[1];
        String[] namePart = fullName.trim().split("\\s+");

        String displayName;

        if (namePart.length >= 2) {
            displayName =
                    namePart[0].substring(0, 1)
                            + ". "
                            + namePart[namePart.length - 1];
        } else {
            displayName = fullName;
        }

        String email = loginData[2];
        String tel = loginData[4];

        String hiddenTel;

        if (tel.length() >= 4) {
            hiddenTel = tel.substring(0, tel.length() - 4) + "xxxx";
        } else {
            hiddenTel = tel;
        }

        System.out.println("Welcome : " + displayName);
        System.out.println("Email : " + email);
        System.out.println("Tel. : " + hiddenTel);


        // ==================== MENU ====================

        int choice = 0;

        while (choice != 5) {

            System.out.println("-------------------");
            System.out.println("       Menu");
            System.out.println("-------------------");
            System.out.println("1. Store details");
            System.out.println("2. Member details");
            System.out.println("3. Add member");
            System.out.println("4. Edit member");
            System.out.println("5. Exit");
            System.out.println("-------------------");
            System.out.print("Enter Number : ");

            String choiceInput = input.nextLine();

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (Exception e) {
                System.out.println("Invalid Input. Please try again.");
                System.out.println();
                continue;
            }

            //System.out.println("-------------------");


            // ==================== STORE ====================

            if (choice == 1) {

                System.out.println();
                System.out.println(
                        "--------------------------------------------------------------------------------------------------"
                );
                System.out.println(
                        "ID              City            Position                        Account Number     Balance"
                );
                System.out.println(
                        "--------------------------------------------------------------------------------------------------"
                );

                try {

                    File storeFile = dataFile("Store.txt");
                    Scanner storeReader = new Scanner(storeFile, "UTF-8");

                    while (storeReader.hasNextLine()) {

                        String line = storeReader.nextLine();
                        String[] data = line.split("\t");

                        if (data.length >= 5) {

                            String id = data[0];
                            String city = data[1];
                            String position = data[2];
                            String account = data[3];
                            String balance = data[4];

                            System.out.printf(
                                    "%-16s%-16s%-32s%-19s%s%n",
                                    id,
                                    city,
                                    position,
                                    account,
                                    balance
                            );
                        }
                    }

                    storeReader.close();

                } catch (Exception e) {
                    System.out.println(
                            "Error: Cannot find or read Store.txt"
                    );
                }

                System.out.println(
                        "--------------------------------------------------------------------------------------------------"
                );
                System.out.println();


                // ==================== MEMBER ====================

            } else if (choice == 2) {

                System.out.println("-------------------");
                System.out.println("       Menu");
                System.out.println("-------------------");
                System.out.println("1. Sorting by ID (DESC)");
                System.out.println("2. Sorting by name (ASC)");
                System.out.println("3. Return to main menu");
                System.out.println("-------------------");
                System.out.print("Enter Number (1-3) : ");

                String sortingInput = input.nextLine();
                int sortingChoice;

                try {
                    sortingChoice = Integer.parseInt(sortingInput);
                } catch (Exception e) {
                    System.out.println("Invalid Input. Please try again.");
                    System.out.println();
                    continue;
                }

                if (sortingChoice == 3) {
                    continue;
                }

                if (sortingChoice != 1 && sortingChoice != 2) {
                    System.out.println("Invalid Input. Please try again.");
                    System.out.println();
                    continue;
                }


                List<String[]> memberList = new ArrayList<>();

                try {

                    File memberFile = dataFile("Member.txt");
                    Scanner memberReader = new Scanner(memberFile, "UTF-8");

                    while (memberReader.hasNextLine()) {

                        String line = memberReader.nextLine();
                        String[] data = line.split("\t");

                        if (data.length >= 4) {
                            memberList.add(data);
                        }
                    }

                    memberReader.close();

                } catch (Exception e) {
                    System.out.println(
                            "Error: Cannot find or read Member.txt"
                    );
                    continue;
                }


                // ==================== SORT MEMBER ====================

                if (sortingChoice == 1) {

                    Collections.sort(memberList, new Comparator<String[]>() {

                        @Override
                        public int compare(String[] member1, String[] member2) {

                            int id1 = Integer.parseInt(member1[0]);
                            int id2 = Integer.parseInt(member2[0]);

                            return Integer.compare(id2, id1);
                        }
                    });

                } else if (sortingChoice == 2) {

                    Collections.sort(memberList, new Comparator<String[]>() {

                        @Override
                        public int compare(String[] member1, String[] member2) {

                            String name1 = member1[1];
                            String name2 = member2[1];

                            return name1.compareToIgnoreCase(name2);
                        }
                    });
                }


                // ==================== DISPLAY MEMBER ====================

                System.out.println();
                System.out.println(
                        "---------------------------------------------------------"
                );
                System.out.println(
                        "ID      Name            Tel.            Application Date"
                );
                System.out.println(
                        "---------------------------------------------------------"
                );

                for (String[] data : memberList) {

                    String id = data[0];
                    String name = data[1];
                    String memberTel = data[2];
                    String applicationDate = data[3];

                    System.out.printf(
                            "%-8s%-16s%-16s%s%n",
                            id,
                            name,
                            memberTel,
                            applicationDate
                    );
                }

                System.out.println(
                        "---------------------------------------------------------"
                );
                System.out.println();


                // ==================== ADD MEMBER ====================

            } else if (choice == 3) {

                /*String FirstName;
                while (true){
                    System.out.print("Enter First name : ");
                    FirstName = input.nextLine();
                    if (FirstName.length() > 2) {
                        break;
                    }
                    System.out.println("Please enter first name more than 2 digits.");
                }

                String LastName;
                while (true){
                    System.out.print("Enter Last name : ");
                    LastName = input.nextLine();
                    if(LastName.length() > 2 ){
                        break;
                    }
                    System.out.println("Please enter last name more than 2 digits.");
                }

                String PhoneNum;
                while (true){
                    System.out.print("Enter Telephone number : ");
                    PhoneNum = input.nextLine();
                    if (PhoneNum.matches("\\d{10}")){
                        break;
                    }
                    System.out.println("Please Enter a valid 10 digits telephone number.");
                }
                */

                System.out.print("Enter First name : ");
                String FirstName = input.nextLine();

                if (FirstName.length() <= 2) {
                    System.out.println("Please enter first name more than 2 digits.");
                    continue;
                }


                System.out.print("Enter Last name : ");
                String LastName = input.nextLine();

                if (LastName.length() <= 2) {
                    System.out.println("Please enter last name more than 2 digits.");
                    continue;
                }


                System.out.print("Enter Telephone number : ");
                String PhoneNum = input.nextLine();

                if (!PhoneNum.matches("\\d{10}")) {
                    System.out.println("Please Enter a valid 10 digits telephone number.");
                    continue;
                }




                int lastId = 0;

                try (BufferedReader reader = Files.newBufferedReader(dataFile("Member.txt").toPath())) {

                    String line;
                    String lastLine = "";

                    while ((line = reader.readLine()) != null) {

                        if (!line.trim().isEmpty()) {
                            lastLine = line;
                        }
                    }

                    if (!lastLine.isEmpty()) {

                        String[] parts = lastLine.split("\\s+");
                        lastId = Integer.parseInt(parts[0]);
                    }

                } catch (IOException | NumberFormatException e) {

                    System.out.println("Not found ordinal ");
                }


                int nextId = lastId + 1;

                String Today = String.valueOf(LocalDate.now());

                String addMember =
                        nextId
                                + "\t"
                                + FirstName
                                + " "
                                + LastName
                                + "\t"
                                + PhoneNum.substring(0, 3)
                                + "-"
                                + PhoneNum.substring(3, 6)
                                + "-"
                                + PhoneNum.substring(6, 10)
                                + "\t"
                                + Today.substring(0, 4)
                                + "."
                                + Today.substring(5, 7)
                                + "."
                                + Today.substring(8, 10)
                                + "\n";


                try (BufferedWriter writer =
                             Files.newBufferedWriter(dataFile("Member.txt").toPath(),
                                     StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

                    writer.write(addMember);

                    System.out.println(
                            "The member added successfully!!!"
                    );

                } catch (IOException e) {
                    System.out.println("Error");
                }


                // ==================== EDIT MEMBER ====================

            } else if (choice == 4) {


                //display member

                System.out.println();
                System.out.println(
                        "---------------------------------------------------------"
                );
                System.out.println(
                        "ID      Name            Tel.            Application Date"
                );
                System.out.println(
                        "---------------------------------------------------------"
                );

                try {

                    File memberFile = dataFile("Member.txt");
                    Scanner memberReader = new Scanner(memberFile, "UTF-8");

                    while (memberReader.hasNextLine()) {

                        String line = memberReader.nextLine();
                        String[] data = line.split("\t");

                        if (data.length >= 4) {

                            String id = data[0];
                            String name = data[1];
                            String memberTel = data[2];

                            String applicationDate =
                                    data[3].substring(8, 10)
                                            + "."
                                            + data[3].substring(5, 7)
                                            + "."
                                            + data[3].substring(0, 4);

                            System.out.printf(
                                    "%-8s%-16s%-16s%s%n",
                                    id,
                                    name,
                                    memberTel,
                                    applicationDate
                            );
                        }
                    }

                    memberReader.close();

                } catch (Exception e) {
                    System.out.println(
                            "Error: Cannot find or read Member.txt"
                    );
                }

                System.out.println(
                        "---------------------------------------------------------"
                );
                System.out.println();

                //display member


                File filePath = dataFile("Member.txt");

                Scanner scanner = new Scanner(System.in);

                List<String> lines = new ArrayList<>();

                boolean isFound = false;


                try (BufferedReader reader =
                             Files.newBufferedReader(filePath.toPath())) {

                    String line;

                    while ((line = reader.readLine()) != null) {
                        lines.add(line);
                    }

                } catch (IOException e) {

                    System.out.println(
                            "Error: Cannot find or read Member.txt"
                                    + e.getMessage()
                    );

                    return;
                }


                System.out.print("Enter member ID : ");

                String SelectedMemberId =
                        input.nextLine().trim();


                for (int i = 0; i < lines.size(); i++) {

                    String currentLine = lines.get(i);

                    String[] parts =
                            currentLine.split("\t");


                    if (parts.length >= 4
                            && parts[0].equals(SelectedMemberId)) {

                        isFound = true;


                        System.out.print("Enter First name : ");

                        String NewFirstName =
                                input.nextLine();


                        if (NewFirstName.length() <= 2) {

                            System.out.println(
                                    "Please enter first name more than 2 digits."
                            );

                            continue;
                        }


                        System.out.print("Enter Last name : ");

                        String NewLastName =
                                input.nextLine();


                        if (NewLastName.length() <= 2) {

                            System.out.println(
                                    "Please enter last name more than 2 digits."
                            );

                            continue;
                        }


                        System.out.print(
                                "Enter Telephone number : "
                        );

                        String NewPhoneNum =
                                input.nextLine();


                        if (!NewPhoneNum.matches("\\d{10}")) {

                            System.out.println(
                                    "Please Enter a valid 10 digits telephone number."
                            );

                            continue;
                        }


                        String applicationDate =
                                parts[3];


                        lines.set(
                                i,
                                parts[0]
                                        + "\t"
                                        + NewFirstName
                                        + " "
                                        + NewLastName
                                        + "\t"
                                        + NewPhoneNum.substring(0, 3)
                                        + "-"
                                        + NewPhoneNum.substring(3, 6)
                                        + "-"
                                        + NewPhoneNum.substring(6, 10)
                                        + "\t"
                                        + applicationDate
                        );

                        break;
                    }
                }


                if (isFound) {

                    try (PrintWriter pw =
                                 new PrintWriter(Files.newBufferedWriter(filePath.toPath()))) {

                        for (String line : lines) {
                            pw.println(line);
                        }

                        System.out.println(
                                "The member information was successfully edited!!"
                        );

                    } catch (IOException e) {

                        System.out.println(
                                "Error: Cannot find or read Member.txt(2)"
                                        + e.getMessage()
                        );
                    }

                } else {

                    System.out.println(
                            "Invalid Member ID.!!!!"
                    );
                }


                // ==================== EXIT ====================

            } else if (choice == 5) {

                System.out.println(
                        "Thank you for using the service."
                );

            } else {

                System.out.println(
                        "Invalid Input. Please try again."
                );

                System.out.println();
            }
        }

        input.close();
    }
}
