package com.atlassian.interview;

import com.atlassian.interview.entities.Direction;
import com.atlassian.interview.exceptions.IllegalMoveError;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GameCoordinatorTest {


    @Test
    public void executeTestCase1() {

        GameCoordinator coordinator = new GameCoordinator(new int[][]{{1, 2}, {0, 1}}, new int[][]{{0, 0}}, 2, 3);
        assertEquals(coordinator.move(Direction.RIGHT), 1);
        assertEquals(coordinator.move(Direction.DOWN), 1);
        assertEquals(coordinator.move(Direction.RIGHT), 2);
        assertEquals(coordinator.move(Direction.UP), 2);
        assertEquals(coordinator.move(Direction.LEFT), 3);
        assertThrows(IllegalMoveError.class, () -> coordinator.move(Direction.UP));
    }

    @Test
    public void executeTestCase2() {

        GameCoordinator coordinator = new GameCoordinator(new int[][]{}, new int[][]{{0, 0}}, 2, 2);
        assertEquals(coordinator.move(Direction.RIGHT), 1);
        assertThrows(IllegalMoveError.class, () -> coordinator.move(Direction.RIGHT));
    }

    @Test
    public void executeTestCase3() {

        GameCoordinator coordinator = new GameCoordinator(new int[][]{{0, 1}, {0, 2}}, new int[][]{{0, 0}}, 1, 3);
        assertEquals(coordinator.move(Direction.RIGHT), 2);
        assertEquals(coordinator.move(Direction.RIGHT), 3);
        assertThrows(IllegalMoveError.class, () -> coordinator.move(Direction.LEFT));
    }

}