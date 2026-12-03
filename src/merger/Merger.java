package merger;

import java.util.ArrayList;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2) throws IllegalArgumentException {
        if (!isValid(list1) || !isValid(list2)) {
            throw new IllegalArgumentException("Lists must be non-null, strictly increasing, and contain no null or duplicate elements.");
        }

        List<Integer> result = new ArrayList<>(list1.size() + list2.size());
        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {
            int val1 = list1.get(i);
            int val2 = list2.get(j);

            if (val1 < val2) { result.add(val1); i++; }

            else if (val2 < val1) { result.add(val2); j++; }

            else { // Both are equal: add once to avoid duplicates in the result
                result.add(val1); i++; j++;
            }
        }

        while (i < list1.size())
            result.add(list1.get(i++));

        while (j < list2.size())
            result.add(list2.get(j++));

        return result;
    }

    private boolean isValid(List<Integer> list) {
        if (list == null) return false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null) return false;
            if (i > 0 && list.get(i) <= list.get(i - 1)) return false;
        }
        return true;
    }
}