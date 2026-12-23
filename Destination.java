import java.io.Serializable;

public class Destination implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private String location;
    private String description ;

    public Destination(int id, String name, String location, String description) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getLocation() {
        return location;
    }
    public String getDescription() {
        return description;
    }
    @Override
    public String toString() {
        return "Destination [id=" + id + ", name=" + name + ", location=" + location + ", description=" + description
                + "]";
    }
    
}