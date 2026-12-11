package br.com.finalcraft.bukkitpixelmonplaceholders.common.placeholder;

/** The {@code egg_steps} placeholder's text, the same on every Pixelmon version. */
public final class EggSteps {

    private EggSteps() {
    }

    /**
     * {@code walked/total} for an egg of a species that takes {@code speciesCycles} cycles, with {@code remainingCycles}
     * left and {@code stepsInCycle} walked in the current one. The egg counts its cycles down to -1, so it walks one
     * cycle more than its species has.
     */
    public static String of(int speciesCycles, int remainingCycles, int stepsInCycle, int stepsPerCycle) {
        int total = (speciesCycles + 1) * stepsPerCycle;
        int walked = stepsInCycle + (speciesCycles - remainingCycles) * stepsPerCycle;
        return walked + "/" + total;
    }
}
