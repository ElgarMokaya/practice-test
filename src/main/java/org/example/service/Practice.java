package org.example.service;

import java.util.List;

public class Practice {

    public static void main(String [] args){

        List<String > names= List.of("elgar","elijah","edgar","manuh","poly","maingi");

        List<String > processedNames =names.stream()
                .filter(name-> name.startsWith("e")
                ).map(String:: toUpperCase).
                sorted().toList();

        System.out.println(processedNames);

        List<String> teamA=List.of("Chris","Shady","Griff");

        List<List<String>> all=List.of(names,teamA);

        List<String> flatList=all.stream().flatMap(List::stream).toList();

        System.out.println(flatList);
    }
}
