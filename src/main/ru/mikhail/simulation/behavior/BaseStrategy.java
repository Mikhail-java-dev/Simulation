package ru.mikhail.simulation.behavior;

import ru.mikhail.simulation.pathfinding.PathFinder;
import ru.mikhail.simulation.entities.*;
import ru.mikhail.simulation.map.WorldMap;

import java.util.*;

public abstract class BaseStrategy implements BehaviorStrategy {

    protected final Set<Class<? extends Entity>> foodTypes;
    protected final Set<Class<? extends Entity>> threatTypes;
    protected final PathFinder pathFinder;

    record FoodCandidate(Entity entity, Coordinates coordinates) {
    }

    public BaseStrategy(Set<Class<? extends Entity>> foodTypes, Set<Class<? extends Entity>> threatTypes, PathFinder pathFinder) {
        this.foodTypes = foodTypes;
        this.threatTypes = threatTypes;
        this.pathFinder = pathFinder;
    }

    @Override
    public Decision makeDecision(WorldMap worldMap, Creature creature) {

        Optional<Coordinates> currentOpt = worldMap.findCoordinatesForEntity(creature);
        if (currentOpt.isEmpty()) {
            return new Decision(ActivityType.IDLE, Collections.emptyList());
        }
        Coordinates current = currentOpt.get();
        int speed = creature.getSpeed();
        int viewDistance = creature.getViewDistance();
        List<Coordinates> visibleCells = worldMap.getVisibleCoordinates(current, viewDistance);


        //1-й приоритет - угрозы
        List<Entity> visibleThreats = scanForThreats(worldMap, visibleCells);
        if (!visibleThreats.isEmpty()) {
            List<Coordinates> escapePath =
                    avoidThreats(worldMap, current, visibleThreats, speed);
            if (!escapePath.isEmpty()) {
                int steps = Math.min(escapePath.size(), speed);
                return new Decision(ActivityType.MOVE, escapePath.subList(0, steps));
            }
        }

        //2-й приоритет - еда, которую можно сразу съесть
        Optional<FoodCandidate> bestFoodOpt = findBestNearbyFood(worldMap, current, creature);
        if (bestFoodOpt.isPresent()) {
            FoodCandidate best = bestFoodOpt.get();
            return new Decision(getInteractionType(best.entity()), List.of(best.coordinates()));
        }

        //3-й приоритет - удаленная еда
        List<Coordinates> distantFoodCoordinates = searchDistantFood(worldMap, current, visibleCells, creature);
        if (!distantFoodCoordinates.isEmpty()) {
            List<Coordinates> pathToFood = selectDistantFood(worldMap, pathFinder, current, distantFoodCoordinates, creature);
            if (pathToFood.size() > 1) {
                List<Coordinates> approachPath = pathToFood.subList(0, pathToFood.size() - 1);
                int steps = Math.min(approachPath.size(), speed);
                return new Decision(ActivityType.MOVE, approachPath.subList(0, steps));
            }
        }

        //4-й приоритет - блуждание
        List<Coordinates> wanderPath = wander(worldMap, current, speed);
        if (!wanderPath.isEmpty()) {
            return new Decision(ActivityType.MOVE, wanderPath);
        }

        //Если все ходы заблокированы
        return new Decision(ActivityType.IDLE, Collections.emptyList());
    }


    protected List<Entity> scanForThreats(WorldMap worldMap, List<Coordinates> visibleCells) {
        if (threatTypes.isEmpty()) {
            return Collections.emptyList();
        }

        List<Entity> threatsList = new ArrayList<>();
        for (Coordinates c : visibleCells) {
            Entity entity = worldMap.getEntity(c);
            if (isThreat(entity)) {
                threatsList.add(entity);
            }
        }
        return threatsList;
    }

    protected boolean isThreat(Entity entity) {
        if (entity == null) {
            return false;
        }
        for (Class<? extends Entity> threatType : threatTypes) {
            if (threatType.isInstance(entity)) {
                return true;
            }
        }
        return false;
    }

    protected boolean isFood(Entity entity, Creature creature) {
        if (entity == null) {
            return false;
        }
        for (Class<? extends Entity> foodType : foodTypes) {
            if (foodType.isInstance(entity)) {
                return true;
            }
        }
        return false;
    }

    protected Optional<FoodCandidate> findBestNearbyFood(WorldMap worldMap, Coordinates current, Creature creature) {
        List<Coordinates> neighbours = worldMap.getFourNeighbourCoordinates(current);
        if (neighbours.isEmpty()) {
            return Optional.empty();
        }
        return neighbours.stream()
                .filter(coord -> isFood(worldMap.getEntity(coord), creature))
                .map(coord -> new FoodCandidate(worldMap.getEntity(coord), coord))
                .max(getFoodComparator(creature));

    }

    protected Comparator<FoodCandidate> getFoodComparator(Creature creature) {
        return Comparator.comparingInt(cand -> getNutrition(cand.entity()));
    }

    protected int getNutrition(Entity entity) {
        if (entity instanceof Edible edible) {
            return edible.getNutritionValue();
        }
        return 0;
    }


    protected List<Coordinates> searchDistantFood(WorldMap worldMap, Coordinates current,
                                                  List<Coordinates> visibleCoordinates, Creature creature) {

        return visibleCoordinates.stream()
                .filter(c -> getDistance(current, c) > 1)
                .filter(c -> isFood(worldMap.getEntity(c), creature))
                .sorted(Comparator.comparingInt(c -> getDistance(current, c)))
                .toList();
    }

    protected List<Coordinates> selectDistantFood(WorldMap worldMap, PathFinder pathFinder, Coordinates current,
                                                  List<Coordinates> sortedFoodCoordinates, Creature creature) {
        final int MAX_FOOD_ITEMS_TO_ANALYSE = 3;
        if (sortedFoodCoordinates.isEmpty()) {
            return Collections.emptyList();
        }

        record PathCandidate(List<Coordinates> path, FoodCandidate foodCandidate) {
        }

        Comparator<FoodCandidate> foodComp = getFoodComparator(creature).reversed();

        Comparator<PathCandidate> pathComparator = Comparator.comparingInt((PathCandidate pc) -> pc.path().size()).
                thenComparing(PathCandidate::foodCandidate, foodComp);

        return sortedFoodCoordinates.stream()
                .limit(MAX_FOOD_ITEMS_TO_ANALYSE)
                .map(coord -> {
                    List<Coordinates> path = pathFinder.findShortestPath(worldMap, current, coord);
                    return new PathCandidate(path, new FoodCandidate(worldMap.getEntity(coord), coord));
                })
                .filter(pc -> !pc.path().isEmpty())
                .min(pathComparator).map(PathCandidate::path).orElse(Collections.emptyList());
    }


    private List<Coordinates> avoidThreats(WorldMap worldMap, Coordinates current,
                                           List<Entity> visibleThreats, int speed) {
        if (visibleThreats.isEmpty()) {
            return Collections.emptyList();
        }
        List<Coordinates> escapePath = new ArrayList<>();
        Coordinates tempCurrent = current;

        List<Coordinates> threatCoordinates = new ArrayList<>();
        for (Entity threat : visibleThreats) {
            Optional<Coordinates> coordinatesOpt = worldMap.findCoordinatesForEntity(threat);
            if (coordinatesOpt.isPresent()) {
                Coordinates coordinate = coordinatesOpt.get();
                threatCoordinates.add(coordinate);
            }
        }

        if (threatCoordinates.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Coordinates> visitedThisTurn = new HashSet<>();
        visitedThisTurn.add(current);

        for (int i = 0; i < speed; i++) {
            List<Coordinates> neighbourCells = worldMap.getFourNeighbourCoordinates(tempCurrent);
            Optional<Coordinates> safestCell = neighbourCells.stream()
                    .filter(c -> worldMap.isCellEmpty(c))
                    .filter(c -> !visitedThisTurn.contains(c))
                    .max(Comparator.comparingInt(c -> getSumDistance(c, threatCoordinates)));
            if (safestCell.isPresent()) {
                Coordinates nextStep = safestCell.get();
                escapePath.add(nextStep);
                visitedThisTurn.add(nextStep);
                tempCurrent = nextStep;
            } else {
                break;
            }
        }
        return escapePath;
    }

    protected List<Coordinates> wander(WorldMap worldMap, Coordinates current, int speed) {
        Set<Coordinates> visitedCells = new HashSet<>();
        visitedCells.add(current);
        List<Coordinates> pathToWander = new ArrayList<>();

        Coordinates cursor = current;

        for (int i = 0; i < speed; i++) {
            List<Coordinates> neighbourCells = worldMap.getFourNeighbourCoordinates(cursor);
            List<Coordinates> emptyNeighbours = neighbourCells.stream()
                    .filter(cell -> worldMap.isCellEmpty(cell))
                    .filter(cell -> !visitedCells.contains(cell))
                    .toList();

            if (emptyNeighbours.isEmpty()) {
                break;
            }
            List<Coordinates> mutableNeighbours = new ArrayList<>(emptyNeighbours);
            Collections.shuffle(mutableNeighbours);
            Coordinates nextCell = mutableNeighbours.get(0);

            pathToWander.add(nextCell);
            visitedCells.add(nextCell);
            cursor = nextCell;
        }
        return pathToWander;
    }

    protected ActivityType getInteractionType(Entity food) {
        if (food instanceof Creature) {
            return ActivityType.ATTACK;
        }
        return ActivityType.EAT;
    }

    private int getSumDistance(Coordinates cell, List<Coordinates> objectsCoordinates) {
        return objectsCoordinates.stream()
                .mapToInt(object -> getDistance(cell, object))
                .sum();
    }


    protected static int getDistance(Coordinates entityCoordinate, Coordinates targetCoordinate) {
        return Math.abs(entityCoordinate.row() - targetCoordinate.row())
                + Math.abs(entityCoordinate.column() - targetCoordinate.column());
    }
}


