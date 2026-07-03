import java.util.Random;

public class RainfallAnalysis {
    public static void main(String[] args) {
        final int DAYS = 30;
        final int MAX_MM = 60;
        int[] rainfall = new int[DAYS];
        Random rand = new Random();

        // (i) Generate 30 random daily readings between 0 and 60 mm
        for (int i = 0; i < DAYS; i++) {
            rainfall[i] = rand.nextInt(MAX_MM + 1); // 0..60 inclusive
        }

        // (ii) Compute total and average
        int total = 0;
        for (int mm : rainfall) {
            total += mm;
        }
        double average = total / (double) DAYS;

        // (iii) Count wet days > 30 mm
        int wetDays = 0;
        for (int mm : rainfall) {
            if (mm > 30) wetDays++;
        }

        // Output readings
        System.out.println("Daily rainfall readings (mm):");
        for (int i = 0; i < DAYS; i++) {
            System.out.printf("Day %2d: %2d mm%n", i + 1, rainfall[i]);
        }

        System.out.println();
        System.out.println("Total monthly rainfall: " + total + " mm");
        System.out.printf("Average daily rainfall: %.2f mm%n", average);
        System.out.println("Number of wet days (>30 mm): " + wetDays);

        // (iv) Classify the month
        String classification;
        if (total <= 300) {
            classification = "Dry";
        } else if (total < 600) { // total > 300 and < 600
            classification = "Normal";
        } else { // total >= 600
            classification = "Flood-risk";
        }
        System.out.println("Month classification: " + classification);
    }
}