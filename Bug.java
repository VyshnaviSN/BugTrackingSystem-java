public class Bug {
    private int id;
    private String title;
    private String description;
    private String priority; // Low, Medium, High
    private String status;   // Open, In Progress, Closed
    private String reporter;

    public Bug(int id, String title, String description, String priority, String status, String reporter) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.reporter = reporter;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getReporter() { return reporter; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setStatus(String status) { this.status = status; }
    public void setReporter(String reporter) { this.reporter = reporter; }

    public String toCsvLine() {
        return id + "," + escape(title) + "," + escape(description) + "," + priority + "," + status + "," + escape(reporter);
    }

    public static Bug fromCsvLine(String line) {
        String[] parts = line.split(",", 6);
        int id = Integer.parseInt(parts[0]);
        return new Bug(id, unescape(parts[1]), unescape(parts[2]), parts[3], parts[4], unescape(parts[5]));
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\n", " ").replace(",", "&#44;");
    }

    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("&#44;", ",");
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + priority + " | " + status + " | " + reporter;
    }
}