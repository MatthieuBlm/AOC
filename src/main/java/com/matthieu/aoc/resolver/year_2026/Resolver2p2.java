package com.matthieu.aoc.resolver.year_2026;

import java.util.ArrayList;
import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;

public class Resolver2p2 extends Resolver2p1 {

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        super.prepareData(values);

        List<Character> programCopy = new ArrayList<>(this.program);
        this.program.clear();

        Character currentColor = 'r';

        while(!programCopy.isEmpty()) {
            currentColor = this.getNextOptimalColor(programCopy, currentColor);
            programCopy.remove(currentColor);
            this.program.add(currentColor);
        }

        this.position = 0;
    }

    private Character getNextOptimalColor(List<Character> programCopy, char currentColor) {
        
        int fromPosition = this.waypoints.indexOf(currentColor);

        // Calc all possible distances
        List<Integer> possibleDistances = programCopy.stream()
            .map(c -> {
                position = fromPosition;
                return super.moveToNextPosition(c);
            })
            .toList();

        // Find largest distance index
        int maxDistanceIndex = 0;
        int maxDistance = possibleDistances.get(0);
        for (int i = 1; i < possibleDistances.size(); i++) {
            if (possibleDistances.get(i) > maxDistance) {
                maxDistance = possibleDistances.get(i);
                maxDistanceIndex = i;
            }
        }

        return programCopy.get(maxDistanceIndex);
    }

}
