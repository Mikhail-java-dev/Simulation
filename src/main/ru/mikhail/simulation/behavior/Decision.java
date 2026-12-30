package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.entities.Coordinates;

import java.util.List;

public record Decision(ActivityType activityType, List<Coordinates> targetCoordinates) {
}
