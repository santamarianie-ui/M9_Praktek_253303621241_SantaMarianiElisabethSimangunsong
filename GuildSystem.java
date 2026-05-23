import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // Set (Pencegah KTP Dobel)
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Data dobel

        // =========================
        // List (History Log)
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // =========================
        // Map (Database Cepat)
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // =========================
        // Output
        // =========================

        // Print ukuran Set
        System.out.println("Jumlah Registered ID: " + registeredID.size());

        // Looping isi loginHistory
        System.out.println("\nLogin History:");
        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Ambil Job dari ID A02
        System.out.println("\nJob A02: " + memberJob.get("A02"));
    }
}