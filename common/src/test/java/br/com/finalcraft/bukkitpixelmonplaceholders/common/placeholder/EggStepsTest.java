package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EggStepsTest {

    @Test
    void aFreshEggHasWalkedNothing() {
        assertEquals("0/5376", EggSteps.of(20, 20, 0, 256));
    }

    @Test
    void theCyclesAlreadyWalkedCountTowardsTheTotal() {
        assertEquals("1408/5376", EggSteps.of(20, 15, 128, 256));
    }

    @Test
    void theLastCycleEndsAtTheTotal() {
        assertEquals("5376/5376", EggSteps.of(20, -1, 0, 256));
    }
}
