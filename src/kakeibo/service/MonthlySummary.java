package kakeibo.service;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kakeibo.model.Entry;

public class MonthlySummary implements Summary {
    public static final DateTimeFormatter YEAR_MONTH_FORMAT = DateTimeFormatter.ofPattern("yyyy/MM");

    @Override
    public String getTitle() {
        return "==== 月別の収支 ====";
    }

    @Override
    public Map<String, Integer> summarize(List<Entry> entries) {
        Map<String, Integer> monthlySummaries = new HashMap<>();
        for (Entry entry : entries) {
            String key = entry.getDate().format(YEAR_MONTH_FORMAT);
            if (monthlySummaries.containsKey(key)) {
                int current = monthlySummaries.get(key);
                monthlySummaries.put(key, current + entry.getSignedAmount());
            } else {
                monthlySummaries.put(key, entry.getSignedAmount());
            }
        }
        return monthlySummaries;
    }
}
