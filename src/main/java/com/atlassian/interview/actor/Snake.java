package com.atlassian.interview.actor;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import com.atlassian.interview.entities.Direction;
import com.atlassian.interview.entities.Position;
import com.atlassian.interview.exceptions.IllegalLocationArgument;

public class Snake {

    List<Position> positionList;
    Set<Position> occupiedPositions;
    Function<Position, Boolean> boundsValidator;

    public Snake(int[][] initPositions, Function<Position, Boolean> boundsValidator) {

        positionList = new LinkedList<>();
        occupiedPositions = new HashSet<>();
        this.boundsValidator = boundsValidator;

        for (int[] pos : initPositions) {
            Position position = new Position(pos[0], pos[1]);
            if (!boundsValidator.apply(position)) {
                throw new IllegalLocationArgument(position);
            }
            positionList.add(position);
            occupiedPositions.add(position);
        }
    }


    public Position getHeadPosition() {
        return positionList.get(0);
    }


    public boolean isValidMove(Direction direction) {

        Position headPosition = getHeadPosition();
        Position newHeadPosition = headPosition.getNextPosition(direction);

        return (boundsValidator.apply(newHeadPosition) && !occupiedPositions.contains(newHeadPosition));
    }

    public void move(Direction direction, boolean grow) {

        Position headPosition = getHeadPosition();
        Position newHeadPosition = headPosition.getNextPosition(direction);

        positionList.add(0, newHeadPosition);
        occupiedPositions.add(newHeadPosition);

        if (!grow) {
            Position tailPosition = positionList.remove(positionList.size() - 1);
            occupiedPositions.remove(tailPosition);
        }
    }


    public int size() {
        return positionList.size();
    }
}
