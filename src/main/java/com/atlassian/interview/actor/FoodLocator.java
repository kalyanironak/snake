package com.atlassian.interview.actor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import com.atlassian.interview.entities.Position;
import com.atlassian.interview.exceptions.IllegalLocationArgument;

public class FoodLocator {

    List<Position> positions;
    int cursorIndex ;
    private Function<Position, Boolean> boundsValidator ;


    public FoodLocator(int [][] locations, Function<Position, Boolean> boundsValidator) {

        this.positions = new ArrayList<>();
        this.cursorIndex = 0;
        this.boundsValidator = boundsValidator;

        for (int[] loc : locations) {
            Position position = new Position(loc[0],loc[1]);

            if (!boundsValidator.apply(position)) {
                throw new IllegalLocationArgument(position);
            }

            positions.add(position);
        }
    }

    public void addFoodLocation(int [] location) {

        Position position = new Position(location[0],location[1]);
        if (!boundsValidator.apply(position)) {
            throw new IllegalLocationArgument(position);
        }

        positions.add(position);
    }


    public  boolean isFoodPresent(Position position) {

        if (cursorIndex >= positions.size()) {
            return false;
        }


        return positions.get(cursorIndex).equals(position);
    }

    public void consumeFood(Position position) {

        if (!isFoodPresent(position)) {
            throw new IllegalArgumentException();
        }

        cursorIndex++;
    }

}
