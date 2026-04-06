package org.skypro.skyshop.product.seacrh;

import org.skypro.skyshop.product.exception.BestResultNotFound;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final List<Searchable> items = new LinkedList<>();

    public SearchEngine() {
    }

    public void add(Searchable item) {
        items.add(item);
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> result = new TreeMap<>();

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            String term = item.getSearchTerm();
            if (term != null && term.contains(query)) {
                result.put(item.getName(), item);
            }
        }
        return result;
    }

    public Searchable findBest(String search) throws BestResultNotFound {
        if (search == null || search.isEmpty()) {
            throw new BestResultNotFound(search);
        }

        Searchable best = null;
        int bestCount = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }

            String term = item.getSearchTerm();
            if (term == null || term.isEmpty()) {
                continue;
            }

            int count = countOccurrences(term, search);
            if (count > bestCount) {
                bestCount = count;
                best = item;
            }
        }

        if (best == null || bestCount == 0) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    private int countOccurrences(String text, String substring) {
        int count = 0;
        int index = 0;

        int pos = text.indexOf(substring, index);
        while (pos != -1) {
            count++;
            index = pos + substring.length();
            pos = text.indexOf(substring, index);
        }

        return count;
    }
}

