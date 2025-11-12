package org.example;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
Main mainTest = new Main();
    @Test
    void addMe() {
        assertEquals(12, mainTest.addMe(12,0));

    }
}