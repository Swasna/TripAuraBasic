import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DataFile implements Serializable {
    private static final long serialVersionUID = 1L;
    public List<Destination> destinations = new ArrayList<>();
    public int nextDestinationId = 1;
    
}
