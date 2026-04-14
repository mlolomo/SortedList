import java.util.ArrayList;

public class SortedList {

    private ArrayList<String> data;

    public SortedList() {
        data = new ArrayList<>();
    }

    public int indexOf(String target) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = data.get(mid).compareToIgnoreCase(target);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public int insertionPoint(String target) {
        int low = 0;
        int high = data.size();

        while (low < high) {
            int mid = low + (high - low) / 2;
            int cmp = data.get(mid).compareToIgnoreCase(target);

            if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public void add(String value) {
        int pos = insertionPoint(value);
        data.add(pos, value);
    }

    public SearchResult search(String target) {
        int idx = indexOf(target);
        if (idx >= 0) {
            return new SearchResult(true, idx, target);
        }
        int ip = insertionPoint(target);
        return new SearchResult(false, ip, target);
    }

    public void clear() {
        data.clear();
    }

    public int size() {
        return data.size();
    }

    public String get(int index) {
        return data.get(index);
    }

    @Override
    public String toString() {
        if (data.isEmpty()) return "(list is empty)";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.size(); i++) {
            sb.append(String.format("[%d] %s%n", i, data.get(i)));
        }
        return sb.toString();
    }

    public static class SearchResult {
        public final boolean found;
        public final int index;
        public final String target;

        public SearchResult(boolean found, int index, String target) {
            this.found  = found;
            this.index  = index;
            this.target = target;
        }

        @Override
        public String toString() {
            if (found) {
                return String.format("Found \"%s\" at index %d.", target, index);
            } else {
                return String.format(
                        "\"%s\" not in list. It would be inserted at index %d.",
                        target, index);
            }
        }
    }
}