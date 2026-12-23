import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DestinationService service = new DestinationService();
    public static void main(String []args){

        while (true) {
            System.out.println("\n=== TripAura: Destination Management ===");
            System.out.println("1. Add Destination");
            System.out.println("2. View All Destinations");
            System.out.println("3. Search Destinations");
            System.out.println("4. Update Destination");
            System.out.println("5. Remove Destination");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> handleViewAll();
                case 3 -> handleSearch();
                case 4 -> handleUpdate();
                case 5 -> handleDelete();
                case 6 -> {
                    System.out.println("Thank you for using TripAura!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please enter 1-6.");
            }
        }
    }


private static void handleAdd() {
        System.out.print("Destination Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Location: ");
        String location = scanner.nextLine().trim();
        System.out.print("Description: ");
        String desc = scanner.nextLine().trim();

        if (name.isEmpty() || location.isEmpty()) {
            System.out.println("Name and Location cannot be empty.");
            return;
        }
        service.addDestination(name, location, desc);
        System.out.println("Destination added successfully!");
    }



private static void handleViewAll() {
        List<Destination> list = service.getAllDestinations();
        if (list.isEmpty()) {
            System.out.println("No destinations available.");
            return;
        }
        System.out.println("\n--- Saved Destinations ---");
        for (Destination d : list) {
            System.out.println(d);
            System.out.println();
        }
    }    

    private static void handleSearch() {
        System.out.print("Enter name or location keyword: ");
        String keyword = scanner.nextLine().trim();
        service.searchDestinations(keyword);
    }

    private static void handleUpdate() {
        System.out.print("Enter Destination ID to update: ");
        int id = readInt();
        Destination existing = service.findById(id);
        if (existing == null) {
            System.out.println("Destination ID not found.");
            return;
        }
        System.out.println("Updating: " + existing.getName() + " (press Enter to keep current value)");
        System.out.print("New Name: ");
        String newName = scanner.nextLine().trim();
        System.out.print("New Location: ");
        String newLocation = scanner.nextLine().trim();
        System.out.print("New Description: ");
        String newDesc = scanner.nextLine().trim();

        service.updateDestination(id, newName, newLocation, newDesc);
        System.out.println("Destination updated successfully!");
    }

    private static void handleDelete() {
        System.out.print("Enter Destination ID to remove: ");
        int id = readInt();
        if (service.removeDestination(id)) {
            System.out.println("Destination removed successfully!");
        } else {
            System.out.println("Destination ID not found.");
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}




