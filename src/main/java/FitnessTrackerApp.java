import java.util.ArrayList;
import java.util.List;

public class FitnessTrackerApp {
    public static void main(String[] args) {

        List<Training> week = new ArrayList<>(List.of(
                new Run(115, 60, 100, 10),
                new Run(105, 20, 100, 5),
                new Crossfit(140, 50, 100, 100),
                new Boxing(150, 120, 100)));

        for (Training training : week) {
            System.out.println(training.print());
        }
    }
}
