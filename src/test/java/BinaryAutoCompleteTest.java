package com.hackerrank;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BinaryAutoCompleteTest {

    @ParameterizedTest(name = "{0}")
    @MethodSource("testCases")
    void testAutocomplete(String name, List<String> input, List<Integer> expected) {
        assertEquals(expected, BinaryAutoComplete.autocomplete(input), name);
    }

    static Stream<Arguments> testCases() {
        return Stream.of(
            Arguments.of(
                "Example from problem",
                List.of("000", "1110", "01", "001", "110", "11"),
                List.of(0, 1, 1, 1, 2, 5)
            ),
            Arguments.of(
                "Single command",
                List.of("101"),
                List.of(0)
            ),
            Arguments.of(
                "No common prefixes",
                List.of("000", "111", "010"),
                List.of(0, 1, 2)
            ),
            Arguments.of(
                "All same commands",
                List.of("11", "11", "11"),
                List.of(0, 1, 2)
            ),
            Arguments.of(
                "Growing prefix",
                List.of("1", "10", "101", "1010"),
                List.of(0, 1, 2, 3)
            ),
            Arguments.of(
                "Tie goes to most recent",
                List.of("01", "01", "0"),
                List.of(0, 1, 2)
            ),
            Arguments.of(
                "Two commands no prefix",
                List.of("0", "1"),
                List.of(0, 1)
            ),
            Arguments.of(
                "Long shared prefix",
                List.of("11110", "11111", "1111"),
                List.of(0, 1, 2)
            )
        );
    }

    @Test
    void testSingleCharCommands() {
        assertEquals(List.of(0, 1), Solution.autocomplete(List.of("0", "0")));
    }

    @Test
    void testEmptyList() {
        assertEquals(List.of(), Solution.autocomplete(List.of()));
    }
}