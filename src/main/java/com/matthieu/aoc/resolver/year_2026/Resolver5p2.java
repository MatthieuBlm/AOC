package com.matthieu.aoc.resolver.year_2026;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

import com.matthieu.aoc.exception.PrepareDataException;

public class Resolver5p2 extends Resolver5p1 {

    private Set<Integer> numbers;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        super.prepareData(values);
        this.numbers = new HashSet<>();

        this.numbers.add(0);
    }

    @Override
    public boolean solve() throws Exception {
        final AtomicBoolean hasNewNumber = new AtomicBoolean(false);

        do {
            hasNewNumber.set(false);

            Set<Integer> newNumbers = new HashSet<>();
            
            this.numbers.forEach(n -> {
                
                this.buttons.forEach(button -> {
                    int newValue = this.applyButton(n, button);

                    if(!numbers.contains(newValue) && newValue <= 9999) {
                        newNumbers.add(newValue);
                        hasNewNumber.set(true);
                    }
                });
            });

            numbers.addAll(newNumbers);

        } while(hasNewNumber.get());


        return true;
    }

    @Override
    public String get() {
        return "" + numbers.stream().mapToInt(i -> i).sum();
    }

}
