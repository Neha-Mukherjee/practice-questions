import java.util.HashMap;
import java.util.Map;

public class BusiestResponder {

    record ActivityRecord(String name, int minutes) {}

    public static String findWinner(ActivityRecord[] records) {

        HashMap<String, Long> map = new HashMap<>();

        // add minutes for each person
        //using record because there's two types of input
        for (int i = 0; i < records.length; i++) {

            String name = records[i].name();
            int minutes = records[i].minutes();

            map.put(name, map.getOrDefault(name, 0L) + minutes);
        }
        //winner is the one with greater value or alphabetically winner
        String winner = "";
        long maxMinutes = -1;

        // Find the winner
        for (Map.Entry<String, Long> entry : map.entrySet()) {

            String name = entry.getKey();
            long total = entry.getValue();

            if (total > maxMinutes) {
                maxMinutes = total;
                winner = name;
            } else if (total == maxMinutes) {
                if (name.compareTo(winner) < 0) {
                    winner = name;
                }
            }
        }

        return winner;
    }

    public static void main(String[] args) {

        ActivityRecord[] records = {
                new ActivityRecord("Mira", 30),
                new ActivityRecord("Dev", 40),
                new ActivityRecord("Mira", 15),
                new ActivityRecord("Dev", 5)
        };

        System.out.println(findWinner(records));
    }
}

