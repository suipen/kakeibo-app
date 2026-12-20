import java.util.List;
import java.util.Map;

public interface Summary {
    String getTitle();

    Map<String, Integer> summarize(List<Entry> entries);
}
