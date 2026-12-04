package com.matthieu.aoc.resolver.year_2026;

import java.util.List;
import java.util.stream.Collectors;

import com.matthieu.aoc.exception.PrepareDataException;
import com.matthieu.aoc.model.CustomBaseNumber;

public class Resolver4p2 extends Resolver4p1 {

    private String barcode;

    @Override
    public void prepareData(List<String> values) throws PrepareDataException {
        this.barcode = values.stream().collect(Collectors.joining());
    }

    @Override
    public boolean solve() throws Exception {
        // rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r
        // rrovbrgogryybvro

        int i = 1;

        while(!testEverySequence(i)) {
            i++;
        }

        return true;
    }

    public boolean testEverySequence(int sequenceLength) {
        String sequenceWithUnknownNumber = this.barcode.substring(0, sequenceLength); // rro???g?g
        int unknownCount = (int) barcode.chars().filter(c -> c == '?').count(); // 4
        CustomBaseNumber unknownNumber = new CustomBaseNumber(unknownCount, new char[]{'r', 'o', 'y', 'g', 'b', 'v'});

        while(!unknownNumber.isMaxValue()) {
            if(matchEntireBarcode(barcode, buildBarcode(sequenceWithUnknownNumber, unknownNumber))) {
                return true;
            }
            
            unknownNumber.increment();
        }

        return false;
    }

    private boolean matchEntireBarcode(String b, String sequence) {
        String barcodeCopy = b;

        while(barcodeCopy.startsWith(sequence)) {
            barcodeCopy = barcodeCopy.substring(sequence.length());
        }

        return barcodeCopy.length() == 0 || sequence.startsWith(barcodeCopy);
    }
}
