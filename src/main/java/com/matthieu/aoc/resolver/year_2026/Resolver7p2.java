package com.matthieu.aoc.resolver.year_2026;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.Point;

public class Resolver7p2 extends Resolver7p1 {
    
    private Map<String, Point> coordinates;
    private Point xCoordinates;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        List<String> reverseFrom = values.stream()
            .filter(s -> s.contains("from"))
            .map(this::reverse)
            .toList();

        values.addAll(reverseFrom);


        // ---
        List<List<String>> betweens = values.stream().filter(s -> s.contains("between")).map(s -> s.split(" ")).map(s -> List.of(s[0], s[3], s[5])).toList(); // 373
        List<List<String>> from = values.stream().filter(s -> s.contains("from")).map(s -> s.split(" ")).map(s -> List.of(s[0], s[4])).toList();
        
        List<List<String>> betweensWithFrom = betweens.stream().filter(b -> from.stream().anyMatch(f -> b.containsAll(f))).toList();
        
        System.out.println(betweens.get(0).stream().collect(Collectors.joining(",")));
        System.out.println(from.get(0).stream().collect(Collectors.joining(",")));
        System.out.println(betweensWithFrom.size());
        // ---
        // ---
        // Calc all precise point
        coordinates = values.stream()
                .filter(s -> s.contains("at"))
                .map(s -> s.split(" "))
                .collect(Collectors.toMap(s -> s[0], s -> new Point(Integer.parseInt(s[3].split(",")[0]), Integer.parseInt(s[3].split(",")[1]))));
        
        values.stream()
                .filter(s -> s.contains("from"))
                .map(s -> s.split(" "))
                .filter(s -> coordinates.containsKey(s[0]) || coordinates.containsKey(s[4]))
                .forEach(s -> {
                            Point reference = coordinates.get(s[0]);
                            int x = Integer.parseInt(s[2].split(",")[0]);
                            int y = Integer.parseInt(s[2].split(",")[1]);
                            
                            if(reference != null) {
                                coordinates.put(s[4], reference.add(new Point(x, y)));
                            } else {
                                reference = coordinates.get(s[4]);
                                coordinates.put(s[0], reference.add(new Point(-x, -y)));
                            }
                        });
        // ---
        // ---
        Set<String> precisePoints = this.coordinates.keySet();
        List<List<String>> betweensWithPoint = betweens.stream().filter(b -> b.stream().anyMatch(precisePoints::contains)).toList(); // 102

        List<List<String>> betweensInCommon = betweensWithPoint.stream()
                .filter(s -> betweensWithPoint.stream().anyMatch(s2 -> s.contains(s2.get(0)) || s.contains(s2.get(1)) || s.contains(s2.get(2))))
                .toList(); // 102

        
        

        System.out.println(betweens.size() + " " + betweensWithPoint.size() + " " + betweensInCommon.size());


        this.instructions = this.buildInstructions(values);
    }

    @Override
    public boolean solve() throws Exception {

        // this.xCoordinates = this.instructions.get("X").get(0).getCoordinates();
        this.xCoordinates = new Point();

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
