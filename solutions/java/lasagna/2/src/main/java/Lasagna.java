public class Lasagna {
    private static final int EXPECTED_MINUTES_IN_OVEN = 40;
    private static final int PREPARATION_TIME_PER_LAYER = 2;

    public int expectedMinutesInOven() {
        return EXPECTED_MINUTES_IN_OVEN;
    }

    public int remainingMinutesInOven(int minutos) {
        return expectedMinutesInOven() - minutos;
    }

    public int preparationTimeInMinutes(int camadas) {
        return camadas * PREPARATION_TIME_PER_LAYER;
    }

    public int totalTimeInMinutes(int camadas, int minutos) {
        return preparationTimeInMinutes(camadas) + minutos;
    }
}
