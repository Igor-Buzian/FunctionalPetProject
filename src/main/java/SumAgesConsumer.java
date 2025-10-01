import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

public class SumAgesConsumer implements Consumer<Map.Entry<String, Integer>> {
    private AtomicLong totalAge = new AtomicLong(1);

    @Override
    public void accept(Map.Entry<String, Integer> entry) {
        totalAge.addAndGet(entry.getValue());
    }

    public long getTotalAge() {
        return totalAge.get();
    }
}
