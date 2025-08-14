public class Crossfit extends Training {
    private final int averageProjectileWeight;

    public Crossfit(int averageHeartRate, int trainingDurationMinutes,
                    int athleteWeightKg, int averageProjectileWeight) {
        super(averageHeartRate, trainingDurationMinutes, athleteWeightKg);
        this.averageProjectileWeight = averageProjectileWeight;
    }

    @Override
    public String print() {
        return "Кросфіт тренування! " + "Тривалість: " + getTrainingDurationMinutes() + " хв. " +
                "Середня вага штанги: " + averageProjectileWeight + " кг. " + "Кілокалорій: " + calculateCaloriesBurned();
    }
}
