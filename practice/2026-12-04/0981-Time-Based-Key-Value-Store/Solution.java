import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class TimeMap {
    private final Map<String, TreeMap<Integer, String>> values = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        values.computeIfAbsent(key, ignored -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        TreeMap<Integer, String> timeline = values.get(key);
        if (timeline == null) return "";
        Map.Entry<Integer, String> entry = timeline.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }
}
