package kakeibo.service;

import java.util.List;
import java.util.Map;

import kakeibo.model.Entry;

public interface Summary {
    String getTitle();

    Map<String, Integer> summarize(List<Entry> entries);
}
