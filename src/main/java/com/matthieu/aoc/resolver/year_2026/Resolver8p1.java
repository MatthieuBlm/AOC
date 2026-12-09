package com.matthieu.aoc.resolver.year_2026;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver8p1 implements Resolver {

    protected List<Character> seed;
    protected int passwordStart;
    protected int passwordEnd;
    protected int passwordLength;
    protected int step;

    protected String password;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        char[] seedChars = values.get(0).split(" ")[1].toCharArray();
        this.seed = IntStream.range(0, seedChars.length)
                .mapToObj(i -> seedChars[i])
                .collect(Collectors.toCollection(ArrayList::new));
        this.passwordStart = Integer.parseInt(values.get(1).split(" ")[2]);
        this.passwordLength = Integer.parseInt(values.get(2).split(" ")[2]);
        this.passwordEnd = passwordStart + passwordLength;
        this.step = 1;
    }

    @Override
    public boolean solve() throws Exception {
        
        while(seed.size() < passwordEnd) {
            List<Character> toAppend = reverse(getToCopyChars(seed, step - 1, step - 1 + step));
            System.out.println(toAppend.stream().map(c -> c + "").collect(Collectors.joining()));
            this.seed.addAll(toAppend);
            this.step++;
        }

        password = this.extractPassword();
        return true;
    }

    @Override
    public String get() {
        return this.password;
    }

    protected String extractPassword() {
        return subList(seed, passwordStart - 1, passwordEnd - 1).stream()
                .map(c -> String.valueOf(c))
                .collect(Collectors.joining());
    }

    protected static List<Character> getToCopyChars(List<Character> chars, int fromIdex, int toIndex) {
        return subList(chars, fromIdex, toIndex);
    }

    protected static List<Character> reverse(List<Character> chars) {
        List<Character> l = new ArrayList<>(chars);
        Collections.reverse(l);
        return l;
    }

    protected void print() {
        System.out.println("Step " + step + ":");
        System.out.println(append(' ', seed.size() - step) + append('v', step));
        System.out.println(seed.stream().map(c -> "" + c).collect(Collectors.joining()));
        System.out.println(append(' ', step - 1) + append('^', step));

    }

    protected static String append(char c, int n) {
        return IntStream.range(0, n).mapToObj(i -> "" + c).collect(Collectors.joining());
    }

    protected static List<Character> subList(List<Character> value, int from, int to) {
        List<Character> sublist = new ArrayList<>();

        for(int i = from; i < to; i++) {
            sublist.add(value.get(i));
        }

        return sublist;
    }

    /**
     * a
     * bc
     * cde
     * deac
     * eacbed
     * 
     * a
     * cb
     * edc
     * caed
     * ebcae
     * cdebca
     * accdebc
     * deaccdeb
     * bedeaccde
     * acbedeaccd
     * ceacbedeacc
     */

}
