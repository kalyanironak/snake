package com.atlassian.interview.exceptions;

import com.atlassian.interview.entities.Direction;

public class IllegalMoveError extends RuntimeException {

    public IllegalMoveError(Direction direction) {
        super("illegal move: "+ direction.name());
    }
}
