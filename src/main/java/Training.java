public abstract class Training {
    private final int averageHeartRate;
    private final int trainingDurationMinutes;
    private final int athleteWeightKg;

    public Training(int averageHeartRate, int trainingDurationMinutes, int athleteWeightKg) {
        this.averageHeartRate = averageHeartRate;
        this.trainingDurationMinutes = trainingDurationMinutes;
        this.athleteWeightKg = athleteWeightKg;
    }

    public int getAverageHeartRate() {
        return averageHeartRate;
    }

    public int getTrainingDurationMinutes() {
        return trainingDurationMinutes;
    }

    public int getAthleteWeightKg() {
        return athleteWeightKg;
    }

    public double calculateCaloriesBurned() {
        return 0.014 * athleteWeightKg * trainingDurationMinutes * (0.12 * averageHeartRate - 7);
    }

    public abstract String print();
}
