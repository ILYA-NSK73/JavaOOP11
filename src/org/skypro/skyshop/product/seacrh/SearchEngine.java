package org.skypro.skyshop.product.seacrh;

import org.skypro.skyshop.product.exception.BestResultNotFound;
import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
    private final List<Searchable> items = new LinkedList<>();

    public SearchEngine() {
    }

    public void add(Searchable item) {
        items.add(item);
    }

    public List<Searchable> search(String query) {
        List<Searchable> result = new LinkedList<>();

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            String term = item.getSearchTerm();
            if (term != null && term.contains(query)) {
                result.add(item);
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

