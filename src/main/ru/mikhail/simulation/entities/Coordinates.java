package ru.mikhail.simulation.entities;

public record Coordinates(int row, int column) {

    public Coordinates {
        if ((row < 0) || (column < 0))
            throw new IllegalArgumentException(
                    "Negative row/column values are not allowed");
    }
}
