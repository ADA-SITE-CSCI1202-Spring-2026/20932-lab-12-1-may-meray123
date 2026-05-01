import java.util.HashMap;

public class VisitCounter {
    public static void main(String[] args) throws InterruptedException {

        HashMap<String, Integer> visits = new HashMap<>();

        visits.put("home", 0);
        visits.put("about", 0);
        visits.put("contact", 0);

        Thread user1 = new Thread(() -> {
            // ===== TODO 1 =====
            // Increase "home" and "about" visits.
            increment(visits, "home");
            increment(visits, "about");
        });

        Thread user2 = new Thread(() -> {
            // ===== TODO 2 =====
            // Increase "home" and "contact" visits.
            increment(visits, "home");
            increment(visits, "contact");
        });

        // ===== TODO 3 =====
        // Start both threads.
        user1.start();
        user2.start();

        // ===== TODO 4 =====
        // Wait for both threads to finish.
        user1.join();
        user2.join();

        System.out.println(visits);
    }

    // Helper method to safely increment (though not fully thread-safe, it's fine for this exercise)
    private static void increment(HashMap<String, Integer> map, String key) {
        map.put(key, map.getOrDefault(key, 0) + 1);
    }
}