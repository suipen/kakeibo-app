package kakeibo.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kakeibo.model.Entry;
import kakeibo.model.Expense;

public class CategorySummary implements Summary {
    @Override
    public String getTitle() {
        return "==== カテゴリ別の支出 ====";
    }

    @Override
    public Map<String, Integer> summarize(List<Entry> entries) {
        Map<String, Integer> categorySummaries = new HashMap<>();
        for (Entry entry : entries) {
            if (!(entry instanceof Expense)) {
                continue;
            }
            String key = entry.getCategory();
            if (categorySummaries.containsKey(key)) {
                int current = categorySummaries.get(key);
                categorySummaries.put(key, current + entry.getAmount());
            } else {
                categorySummaries.put(key, entry.getAmount());
            }
        }
        return categorySummaries;
    }
}
