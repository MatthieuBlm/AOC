package com.matthieu.aoc.resolver.year_2026;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver2p1 implements Resolver {

    protected List<Character> program;
    protected List<Character> waypoints;
    protected int position;
    protected long distance;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.waypoints = List.of('r', 'o', 'y', 'g', 'b', 'v');
        
        this.program = IntStream.range(0, values.get(0).length())
            .mapToObj(i -> values.get(0).charAt(i))
            .collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public boolean solve() throws Exception {
        this.distance = this.program.stream().mapToInt(this::moveToNextPosition).sum();

        return true;
    }

    @Override
    public String get() {
        return "" + distance;
    }

    protected int moveToNextPosition(Character nextPosition) {
        int distanceTraveled = 0;
        do {
            this.position = (position + 1) % waypoints.size();
            distanceTraveled++;
        } while(!this.waypoints.get(position).equals(nextPosition));

        return distanceTraveled;
    }

}
