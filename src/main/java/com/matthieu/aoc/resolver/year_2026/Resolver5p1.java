package com.matthieu.aoc.resolver.year_2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.CustomBaseNumber;
import com.matthieu.aoc.model.tuple.Duo;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver5p1 implements Resolver {

    protected long screen;
    protected CustomBaseNumber buttonCombination;
    protected List<String> buttons;
    protected int buttonSequenceSize;
    protected Set<Long> calculatedNumbers;

    // Button logic
    protected Function<Long, Long> put = v -> screen != 0 ? Long.valueOf(screen + "" + v) : v;
    protected Function<Long, Long> mult = v -> screen * v;
    protected Function<Long, Long> div = v -> screen / v;
    protected Function<Duo<Long, Long>, Long> swap = v -> Long.valueOf(String.valueOf(screen).chars().mapToObj(c -> Character.getNumericValue(c) == v.a() ? v.b().toString() : Character.getNumericValue(c) + "").collect(Collectors.joining()));
    protected Supplier<Long> oct = () -> Long.valueOf(Long.toString(screen, 8));
    protected Supplier<Long> bksp = () -> screen <= 9 ? 0 : Long.valueOf(String.valueOf(screen).substring(0, String.valueOf(screen).length() - 1));
    // ---

    // input [oct] [0->7] [1->9] [bksp] [*9] [/2] [4] [9] [*8]
    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.calculatedNumbers = new HashSet<>();
        this.buttons = Arrays.stream(values.get(0).split(" ")).toList();
        this.buttonSequenceSize = 3;
    }
    
    @Override
    public boolean solve() throws Exception {
        // + 1 for the possiblity to press no button
        char[] buttonSymbol = IntStream.range(0, buttons.size() + 1).map(i -> 48 + i).mapToObj(i -> Character.valueOf((char) i)).map(c -> c.toString()).collect(Collectors.joining()).toCharArray();
        this.buttonCombination = new CustomBaseNumber(buttonSequenceSize, buttonSymbol);
        
        while(!buttonCombination.isMaxValue()) {
            screen = 0;
            
            processCombination(buttonCombination);
            
            calculatedNumbers.add(screen);
            buttonCombination.increment();
        }

        // Last combination
        screen = 0;
        processCombination(buttonCombination);
        calculatedNumbers.add(screen);

        return true;
    }

    @Override
    public String get() {
        return "" + calculatedNumbers.stream().mapToLong(l -> l).sum();
    }

    protected void processCombination(CustomBaseNumber buttonCombination) {
        screen = 0;

        for(int i = 0; i < buttonCombination.length(); i++) {
            int buttonIndex = Integer.valueOf(buttonCombination.get(i) + "");

            if(buttonIndex < buttons.size()) {
                applyButton(buttons.get(buttonIndex));
            }
        }
    }

    protected void applyButton(String button) {
        if(button.contains("*")) {
            screen = mult.apply(pickLong(button, 2));
        } else if(button.contains("/")) {
            screen = div.apply(pickLong(button, 2));
        } else if(button.contains("->")) {
            screen = swap.apply(new Duo<>(pickLong(button, 1), pickLong(button, 4)));
        } else if(button.contains("oct")) {
            screen = oct.get();
        } else if(button.contains("bksp")) {
            screen = bksp.get();
        } else {
            screen = put.apply(pickLong(button, 1));
        }
    }

    protected static long pickLong(String value, int index) {
        return Long.valueOf("" + value.charAt(index));
    }

    public static void main(String[] args) {
        Resolver5p1 r = new Resolver5p1();

        r.screen = 99;
        r.applyButton("[1->9]");

        System.out.println(r.screen);

        char c = '1';
        System.out.println(String.valueOf(c));
    }

}
