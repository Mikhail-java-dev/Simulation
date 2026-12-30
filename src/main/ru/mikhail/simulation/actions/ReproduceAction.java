package ru.mikhail.simulation.actions;

import ru.mikhail.simulation.entities.Coordinates;
import ru.mikhail.simulation.entities.Creature;
import ru.mikhail.simulation.entities.Entity;
import ru.mikhail.simulation.factory.EntityFactory;
import ru.mikhail.simulation.map.WorldMap;
import ru.mikhail.simulation.map.WorldMapUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import java.util.Optional;

public class ReproduceAction implements Action {
    private final EntityFactory factory;

    public ReproduceAction(EntityFactory factory) {
        this.factory = factory;
    }

    @Override
    public void execute(WorldMap worldMap) {
        List<Creature> allCreatures = WorldMapUtils.getEntitiesOfType(worldMap, Creature.class);
        List<Creature> creaturesSnapshot = new ArrayList<>(allCreatures);

        for (Creature creature : creaturesSnapshot) {
            if (!creature.isReadyToReproduce()) {
                continue;
            }

            Optional<Coordinates> creatureCoordsOpt = worldMap.findCoordinatesForEntity(creature);
            if (creatureCoordsOpt.isEmpty()) {
                continue;
            }

            Coordinates creatureCoordinates = creatureCoordsOpt.get();
            Optional<Coordinates> potentialBirthPlace = getFreeCellForReproduction(worldMap, creatureCoordinates);
            if (potentialBirthPlace.isPresent()) {
                creature.spendEnergyForReproduction();
                Entity baby = factory.createEntity(creature.getType());
                worldMap.putEntity(baby, potentialBirthPlace.get());
            }
        }
    }

    private Optional<Coordinates> getFreeCellForReproduction(WorldMap worldMap, Coordinates creatureCoordinates) {

        List<Coordinates> neighbourCells = worldMap.getFourNeighbourCoordinates(creatureCoordinates);
        List<Coordinates> freeNeighbourCells = neighbourCells.stream()
                .filter(cell -> worldMap.isCellEmpty(cell))
                .toList();
        if (freeNeighbourCells.isEmpty()) {
            return Optional.empty();
        }
        List<Coordinates> shufflable = new ArrayList<>(freeNeighbourCells);
        Collections.shuffle(shufflable);
        return Optional.of(shufflable.get(0));
    }
}


