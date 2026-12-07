package com.matthieu.aoc.resolver.year_2026;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Point;

public class Resolver7p2 extends Resolver7p1 {
    
    private Point xCoordinates;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        List<String> reverseFrom = values.stream()
            .filter(s -> s.contains("from"))
            .map(this::reverse)
            .toList();

        values.addAll(reverseFrom);

        this.instructions = this.buildInstructions(values);
    }

    @Override
    public boolean solve() throws Exception {

        this.xCoordinates = this.instructions.get("X").get(0).getCoordinates();

        return true;
    }

        @Override
    public String get() {
        return this.xCoordinates.x() + "," + this.xCoordinates.y();
    }

    private String reverse(String instruction) {
        String[] splitted = instruction.split(" ");

        String p1Name = splitted[0];
        String p2Name = splitted[4];
        String[] coords = splitted[2].split(",");
        int x = Integer.parseInt(coords[0]);
        int y = Integer.parseInt(coords[1]);

        return p2Name + " is " + (-x) + "," + (-y) + " from " + p1Name;
    }

}
