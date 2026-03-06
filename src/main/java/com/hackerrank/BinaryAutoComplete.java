package com.hackerrank;

import java.util.*;

public class BinaryAutoComplete {

    public static List<Integer> autocomplete(List<String> command) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < command.size(); i++) {
            if (i == 0) {
                result.add(0);
                continue;
            }

            String current = command.get(i);
            int bestIndex = -1;
            int bestPrefixLength = 0;

            for (int j = 0; j < i; j++) {
                int prefixLen = commonPrefixLength(current, command.get(j));

                if (prefixLen > bestPrefixLength ||
                        (prefixLen == bestPrefixLength && prefixLen > 0 && j > bestIndex)) {
                    bestPrefixLength = prefixLen;
                    bestIndex = j;
                }
            }

            if (bestIndex == -1 || bestPrefixLength == 0) {
                result.add(i); // последняя команда (1-based = i)
            } else {
                result.add(bestIndex + 1); // 1-based
            }
        }

        return result;
    }

    private static int commonPrefixLength(String a, String b) {
        int count = 0;
        int minLen = Math.min(a.length(), b.length());
        for (int i = 0; i < minLen; i++) {
            if (a.charAt(i) == b.charAt(i)) count++;
            else break;
        }
        return count;
    }
}