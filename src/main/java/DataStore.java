import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class DataStore {
    public static final List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
    public static final List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    public static final Map<String, Integer> nameToAge = Map.of(
            "Alice", 30,
            "Bob", 25,
            "Charlie", 35,
            "David", 28,
            "Eve", 22
    );
}
