package com.example.railsealgenerator;

import java.util.ArrayList;
import java.util.List;

final class SealGenerator {
    private static final int GATES_PER_CAR = 3;

    private SealGenerator() {
    }

    static List<RailcarSealResult> generate(String firstSealId, List<Integer> lidCounts) {
        SealSequence sequence = new SealSequence(firstSealId);
        List<RailcarSealResult> results = new ArrayList<>();
        List<String> topFirsts = new ArrayList<>();
        List<String> topLasts = new ArrayList<>();
        List<String> bottomFirsts = new ArrayList<>();
        List<String> bottomLasts = new ArrayList<>();

        for (int lidCount : lidCounts) {
            if (lidCount < 1) {
                throw new IllegalArgumentException("Each railcar needs at least 1 lid.");
            }

            String topFirst = "";
            String topLast = "";
            for (int lid = 1; lid <= lidCount; lid++) {
                String sealId = sequence.next();
                if (lid == 1) {
                    topFirst = sealId;
                }
                if (lid == lidCount) {
                    topLast = sealId;
                }
            }
            topFirsts.add(topFirst);
            topLasts.add(topLast);
        }

        for (int carIndex = 0; carIndex < lidCounts.size(); carIndex++) {
            String bottomFirst = "";
            String bottomLast = "";
            for (int gate = 1; gate <= GATES_PER_CAR; gate++) {
                String sealId = sequence.next();
                if (gate == 1) {
                    bottomFirst = sealId;
                }
                if (gate == GATES_PER_CAR) {
                    bottomLast = sealId;
                }
            }
            bottomFirsts.add(bottomFirst);
            bottomLasts.add(bottomLast);
        }

        for (int carIndex = 0; carIndex < lidCounts.size(); carIndex++) {
            results.add(new RailcarSealResult(
                    carIndex + 1,
                    lidCounts.get(carIndex),
                    topFirsts.get(carIndex),
                    topLasts.get(carIndex),
                    bottomFirsts.get(carIndex),
                    bottomLasts.get(carIndex)
            ));
        }

        return results;
    }
}
