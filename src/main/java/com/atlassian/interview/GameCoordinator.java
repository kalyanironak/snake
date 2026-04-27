package com.atlassian.interview;

import java.util.function.Function;

import com.atlassian.interview.actor.FoodLocator;
import com.atlassian.interview.actor.Snake;
import com.atlassian.interview.entities.Direction;
import com.atlassian.interview.entities.Position;
import com.atlassian.interview.exceptions.IllegalMoveError;

public class GameCoordinator {

    private Snake snake;
    private FoodLocator foodLocator;


    public GameCoordinator(int[][] foodLocations, int[][] initSnakePositions, int maxRows, int maxCols) {

        Function<Position, Boolean>
                boundsValidator =
                (p) -> (p.getRow() >= 0 && p.getRow() < maxRows) && (p.getCol() >= 0 && p.getCol() < maxCols);
        this.foodLocator = new FoodLocator(foodLocations, boundsValidator);
        this.snake = new Snake(initSnakePositions, boundsValidator);
    }


    public void addFoodLocation(int[] location) {
        foodLocator.addFoodLocation(location);
    }


    public int move(Direction direction) throws IllegalMoveError {

        Position nextPossiblePosition = snake.getHeadPosition().getNextPosition(direction);
        boolean isValidMove = snake.isValidMove(direction);
        if (!isValidMove) {
            throw new IllegalMoveError(direction);
        }

        boolean shouldGrow = foodLocator.isFoodPresent(nextPossiblePosition);
        snake.move(direction, shouldGrow);
        if (shouldGrow) {
            foodLocator.consumeFood(nextPossiblePosition);
        }

        return snake.size();
    }




}
