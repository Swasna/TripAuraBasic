import java.util.List;

public class DestinationService {
    private DataFile data;

    public DestinationService() {
        this.data = FileHandler.loadData();
        // Add sample destinations if starting for the first time
        if (data.destinations.isEmpty()) {
            addDestination("Ooty", "Tamil Nadu", "Scenic hill station known for tea gardens and Nilgiri Mountain Railway.");
            addDestination("Munnar", "Kerala", "Rolling hills, misty valleys, and sprawling green plantations.");
        }
    }

    public void addDestination(String name, String location, String description) {
        Destination d = new Destination(data.nextDestinationId++, name, location, description);
        data.destinations.add(d);
        FileHandler.saveData(data);
    }

    
    public List<Destination> getAllDestinations() {
        return data.destinations;
    }

    public Destination findById(int id) {
        for (Destination d : data.destinations) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public void searchDestinations(String keyword) {
        String query = keyword.toLowerCase();
        boolean found = false;
        for (Destination d : data.destinations) {
            if (d.getName().toLowerCase().contains(query) ||
                d.getLocation().toLowerCase().contains(query)) {
                System.out.println(d);
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No destinations matched \"" + keyword + "\".");
        }
    }


    public boolean updateDestination(int id, String newName, String newLocation, String newDescription) {
        Destination d = findById(id);
        if (d == null) {
            return false;
        }
        if (!newName.isEmpty()) d.setName(newName);
        if (!newLocation.isEmpty()) d.setLocation(newLocation);
        if (!newDescription.isEmpty()) d.setDescription(newDescription);
        FileHandler.saveData(data);
        return true;
    }


    public boolean removeDestination(int id) {
        boolean removed = data.destinations.removeIf(d -> d.getId() == id);
        if (removed) {
            FileHandler.saveData(data);
        }
        return removed;
    }
}