package com.matthieu.aoc.resolver.year_2026;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;

public class Resolver8p2 extends Resolver8p1 {
    
    private long passwordStart;
    private long passwordEnd;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        super.prepareData(values);
        this.passwordStart = Integer.parseInt(values.get(1).split(" ")[2]);
        this.passwordLength = Integer.parseInt(values.get(2).split(" ")[2]);
        this.passwordEnd = passwordStart + passwordLength;
        this.step = 1;
    }

}
