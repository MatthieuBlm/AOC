package com.matthieu.aoc.resolver.year_2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.graph.DijkstraSolver;
import com.matthieu.aoc.model.graph.Node;
import com.matthieu.aoc.model.matrix.Matrix;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver6p1 implements Resolver {

    protected Map<Integer, Node> lights;
    protected Matrix<Node> grid;
    protected List<Node> corners;
    protected Node centeredNode;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.lights = new HashMap<>();

        values.forEach(this::parseLights);
        
        corners = this.findCorners(lights.values());

        DijkstraSolver.calculateShortestPathFromSource(corners.get(0));

        corners.sort((n1, n2) -> n1.getDistance() - n2.getDistance());
        
        int gridWidth = corners.get(1).getDistance();
        int gridHeight = corners.get(2).getDistance();

        this.grid = new Matrix<>(gridWidth + 1, gridHeight + 1, () -> null);
    }

    @Override
    public boolean solve() throws Exception {
        int distanceFromCorner = grid.getHeight() / 2 + grid.getWidth() / 2;

        List<Node> fromCorner0 = this.lights.values().stream().filter(light -> light.getDistance() == distanceFromCorner).toList();
        
        DijkstraSolver.resetDistances(lights.values());
        DijkstraSolver.calculateShortestPathFromSource(corners.get(1));
        
        List<Node> fromCorner1 = this.lights.values().stream().filter(light -> light.getDistance() == distanceFromCorner).toList();
        
        DijkstraSolver.resetDistances(lights.values());
        DijkstraSolver.calculateShortestPathFromSource(corners.get(2));
        
        List<Node> fromCorner2 = this.lights.values().stream().filter(light -> light.getDistance() == distanceFromCorner).toList();

        List<Node> filteredNodeFrom0and1 = fromCorner0.stream().filter(light -> fromCorner1.contains(light)).toList();

        centeredNode = filteredNodeFrom0and1.stream().filter(light -> fromCorner2.contains(light)).findAny().orElseThrow();

        return true;
    }

    @Override
    public String get() {
        return centeredNode.getName();
    }

    protected List<Node> findCorners(Collection<Node> nodes) {
        return nodes.stream()
                    .filter(n -> n.getAdjacentNodes().keySet().size() == 2)
                    .collect(Collectors.toCollection(ArrayList::new));
    }

    protected void parseLights(String value) {
        String[] splitted = value.split("-");
        int idLight = Integer.parseInt(splitted[0]);
        List<Integer> othersIds = Arrays.stream(splitted[1].split(",")).map(Integer::parseInt).toList();
        
        Node light = this.lights.getOrDefault(idLight, new Node(String.valueOf(idLight)));

        this.lights.put(idLight, light);

        for(Integer id : othersIds) {
            Node adjacentNode = this.lights.getOrDefault(id, new Node(String.valueOf(id)));

            light.addDestination(adjacentNode, 1);
            adjacentNode.addDestination(light, 1);

            this.lights.put(id, adjacentNode);
        }

    }
    
}
