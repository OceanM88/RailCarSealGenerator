package com.example.railsealgenerator;

final class RailcarSealResult {
    final int carNumber;
    final int lidCount;
    final String topFirst;
    final String topLast;
    final String bottomFirst;
    final String bottomLast;

    RailcarSealResult(
            int carNumber,
            int lidCount,
            String topFirst,
            String topLast,
            String bottomFirst,
            String bottomLast
    ) {
        this.carNumber = carNumber;
        this.lidCount = lidCount;
        this.topFirst = topFirst;
        this.topLast = topLast;
        this.bottomFirst = bottomFirst;
        this.bottomLast = bottomLast;
    }
}
