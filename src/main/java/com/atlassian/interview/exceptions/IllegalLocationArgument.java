package com.atlassian.interview.exceptions;

import com.atlassian.interview.entities.Position;

public class IllegalLocationArgument extends IllegalArgumentException {

    public IllegalLocationArgument(Position position) {
        super("location out of bounds: "+ position);
    }
}
