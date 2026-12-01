package com.matthieu.aoc.resolver.year_2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver1p1 implements Resolver {

    protected List<Integer> values;
    protected Map<Integer, Integer> frequencies;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.values = values.stream().map(Integer::parseInt).toList();
        this.frequencies = new HashMap<>();
    }

    @Override
    public boolean solve() throws Exception {
        this.values.forEach(i -> frequencies.compute(i, (k, v) -> v == null ? 1 : v + 1));

        return true;
    }

    @Override
    public String get() {
        List<Integer> maxValues = this.frequencies
        .entrySet()
        .stream()
        .sorted((e1, e2) -> e2.getValue() - e1.getValue())
        .map(Map.Entry::getKey)
        .toList();

        return "" + maxValues.get(0) * maxValues.get(1) * maxValues.get(2);
    }

}
