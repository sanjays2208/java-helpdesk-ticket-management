public class Ticket {
    private final int id;
    private final String issue, category, priority;
    private String status;
    public Ticket(int id, String issue, String category, String priority, String status) {
        this.id = id; this.issue = issue; this.category = category;
        this.priority = priority; this.status = status;
    }
    public int getId() { return id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String toString() {
        return id + " | " + issue + " | " + category + " | " + priority + " | " + status;
    }
    public String toFile() {
        return id + "\t" + issue + "\t" + category + "\t" + priority + "\t" + status;
    }
}
