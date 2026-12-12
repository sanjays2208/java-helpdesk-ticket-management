import java.util.*;
import java.io.*;
import java.nio.file.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Ticket> tickets = new ArrayList<>();
    static Path file = Paths.get("tickets.tsv");
    static int nextId = 1;
    static String[] statuses = {"Open", "In Progress", "Resolved"};

    public static void main(String[] args) {
        try { load(); } catch (IOException | RuntimeException e) {
            System.out.println("Cannot load records: " + e.getMessage()); return;
        }
        while (true) {
            System.out.println("\n--- IT Helpdesk ---\n1. Create ticket\n2. View tickets\n3. Search ticket\n4. Update status\n5. Statistics\n6. Exit");
            int choice = number("Choice: ");
            switch (choice) {
                case 1: create(); break;
                case 2: view(); break;
                case 3: search(false); break;
                case 4: search(true); break;
                case 5: stats(); break;
                case 6: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
    static int number(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
    static String select(String[] options) {
        for (int i = 0; i < options.length; i++) System.out.println((i+1) + ". " + options[i]);
        while (true) {
            int n = number("Select: ");
            if (n >= 1 && n <= options.length) return options[n-1];
            System.out.println("Invalid option.");
        }
    }
    static void create() {
        String issue;
        do { System.out.print("Describe issue: "); issue = sc.nextLine().trim().replace('\t', ' '); } while (issue.isEmpty());
        System.out.println("Category:");
        String category = select(new String[]{"Hardware", "Software", "Network", "Other"});
        System.out.println("Priority:");
        String priority = select(new String[]{"Low", "Medium", "High"});
        Ticket t = new Ticket(nextId, issue, category, priority, "Open");
        tickets.add(t);
        if (save()) { System.out.println("Created ticket #" + nextId); nextId++; }
        else tickets.remove(t);
    }
    static void view() {
        if (tickets.isEmpty()) System.out.println("No tickets.");
        for (Ticket t : tickets) System.out.println(t);
    }
    static void search(boolean update) {
        int id = number("Ticket ID: ");
        for (Ticket t : tickets) {
            if (t.getId() == id) {
                System.out.println(t);
                if (update) {
                    String old = t.getStatus();
                    t.setStatus(select(statuses));
                    if (save()) System.out.println("Status updated.");
                    else t.setStatus(old);
                }
                return;
            }
        }
        System.out.println("Ticket not found.");
    }
    static void stats() {
        System.out.println("Total tickets: " + tickets.size());
        for (String status : statuses) {
            int count = 0;
            for (Ticket t : tickets) if (t.getStatus().equals(status)) count++;
            System.out.println(status + ": " + count);
        }
    }
    static void load() throws IOException {
        if (!Files.exists(file)) return;
        for (String line : Files.readAllLines(file)) {
            String[] p = line.split("\t", -1);
            if (p.length != 5) throw new IOException("Invalid record");
            int id = Integer.parseInt(p[0]);
            tickets.add(new Ticket(id, p[1], p[2], p[3], p[4]));
            nextId = Math.max(nextId, id + 1);
        }
    }
    static boolean save() {
        ArrayList<String> lines = new ArrayList<>();
        for (Ticket t : tickets) lines.add(t.toFile());
        try {
            Path temp = Paths.get("tickets.tmp");
            Files.write(temp, lines);
            Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) { System.out.println("Save failed: " + e.getMessage()); return false; }
    }
}
