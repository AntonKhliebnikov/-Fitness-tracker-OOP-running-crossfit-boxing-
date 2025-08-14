public class Run extends Training {
    private final int distanceKm;

    public Run(int averageHeartRate, int trainingDurationMinutes,
               int athleteWeightKg, int distanceKm) {
        super(averageHeartRate, trainingDurationMinutes, athleteWeightKg);
        this.distanceKm = distanceKm;
    }

    @Override
    public String print() {
        return "Бігове тренування! " + "Тривалість: " + getTrainingDurationMinutes() + " хв. " +
                "Дистанція: " + distanceKm + " км. " + "Кілокалорій: " + calculateCaloriesBurned();
    }
}
