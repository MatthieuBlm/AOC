package com.matthieu.aoc.resolver.year_2026;

import static org.mockito.Answers.values;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Point;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver7p1 implements Resolver {

    protected Map<String, List<Instruction>> instructions;
    protected Point shovelCoords;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.instructions = this.buildInstructions(values);
    }

    @Override
    public boolean solve() throws Exception {

        this.shovelCoords = this.instructions.get("SHOVEL").get(0).getCoordinates();

        return true;
    }

    @Override
    public String get() {
        return this.shovelCoords.x() + "," + this.shovelCoords.y();
    }

    protected Map<String, List<Instruction>> buildInstructions(List<String> descriptions) {
        return descriptions.stream()
                    .map(this::buildInstruction)
                    .collect(Collectors.toMap(i -> i.getName(), i -> new ArrayList<>(List.of(i)), (first, second) -> {
                        first.addAll(second);
                        return first;
                    }));
    } 

    protected Instruction buildInstruction(String description) {
        String[] splitted = description.split(" ");

        if(splitted[2].equals("at")) {
            return new At(splitted);
        }
        if(splitted[2].equals("between")) {
            return new Between(splitted);
        }
        if(splitted[3].equals("from")) {
            return new Delta(splitted);
        }

        throw new IllegalStateException("Should not be reached. Unknown description: "+ description);
    }

    protected interface Instruction {
        String getName();
        Point getCoordinates();
    }

    protected class At implements Instruction {

        private String name;
        private Point coordinates;

        protected At(String[] description) {
            this.name = description[0];
            String[] coordsDescription = description[3].split(",");
            this.coordinates = new Point(Integer.parseInt(coordsDescription[0]), Integer.parseInt(coordsDescription[1]));
        }

        public String getName() {
            return this.name;
        }

        public Point getCoordinates() {
            return this.coordinates;
        }
    }

    protected class Delta implements Instruction {

        private String name;
        private String referentialPointName;
        private Point delta;
        private Point coordinates;

        protected Delta(String[] description) {
            this.name = description[0];
            this.referentialPointName = description[4];
            String[] deltaDescription = description[2].split(",");
            this.delta = new Point(Integer.parseInt(deltaDescription[0]), Integer.parseInt(deltaDescription[1]));
        }

        public String getName() {
            return this.name;
        }

        public Point getCoordinates() {
            if(this.coordinates == null) {
                Optional<Point> optionalCoordinate = getOneRelevantCoordinate(referentialPointName);

                if(optionalCoordinate.isEmpty()) {
                    return null;
                }

                this.coordinates = optionalCoordinate.get().add(delta);
            }

            return this.coordinates;
        }
    }

    protected class Between implements Instruction {
        
        private String name;
        private String p1Name;
        private String p2Name;
        private Point coordinates;

        protected Between(String[] description) {
            this.name = description[0];
            this.p1Name = description[3];
            this.p2Name = description[5];
        }

        public String getName() {
            return this.name;
        }

        public Point getCoordinates() {
            if(coordinates == null) {
                Optional<Point> p1 = getOneRelevantCoordinate(p1Name);
                Optional<Point> p2 = getOneRelevantCoordinate(p2Name);

                if(p1.isEmpty() || p2.isEmpty()) {
                    return null;
                }
    
                int x = (p1.get().x() + p2.get().x()) / 2;
                int y = (p1.get().y() + p2.get().y()) / 2;
    
                this.coordinates = new Point(x, y);
            }

            return this.coordinates;
        }
    }

    protected Optional<Point> getOneRelevantCoordinate(String pointName) {
        return instructions.get(pointName).stream()
                    .map(Instruction::getCoordinates)
                    .filter(Objects::nonNull)
                    .findAny();
    }

}
