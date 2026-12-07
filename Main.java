import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] petNames = new String[5];

    static String[][] petDetails = new String[5][2];

    static int count = 0;

    // Method with return type
    static int calculateCharge(int service) {

        switch (service) {

            case 1:
                return 200;

            case 2:
                return 300;

            case 3:
                return 500;

            default:
                return 0;
        }
    }

    // Method with parameters
    static void displayMessage(String name) {
        System.out.println("Welcome " + name);
    }

    public static void main(String[] args) {

        try {

            System.out.print("Enter Owner Name: ");
            String owner = sc.nextLine();

            displayMessage(owner);

            int choice;

            do {

                System.out.println("\n===== PET CARE MANAGEMENT =====");
                System.out.println("1. Register Pet");
                System.out.println("2. View Pets");
                System.out.println("3. Book Service");
                System.out.println("4. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:

                        if (count < 5) {

                            System.out.print("Enter Pet Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Pet Type (Dog/Cat): ");
                            String type = sc.nextLine();

                            if (type.equalsIgnoreCase("Dog") ||
                                type.equalsIgnoreCase("Cat")) {

                                petNames[count] = name;

                                petDetails[count][0] = name;
                                petDetails[count][1] = type;

                                count++;

                                System.out.println("Pet Registered Successfully!");

                            } else {

                                System.out.println("Invalid Pet Type!");
                            }

                        } else {

                            System.out.println("Registration Limit Reached!");
                        }

                        break;

                    case 2:

                        if (count == 0) {

                            System.out.println("No Pets Registered!");

                        } else {

                            System.out.println("\nRegistered Pets:");

                            for (int i = 0; i < count; i++) {

                                Pet pet;

                                if (petDetails[i][1].equalsIgnoreCase("Dog")) {
                                    pet = new Dog(petNames[i]);
                                } else {
                                    pet = new Cat(petNames[i]);
                                }

                                pet.displayDetails();
                                System.out.println("----------------");
                            }
                        }

                        break;

                    case 3:

                        System.out.println("\n1. Bath - Rs.200");
                        System.out.println("2. Grooming - Rs.300");
                        System.out.println("3. Health Checkup - Rs.500");

                        System.out.print("Select Service: ");
                        int service = sc.nextInt();

                        int charge = calculateCharge(service);

                        if (charge > 0) {

                            System.out.println("Service Booked Successfully!");
                            System.out.println("Total Charge: Rs." + charge);

                        } else {

                            System.out.println("Invalid Service!");
                        }

                        break;

                    case 4:

                        System.out.println("Thank You!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

            // While loop
            int i = 0;

            while (i < count) {
                System.out.println("Registered: " + petNames[i]);
                i++;
            }

        } catch (Exception e) {

            System.out.println("Error: Invalid Input!");

        } finally {

            sc.close();
            System.out.println("Program Completed.");

        }
    }
}