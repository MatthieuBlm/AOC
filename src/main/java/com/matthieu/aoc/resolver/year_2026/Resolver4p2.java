package com.matthieu.aoc.resolver.year_2026;

import java.util.List;
import java.util.stream.Collectors;

import com.matthieu.aoc.exception.PrepareDataException;

public class Resolver4p2 extends Resolver4p1 {

    private String barcode;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.barcode = values.stream().collect(Collectors.joining());
    }

    @Override
    public boolean solve() throws Exception {
        // For each sequence length from 2
        mainLoop:
        for (int i = 2; i < barcode.length(); i++) {

            String sequence = barcode.substring(0, i);

            // For each seqence position from 0
            positionLoop:
            for (int k = 0; k < barcode.length(); k += i) {

                // For each char in sequence
                for (int c = 0; c < sequence.length(); c++) {

                    if (!(barcode.charAt(k + c) == sequence.charAt(c) || barcode.charAt(k + c) == '?' || sequence.charAt(c) == '?')) {
                        // Impossible match
                        break positionLoop;

                    } else if (k + c == barcode.length() - 1) {
                        // Reached last char, every other match
                        shortestSequenceLength = sequence.length();
                        break mainLoop;
                    }
                }
            }
        }

        return true;
    }

}
