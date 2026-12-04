package com.matthieu.aoc.resolver.year_2026;

import java.util.List;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.CustomBaseNumber;
import com.matthieu.aoc.resolver.Resolver;

public class Resolver4p1 implements Resolver {

    protected List<String> barcodes;
    protected long shortestSequenceLength;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.barcodes = values;
    }

    @Override
    public boolean solve() throws Exception {

        this.shortestSequenceLength = this.barcodes.stream()
            .mapToInt(this::getLowestSequence)
            .sum();

        return true;
    }

    @Override
    public String get() {
        return "" + shortestSequenceLength;
    }

    protected int getLowestSequence(String barcode) {
        int unknownCount = (int) barcode.chars().filter(c -> c == '?').count();
        CustomBaseNumber unknownNumber = new CustomBaseNumber(unknownCount, new char[]{'r', 'o', 'y', 'g', 'b', 'v'});
        int shortestSequenceLength = Integer.MAX_VALUE;

        if(unknownCount == 0) {
            return findShortestSequence(barcode);
        }

        // Test first value
        String newBarcode = buildBarcode(barcode, unknownNumber);
        shortestSequenceLength = Math.min(shortestSequenceLength, findShortestSequence(newBarcode));

        while(!unknownNumber.isMaxValue()) {
            unknownNumber.increment();

            System.out.println(unknownNumber);

            newBarcode = buildBarcode(barcode, unknownNumber);
            shortestSequenceLength = Math.min(shortestSequenceLength, findShortestSequence(newBarcode));
        }

        return shortestSequenceLength;
    }

    protected String buildBarcode(String barcode, CustomBaseNumber replacements) {
        String newBarcode = barcode;

        for(int i = 0; i < replacements.stringValue().length(); i++) {
            newBarcode = newBarcode.replaceFirst("\\?", replacements.get(i) + "");
        }

        System.out.println(newBarcode);

        return newBarcode;
    }

    protected int findShortestSequence(String barcode) {
        for(int i = 1; i <= barcode.length(); i++) {
            String sequence = barcode.substring(0, i);
            String mutatedBarcode = barcode;

            while(mutatedBarcode.startsWith(sequence)) {
                mutatedBarcode = mutatedBarcode.substring(sequence.length());
            }

            if(mutatedBarcode.length() == 0 || sequence.startsWith(mutatedBarcode)) {
                return sequence.length();
            }
        }

        return barcode.length();
    }
}
