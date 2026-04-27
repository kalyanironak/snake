package com.atlassian.interview.entities;

import lombok.Data;

@Data
public class Position {

    int row;
    int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }


    public Position getNextPosition(Direction direction) {
        return new Position(this.row + direction.getRowModifier(), this.col + direction.getColModifier());
    }
}
