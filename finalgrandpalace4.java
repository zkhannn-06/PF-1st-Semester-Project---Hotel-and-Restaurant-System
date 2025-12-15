import java.io.*;
import java.util.*;

public class finalgrandpalace4 {

    static String hotelPassword = "admin"; // password for guest info module
    static String restaurantPassword = "admin"; // password for order history module
    static String hotelPasswordFile = "hotelPassword.txt";
    static String restaurantPasswordFile = "restaurantPassword.txt";
    static String orderFile = "orders.txt";

    static String[][] menu = {
            { "Chicken Handi", "1100" },
            { "Mutton Handi", "1000" },
            { "Chicken Karahi", "1200" },
            { "Mutton Karahi", "1100" },
            { "Chicken Nihari", "1000" },
            { "Karachi Biriyani", "700" },
            { "Lahori Biriyani", "600" },
            { "Yakhni Pulao", "1000" },
            { "Chana Pulao", "900" },
            { "Afghani Pulao", "1200" }
    };

    public static void main(String[] args) {

        loadPasswords();

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("\n__________________________| WELCOME TO GRAND PALACE HOTEL & RESTAURANT |_________________________\n");
            System.out.println("\n1. Hotel System");
            System.out.println("2. Restaurant System");
            System.out.println("3. Exit");

            System.out.print("\nEnter choice (1-3): ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1)
                    hotelMenuSystem(sc);
                else if (choice == 2)
                    restaurantMenuSystem(sc);
                else if (choice == 3)
                    System.out.println("Good bye!.");
                else
                    System.out.println("Invalid choice.");

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Numbers only.");
                sc.nextLine();
            }

        } while (choice != 3);

        sc.close();

        System.out.println("Thank you for coming to the Grand Palace Hotel & Restaurant.");
    }

    // ================== PASSWORD MANAGEMENT ==================
    public static void loadPasswords() {

        try {
            File file = new File(hotelPasswordFile);

            if (!file.exists()) {
                PrintWriter pw = new PrintWriter(file);
                pw.println(hotelPassword);
                pw.close();

            } else {
                Scanner fs = new Scanner(file);
                hotelPassword = fs.nextLine();
                fs.close();
            }
        } catch (IOException e) {
            System.out.println("Error reading hotel password file.");
        }

        try {
            File file = new File(restaurantPasswordFile);

            if (!file.exists()) {
                PrintWriter pw = new PrintWriter(file);
                pw.println(restaurantPassword);
                pw.close();
            } else {
                Scanner fs = new Scanner(file);
                restaurantPassword = fs.nextLine();
                fs.close();
            }
        } catch (IOException e) {
            System.out.println("Error reading restaurant password file.");
        }
    }

    public static void changeHotelPassword(Scanner sc) {

        System.out.print("Enter current password: ");
        String current = sc.nextLine();

        while (!current.equals(hotelPassword)) {

            System.out.println("Wrong password.");
            System.out.print("Enter current password: ");
            current = sc.nextLine();
        }
        System.out.print("Enter new password: ");
        hotelPassword = sc.nextLine();

        try (PrintWriter pw = new PrintWriter(hotelPasswordFile)) {

            pw.println(hotelPassword);
            System.out.println("Hotel module password updated successfully!");

        } catch (IOException e) {
            System.out.println("Error updating hotel password.");
        }
    }

    public static void changeRestaurantPassword(Scanner sc) {

        System.out.print("Enter current password: ");
        String current = sc.nextLine();

        while (!current.equals(restaurantPassword)) {

            System.out.println("Wrong password.");
            System.out.print("Enter current password: ");
            current = sc.nextLine();
        }
        System.out.print("Enter new password: ");
        restaurantPassword = sc.nextLine();
        try (PrintWriter pw = new PrintWriter(restaurantPasswordFile)) {

            pw.println(restaurantPassword);
            System.out.println("Restaurant module password updated successfully!");

        } catch (IOException e) {
            System.out.println("Error updating restaurant password.");
        }
    }

    // ========================= HOTEL SYSTEM =========================
    public static void hotelMenuSystem(Scanner sc) {

        int choice = 0;
        do {
            System.out.println("\n____________| HOTEL SYSTEM |____________\n");
            System.out.println("1. Room Types & their Status");
            System.out.println("2. Book a Room");
            System.out.println("3. Checkout/Vacate a Room");
            System.out.println("4. Guest Information (password protected)");
            System.out.println("5. Change Guest Info Password");
            System.out.println("6. Back to Main Menu");
            System.out.print("\nEnter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1: RoomTypesNstatus(sc); break;
                    case 2: RoomBooking(sc); break;
                    case 3: roomVacate(sc); break;
                    case 4: protectedGuestInfo(sc); break;
                    case 5: changeHotelPassword(sc); break; 
                    case 6: return;    
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Numbers only.");
                sc.nextLine();
            }
        } while (true);
    }

    public static void RoomTypesNstatus(Scanner sc) {

        String[] roomNo = { "101", "102", "103", "201", "202", "203", "204", "301", "302", "303", "401", "402", "403",
                "404" };
        String[] types = { "Standard", "Standard", "Standard", "Deluxe", "Deluxe", "Deluxe", "Deluxe",
                "Executive", "Executive", "Executive", "Suite", "Suite", "Suite", "Suite" };
        String[] features = { "Single Bed, Non-AC", "Single Bed, Non-AC", "Single Bed, Non-AC",
                "Double Bed, AC", "Double Bed, AC", "Double Bed, AC", "Double Bed, AC",
                "Double Bed, AC", "Double Bed, AC", "Double Bed, AC",
                "King Bed, AC, Lounge", "King Bed, AC, Lounge", "King Bed, AC, Lounge", "King Bed, AC, Lounge" };
        int[] prices = { 3000, 3000, 3000, 5000, 5000, 5000, 5000, 8000, 8000, 8000, 12000, 12000, 12000, 12000 };
        String[] defaultStatus = { "Available", "Booked", "Available", "Available", "Booked", "Available", "Booked",
                "Available", "Available", "Booked", "Available", "Booked", "Available", "Booked" };
        String[] status = new String[roomNo.length];

       try {
            BufferedReader br = new BufferedReader(new FileReader("statuses.txt"));
            String line = br.readLine();
            
            if (line != null) {
                String[] loadedStatus = line.split(",");
                    for (int i = 0; i < status.length; i++) {
                        status[i] = (i < loadedStatus.length) ? loadedStatus[i].trim() : defaultStatus[i];
                    }
            } else {                       
                        for (int i = 0; i < status.length; i++) {
                            status[i] = defaultStatus[i];
                        }
                }
            br.close();

        } catch (IOException e) {
            System.out.println("Status file not found or error reading. Using default status...");
            
            for (int i = 0; i < status.length; i++) {
                status[i] = defaultStatus[i];
            }
        }

        System.out.println("\n___________________________| ROOM TYPES & STATUS |___________________________\n");
        System.out.printf("| %-7s | %-10s | %-28s | %-6s | %-10s |\n",
                "Room No", "Type", "Features", "Price", "Status");
        System.out.println("_________________________________________________________________________");

        for (int i = 0; i < roomNo.length; i++)
            System.out.printf("| %-7s | %-10s | %-28s | %-6d | %-10s |\n",
                    roomNo[i], types[i], features[i], prices[i], status[i]);

        System.out.println("____________________________________________________________________________\n");
    }


    // ROOM BOOKING METHOD  
    public static void RoomBooking(Scanner sc) {
        String[] roomNo = { "101", "102", "103", "201", "202", "203", "204", "301", "302", "303", "401", "402", "403",
                "404" };
        String[] types = { "Standard", "Standard", "Standard", "Deluxe", "Deluxe", "Deluxe", "Deluxe",
                "Executive", "Executive", "Executive", "Suite", "Suite", "Suite", "Suite" };
        String[] features = { "Single Bed, Non-AC", "Single Bed, Non-AC", "Single Bed, Non-AC",
                "Double Bed, AC", "Double Bed, AC", "Double Bed, AC", "Double Bed, AC",
                "Double Bed, AC", "Double Bed, AC", "Double Bed, AC",
                "King Bed, AC, Lounge", "King Bed, AC, Lounge", "King Bed, AC, Lounge", "King Bed, AC, Lounge" };
        int[] prices = { 3000, 3000, 3000, 5000, 5000, 5000, 5000, 8000, 8000, 8000, 12000, 12000, 12000, 12000 };
        String[] defaultStatus = { "Available", "Booked", "Available", "Available", "Booked", "Available", "Booked",
                "Available", "Available", "Booked", "Available", "Booked", "Available", "Booked" };
        String[] status = new String[roomNo.length];

        try {
            BufferedReader br = new BufferedReader(new FileReader("statuses.txt"));
            String line = br.readLine();
            if (line != null) {
                String[] loadedStatus = line.split(",");
                for (int i = 0; i < status.length; i++)
                    status[i] = (i < loadedStatus.length) ? loadedStatus[i].trim() : defaultStatus[i];
            } else {
                System.arraycopy(defaultStatus, 0, status, 0, status.length);
            }
            br.close();
        } catch (IOException e) {
            System.arraycopy(defaultStatus, 0, status, 0, status.length);
        }

        while (true) {
            System.out.println("\n___________________________| ROOM TYPES & STATUS |___________________________\n");
            System.out.printf("| %-7s | %-10s | %-28s | %-6s | %-10s |\n",
                    "Room No", "Type", "Features", "Price", "Status");
            System.out.println("_________________________________________________________________________");

            for (int i = 0; i < roomNo.length; i++)
                System.out.printf("| %-7s | %-10s | %-28s | %-6d | %-10s |\n",
                        roomNo[i], types[i], features[i], prices[i], status[i]);

            System.out.println("_________________________________________________________________________\n");

            int index = -1;
            while (true) {
                try {
                    System.out.print("Enter Room Number to book (0 to return): ");
                    String input = sc.nextLine().trim();
                    if (input.equals("0"))
                        return;

                    boolean found = false;
                    index = -1;
                    for (int i = 0; i < roomNo.length; i++) {
                        if (roomNo[i].equals(input)) {
                            index = i;
                            found = true;
                            if (status[i].equals("Booked")) {
                                System.out.println("Room " + input + " is already booked. Choose another.");
                                index = -1;
                            }
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Invalid Room Number. Try again.");

                    if (index != -1)
                        break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Try again.");
                }
            }

            System.out.println("Selected Room: " + roomNo[index] + " (" + types[index] + ")");
            System.out.println("Features: " + features[index] + ", Price/Night: " + prices[index] + "\n");

            System.out.println("_______________| ROOM BOOKING FORM |_______________");
            String guestName = "", cnic = "", address = "";
            int nights = 0;

            do {
                System.out.print("Guest Name: ");
                guestName = sc.nextLine().trim();
            } while (guestName.isEmpty());

            do {
                System.out.print("CNIC (13 digits): ");
                cnic = sc.nextLine().trim();
            } while (cnic.length() != 13 || !cnic.matches("\\d+"));

            do {
                System.out.print("Address: ");
                address = sc.nextLine().trim();
            } while (address.isEmpty());

            while (true) {
                try {
                    System.out.print("Number of Nights: ");
                    nights = Integer.parseInt(sc.nextLine().trim());
                    if (nights > 0)
                        break;
                } catch (NumberFormatException e) {
                }
            }

            int guestId = (int) (Math.random() * 1000);
                        System.out.println("\n____________PLEASE REVIEW YOUR DETAILS___________ ");
            System.out.println("Guest ID     : " + guestId);
            System.out.println("Room No      : " + roomNo[index]);
            System.out.println("Guest Name   : " + guestName);
            System.out.println("CNIC         : " + cnic);
            System.out.println("Address      : " + address);
            System.out.println("Nights       : " + nights);
            System.out.println("Room Type    : " + types[index]);
            System.out.println("Price/Night  : " + prices[index]);

            char confirm = ' ';
            do {
                System.out.print("\nConfirm Your Booking Kindly. Press 'y' for confirm OR 'n' for cancel: ");
                String input = sc.nextLine().trim().toLowerCase();
                if (!input.isEmpty() && (input.charAt(0) == 'y' || input.charAt(0) == 'n')) {
                    confirm = input.charAt(0);
                    break;
                }
                System.out.println("Please enter y or n only!");
            } while (true);

            if (confirm == 'n') {
                System.out.println("Booking Cancelled! ");
                System.out.println("Returning to Hotel's Main Menu..... ");
                return;
            }

            status[index] = "Booked";

            int total = prices[index] * nights;
            double tax = total * 0.10;
            double grandTotal = total + tax;

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("guests.txt", true))) {

                bw.write(guestId + "," + roomNo[index] + "," + guestName + "," + cnic + "," + address + "," + nights
                        + "," + grandTotal);
                bw.newLine();

            } catch (IOException e) {
                System.out.println("Error saving guest info.");
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("statuses.txt"))) {
                for (int i = 0; i < status.length; i++) {
                    bw.write(status[i]);
                    if (i < status.length - 1)
                        bw.write(",");
                }
            } catch (IOException e) {
                System.out.println("Error saving room statuses.");
            }

            System.out.println("\n___________| BILL |___________\n");
            System.out.println("Guest ID   : " + guestId);
            System.out.println("Guest Name : " + guestName);
            System.out.println("Room No    : " + roomNo[index] + " (" + types[index] + ")");
            System.out.println("Nights     : " + nights);
            System.out.println("Total      : " + total);
            System.out.println("Tax (10%)  : " + tax);
            System.out.println("Grand Total: " + grandTotal);
            System.out.println("_______________________________\n");

            System.out.print("Book another room? (y/n): ");
            String again = sc.nextLine().trim().toLowerCase();

            if (!again.equals("y"))
                break;
        }
    }

    public static void roomVacate(Scanner sc) {
    String[] roomNo = { "101", "102", "103", "201", "202", "203", "204", "301", "302", "303", "401", "402", "403", "404" };
    String[] defaultStatus = { "Available", "Booked", "Available", "Available", "Booked", "Available", "Booked",
            "Available", "Available", "Booked", "Available", "Booked", "Available", "Booked" };
    String[] status = new String[roomNo.length];

    try {
        BufferedReader br = new BufferedReader(new FileReader("statuses.txt"));
        String line = br.readLine();
        if (line != null) {
            String[] loadedStatus = line.split(",");
            for (int i = 0; i < status.length; i++) {
                status[i] = (i < loadedStatus.length) ? loadedStatus[i].trim() : defaultStatus[i];
            }
        } else {
            for (int i = 0; i < status.length; i++) {
                status[i] = defaultStatus[i];
            }
        }
        br.close();
    } catch (IOException e) {
        System.out.println("Status file not found. Using default...");
        for (int i = 0; i < status.length; i++) {
            status[i] = defaultStatus[i];
        }
    }

    while (true) {

        System.out.println("\n___________________________| CURRENT ROOM STATUS |___________________________\n");
        System.out.printf("| %-7s | %-10s |\n", "Room No", "Status");
        System.out.println("______________________________________");
        for (int i = 0; i < roomNo.length; i++) {
            System.out.printf("| %-7s | %-10s |\n", roomNo[i], status[i]);
        }
        System.out.println("______________________________________\n");

        System.out.print("Enter Room Number to vacate/check-out (0 to cancel): ");
        String input = sc.nextLine().trim();

        if (input.equals("0")) {
            System.out.println("Returning to hotel menu...");
            return;
        }

        int index = -1;
        for (int i = 0; i < roomNo.length; i++) {
            if (roomNo[i].equals(input)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Invalid Room Number. Try again.");
            continue;
        }

        if (status[index].equals("Available")) {
            System.out.println("Room " + roomNo[index] + " is already Available!");
            continue;
        }

        System.out.print("Confirm check-out for Room " + roomNo[index] + "? (y/n): ");
        String confirm = sc.nextLine().trim().toLowerCase();
        if (!confirm.equals("y")) {
            System.out.println("Check-out cancelled.");
            continue;
        }

        status[index] = "Available";
        System.out.println("Room " + roomNo[index] + " is now Available!");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("statuses.txt"))) {
            
            for (int i = 0; i < status.length; i++) {
                bw.write(status[i]);
                if (i < status.length - 1)
                    bw.write(",");
            }
        } catch (IOException e) {
            System.out.println("Error saving updated status.");
        }

        System.out.print("Vacate another room? (y/n): ");
        String again = sc.nextLine().trim().toLowerCase();
        if (!again.equals("y"))
            break;
    }
}

    public static void protectedGuestInfo(Scanner sc) {
        System.out.print("Enter password to view guest info: ");
        String input = sc.nextLine();
        if (!input.equals("admin")) {
            System.out.println("Wrong password. Access denied.");
            return;
        }
        GuestInfos();
    }
        
    public static void GuestInfos() {
        System.out.println(
                "\n______________________________________| GUEST INFORMATION |___________________________________\n");
        System.out.printf("| %-8s | %-7s | %-18s | %-15s | %-25s | %-6s | %-11s |\n",
                "Guest ID", "Room No", "Name", "CNIC", "Address", "Nights", "Grand Total");
        System.out.println(
                "_____________________________________________________________________________________________________");

        try (BufferedReader br = new BufferedReader(new FileReader("guests.txt"))) {
            String line;
            boolean hasGuests = false;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length == 7) {
                    System.out.printf("| %-8s | %-7s | %-18s | %-15s | %-25s | %-6s | %-11s |\n",
                            details[0], details[1], details[2], details[3], details[4], details[5], details[6]);
                    hasGuests = true;
                }
            }
            if (!hasGuests)
                System.out.println("No guest information available yet!");
        } catch (IOException e) {
            System.out.println("No guest file found or error reading.");
        }
        System.out.println(
                "_____________________________________________________________________________________________________\n");
        
        System.out.println("Returning to hotel menu...");
    }

    // ========================= RESTAURANT SYSTEM =========================
    public static void restaurantMenuSystem(Scanner sc) {
        int choice = 0;

        do {
            System.out.println("\n_______________| RESTAURANT SYSTEM |_______________\n");
            System.out.println("1. Display Menu");
            System.out.println("2. Place Order");
            System.out.println("3. Order History (password protected)");
            System.out.println("4. Change Order History Password");
            System.out.println("5. Back to Main Menu");
            System.out.print("\nEnter choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1)
                    displayMenu();
                else if (choice == 2)
                    placeOrder(sc);
                else if (choice == 3)
                    protectedOrderHistory(sc);
                else if (choice == 4)
                    changeRestaurantPassword(sc);
                else if (choice == 5)
                    return;
                else
                    System.out.println("Invalid choice.");

            } catch (InputMismatchException e) {
                System.out.println("Numbers only.");
                sc.nextLine();
            }
        } while (true);
    }

    public static void displayMenu() {
        System.out.println("\n_______________| MENU |_______________\n");
        System.out.println("Handi & Karahi");
        for (int i = 0; i < 5; i++)
            System.out.println((i + 1) + ". " + menu[i][0] + " - Rs " + menu[i][1]);

        System.out.println("\nRice");

        for (int i = 5; i < menu.length; i++)
            System.out.println((i + 1) + ". " + menu[i][0] + " - Rs " + menu[i][1]);
    }

    public static void placeOrder(Scanner sc) {
        String paymentMethod = " ";

        int[] qty = new int[menu.length];

        System.out.print("Customer name: ");
        String name = sc.nextLine();

        char more = 'y';
        while (more == 'y') {

            displayMenu();

            try {
                System.out.print("Item number: ");
                int item = sc.nextInt();
                
                while (item < 1 || item > menu.length) {
                    System.out.println("Invalid item.");
                    item = sc.nextInt();
                }

                System.out.print("Quantity: ");
                int q = sc.nextInt();
                sc.nextLine();

                qty[item - 1] += q;

                System.out.print("More items? (y/n): ");
                more = sc.nextLine().charAt(0);

            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                sc.nextLine();
            }
        }

        double total = 0;
        String record = "Customer: " + name + "\n";

        System.out.println("\n--- Order Summary ---");
        for (int i = 0; i < menu.length; i++) {
            if (qty[i] > 0) {
                int price = Integer.parseInt(menu[i][1]);
                double sub = price * qty[i];
                total += sub;
                System.out.println(menu[i][0] + " x" + qty[i] + " = " + sub);
                record += menu[i][0] + " x" + qty[i] + " = " + sub + "\n";
            }
        }

        double tax = total * 0.09;
        System.out.println("Tax (9 %) = " + tax);
        System.out.println("\nTotal = " + total);
        System.out.println("Grand Total with tax = " + (total + tax));
        System.out.println("Grand Total for credit card holders (4 % tax) = " + (total + (total * 0.04)));
        System.out.println("\n----------------");
        System.out.print("\nCard or cash? =  ");

        paymentMethod = sc.nextLine();

        while (!paymentMethod.equalsIgnoreCase("card") && !paymentMethod.equalsIgnoreCase("cash")) {
            System.out.println("Invalid input. Try again.");
            paymentMethod = sc.nextLine();
        }

        record += "Total: " + total + "\n";
        record += "Grand Total with tax: " + (total + tax) + "\n";
        record += "Payment method: " + paymentMethod + "\n";
        record += "----------------\n";

        System.out.println("\nPlease wait for your order now");
        System.out.println("\nReturning to main menu...");

        saveOrder(record);
    }

    public static void saveOrder(String record) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(orderFile, true));
            pw.print(record);
            pw.close();
        } catch (IOException e) {
            System.out.println("Order save failed.");
        }
    }

    public static void protectedOrderHistory(Scanner sc) {
        System.out.print("Enter password to view order history: ");
        String input = sc.nextLine();

        if (!input.equals(restaurantPassword)) {
            System.out.println("Wrong password. Access denied.");
            return;
        }

        System.out.println("\n_______________| ORDER HISTORY |_______________\n");
        try (BufferedReader br = new BufferedReader(new FileReader(orderFile))) {
            String line;
            boolean hasOrders = false;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
                hasOrders = true;
            }
            if (!hasOrders)
                System.out.println("No orders placed yet!");

        } catch (IOException e) {
            System.out.println("No orders found.");
        }
    }
}
