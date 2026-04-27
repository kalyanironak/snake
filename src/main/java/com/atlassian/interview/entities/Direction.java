package com.atlassian.interview.entities;

import lombok.Getter;

@Getter
public enum Direction {

    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1);

    int rowModifier ;
    int colModifier ;

    Direction(int rowModifier, int colModifier){
        this.rowModifier = rowModifier;
        this.colModifier = colModifier;
    }

}
