package com.matthieu.aoc.resolver.year_2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.CustomBaseNumber;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver5p1 implements Resolver {

    @FunctionalInterface 
    private interface ButtonFunction {
        int apply(int screen, int value);
    }

    @FunctionalInterface 
    private interface ButtonTriFunction {
        int apply(int screen, int valueA, int valueB);
    }

    @FunctionalInterface 
    private interface ButtonSupplier {
        int apply(int screen);
    }

    protected int screen;
    protected CustomBaseNumber buttonCombination;
    protected List<String> buttons;
    protected int buttonSequenceSize;
    protected Set<Integer> calculatedNumbers;

    // Button logic
    protected ButtonFunction put = (s, v) -> s != 0 ? Integer.valueOf(s + "" + v) : v;
    protected ButtonFunction mult = (s, v) -> s * v;
    protected ButtonFunction div = (s, v) -> s / v;
    protected ButtonTriFunction swap = (s, va, vb) -> Integer.valueOf(String.valueOf(s).chars().mapToObj(c -> Character.getNumericValue(c) == va ? String.valueOf(vb) : Character.getNumericValue(c) + "").collect(Collectors.joining()));
    protected ButtonSupplier oct = s -> Integer.valueOf(Integer.toString(s, 8));
    protected ButtonSupplier bksp = s -> s <= 9 ? 0 : Integer.valueOf(String.valueOf(s).substring(0, String.valueOf(s).length() - 1));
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
                screen = applyButton(screen, buttons.get(buttonIndex));
            }
        }
    }

    protected int applyButton(int value, String button) {
        if(button.contains("*")) {
            return mult.apply(value, pickInt(button, 2));
        } else if(button.contains("/")) {
            return div.apply(value, pickInt(button, 2));
        } else if(button.contains("->")) {
            return swap.apply(value, pickInt(button, 1), pickInt(button, 4));
        } else if(button.contains("oct")) {
            return oct.apply(value);
        } else if(button.contains("bksp")) {
            return bksp.apply(value);
        } else {
            return put.apply(value, pickInt(button, 1));
        }
    }

    protected static int pickInt(String value, int index) {
        return Integer.valueOf("" + value.charAt(index));
    }

}
