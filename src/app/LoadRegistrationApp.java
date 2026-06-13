package app;

import java.util.Scanner;

public class LoadRegistrationApp {
    
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("========================================");
    System.out.println("         GLOBE TELECOM SERVICES");
    System.out.println("========================================");
    System.out.println("Dial *143# to access Globe Services");
    System.out.print("Enter USSD Code: ");

    String ussd = sc.nextLine();

    if (ussd.equals("*143#")) {

        System.out.println("\nConnecting to Globe Network...");
        System.out.println("Loading services, please wait...");
        
        clearScreen();
        displayMainMenu();

        System.out.print("Enter a choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                goPlusMenu(sc);
                break;

            case 2:
                goMenu(sc);
                break;

            case 3:
                goExtraMenu(sc);
                break;

            case 4:
                unliMenu(sc);
                break;

            case 5:
                allTimeFavesMenu(sc);
                break;

            default:
                System.out.println("⚠ Invalid Choice!");
        }

    } else {
        System.out.println("\n⚠ Invalid USSD Code!");
        System.out.println("Please dial *143# to access Globe Services.");
    }

    sc.close();
}

public static void displayMainMenu() {
    clearScreen();

    System.out.println("\n╔═══════════════╗");
    System.out.println("║    LOAD REGISTRATION     ║");
    System.out.println("╚═══════════════╝");
    System.out.println("[1] Go+");
    System.out.println("[2] Go");
    System.out.println("[3] GoEXTRA");
    System.out.println("[4] UNLI");
    System.out.println("[5] All-Time Faves");
}

public static void goPlusMenu(Scanner sc) {
    clearScreen();

//    System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("         GO+ PROMOS");
//    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("[1] Go+99 with FREE 5G");
    System.out.println("[2] Go+129 with FREE 5G");
    System.out.println("[3] Go+149 with FREE 5G");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    switch (choice) {

        case 1:
            subscribePromo(
                    sc,
                    "Get 20GB! + FREE 4GB + unli texts for 7 days",
                    "GO+99");
            break;

        case 2:
            subscribePromo(
                    sc,
                    "Get 26GB! + FREE 8GB + unli calls & texts for 7 days",
                    "GO+129");
            break;

        case 3:
            subscribePromo(
                    sc,
                    "Get 12GB! + FREE 8GB + unli allnet calls & texts for 7 days",
                    "GO+149");
            break;

        default:
            System.out.println("⚠ Invalid Choice!");
    }
}

public static void subscribePromo(
        Scanner sc,
        String details,
        String promoName) {

    System.out.println("\n══ " + details + " ══");
    System.out.println("[1] Subscribe");
    System.out.println("[2] Back");
    System.out.println("[3] Exit");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    if (choice == 1) {

        System.out.println("\n✔ Registration Successful!");
        System.out.println("✔ Congratulations you are now subscribed to " + promoName);
        System.out.println("Thank you for choosing Globe!");

    } else if (choice == 2) {

        System.out.println("\nReturning to previous menu...");

    } else if (choice == 3) {

        exitConfirmation(sc);

    } else {

        System.out.println("⚠ Invalid Choice!");
    }
}

public static void goMenu(Scanner sc) {
    clearScreen();

    System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("         GO PROMOS");
    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("[1] Go59 with Free 5G");
    System.out.println("[2] GoCall10");
    System.out.println("[3] GoBOOST15");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    switch (choice) {

        case 1:
            subscribePromo(
                    sc,
                    "Enjoy 6GB data + FREE 1GB + unli texts for 3 days",
                    "GO59");
            break;

        case 2:
            subscribePromo(
                    sc,
                    "Add unli calls to all networks, valid for 1 day",
                    "GoCall10");
            break;

        case 3:
            subscribePromo(
                    sc,
                    "Add 1GB for surfing, valid for 1 day",
                    "GoBOOST15");
            break;

        default:
            System.out.println("⚠ Invalid Choice!");
    }
}

public static void goExtraMenu(Scanner sc) {
    clearScreen();

    System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("      GOEXTRA PROMOS");
    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("[1] GoEXTRA99 with FREE 5G");
    System.out.println("[2] GoEXTRA179 with FREE 5G");
    System.out.println("[3] GoEXTRA199 with FREE 5G");
    System.out.println("[4] Exit");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    switch (choice) {

        case 1:
            subscribePromo(
                    sc,
                    "Enjoy 15GB data + FREE 4GB 5G + unli allnet calls & texts for 7 days",
                    "GoEXTRA99");
            break;

        case 2:
            subscribePromo(
                    sc,
                    "Enjoy 15GB data + FREE 4GB 5G + unli allnet calls & texts for 7 days",
                    "GoEXTRA179");
            break;

        case 3:
            subscribePromo(
                    sc,
                    "Enjoy 15GB data + FREE 4GB 5G + unli allnet calls & texts for 15 days",
                    "GoEXTRA199");
            break;

        case 4:
            exitConfirmation(sc);
            break;

        default:
            System.out.println("⚠ Invalid Choice!");
    }
}

public static void unliMenu(Scanner sc) {
    clearScreen();

    System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("       UNLI PROMOS");
    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("[1] UNLI5G 80");
    System.out.println("[2] UnliGo350 Facebook");
    System.out.println("[3] Exit");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    switch (choice) {

        case 1:
            subscribePromo(
                    sc,
                    "UNLI 5G data + 2GB for all sites + Unli calls & texts for 2 days",
                    "UNLI5G 80");
            break;

        case 2:
            subscribePromo(
                    sc,
                    "Enjoy Unli Facebook + 5GB for all sites + unli texts for 7 days",
                    "UnliGo350 Facebook");
            break;

        case 3:
            exitConfirmation(sc);
            break;

        default:
            System.out.println("⚠ Invalid Choice!");
    }
}

public static void allTimeFavesMenu(Scanner sc) {
    clearScreen();

    System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("     ALL-TIME FAVES");
    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    System.out.println("[1] SURF4ALL99");
    System.out.println("[2] SURF4ALL249");
    System.out.println("[3] GoUNLI350");
    System.out.println("[4] Exit");
    System.out.print("Enter a choice: ");

    int choice = sc.nextInt();

    switch (choice) {

        case 1:
            subscribePromo(
                    sc,
                    "9GB for 7 days shareable to Globe Prepaid",
                    "SURF4ALL99");
            break;

        case 2:
            subscribePromo(
                    sc,
                    "20GB for 7 days shareable to Globe Prepaid",
                    "SURF4ALL249");
            break;

        case 3:
            subscribePromo(
                    sc,
                    "Unli calls & texts to all networks + 3GB for all sites. Valid for 30 days",
                    "GoUNLI350");
            break;

        case 4:
            exitConfirmation(sc);
            break;

        default:
            System.out.println("⚠ Invalid Choice!");
    }
}

public static void exitConfirmation(Scanner sc) {

    sc.nextLine();

    System.out.println("\nAre you sure you really want to exit?");
    System.out.print("Type Y to proceed: ");

    char choice = sc.nextLine().trim().charAt(0);

    if (choice == 'Y' || choice == 'y') {

        System.out.println("\nExiting...");
        System.out.println("Thank you for using Globe Services!");
        System.exit(0);

    } else {

        System.out.println("\nExit cancelled.");
        System.out.println("Returning to previous menu...");
    }
  }

public static void clearScreen() {
     System.out.println("\033[H\033[2J");
     System.out.flush();
    }
}
    
