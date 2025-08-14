public class Boxing extends Training {
    public Boxing(int averageHeartRate, int trainingDurationMinutes, int athleteWeightKg) {
        super(averageHeartRate, trainingDurationMinutes, athleteWeightKg);
    }

    @Override
    public String print() {
        return "Тренування з боксу! " + "Тривалість: " + getTrainingDurationMinutes() + " хв. " +
                "Кілокалорій: " + calculateCaloriesBurned();
    }
}
