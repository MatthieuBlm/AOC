package com.matthieu.aoc.resolver.year_2026;

import java.util.List;
import java.util.Map;

public class Resolver1p2 extends Resolver1p1 {

    @Override
    public String get() {
        List<Integer> maxValues = this.frequencies
        .entrySet()
        .stream()
        .sorted((e1, e2) -> e1.getValue() - e2.getValue())
        .map(Map.Entry::getKey)
        .toList();

        return "" + maxValues.get(0) * maxValues.get(1) * maxValues.get(2);
    }

}
