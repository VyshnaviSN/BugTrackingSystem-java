import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class BugService {
    private final String FILE_NAME = "bugs.csv";
    private final List<Bug> bugs = new ArrayList<>();

    public BugService() {
        loadBugs();
    }

    private void loadBugs() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                bugs.add(Bug.fromCsvLine(line));
            }
        } catch (IOException e) {
            System.out.println("No previous data found. Starting fresh.");
        }
    }

    private void saveBugs() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Bug b : bugs) {
                bw.write(b.toCsvLine());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving bugs: " + e.getMessage());
        }
    }

    private int nextId() {
        return bugs.stream().mapToInt(Bug::getId).max().orElse(100) + 1;
    }

    public Bug addBug(String title, String desc, String priority, String reporter) {
        int id = nextId();
        Bug b = new Bug(id, title, desc, priority, "Open", reporter);
        bugs.add(b);
        saveBugs();
        return b;
    }

    public List<Bug> listBugs() {
        return new ArrayList<>(bugs);
    }

    public Optional<Bug> getById(int id) {
        return bugs.stream().filter(b -> b.getId() == id).findFirst();
    }

    public List<Bug> filterByStatus(String status) {
        return bugs.stream().filter(b -> b.getStatus().equalsIgnoreCase(status)).collect(Collectors.toList());
    }

    public List<Bug> filterByPriority(String priority) {
        return bugs.stream().filter(b -> b.getPriority().equalsIgnoreCase(priority)).collect(Collectors.toList());
    }

    public boolean updateBug(int id, String title, String desc, String priority, String status, String reporter) {
        Optional<Bug> opt = getById(id);
        if (opt.isPresent()) {
            Bug b = opt.get();
            if (title != null && !title.isEmpty()) b.setTitle(title);
            if (desc != null && !desc.isEmpty()) b.setDescription(desc);
            if (priority != null && !priority.isEmpty()) b.setPriority(priority);
            if (status != null && !status.isEmpty()) b.setStatus(status);
            if (reporter != null && !reporter.isEmpty()) b.setReporter(reporter);
            saveBugs();
            return true;
        }
        return false;
    }

    public boolean deleteBug(int id) {
        boolean removed = bugs.removeIf(b -> b.getId() == id);
        if (removed) saveBugs();
        return removed;
    }

    public List<Bug> searchByTitle(String keyword) {
        String k = keyword.toLowerCase();
        return bugs.stream().filter(b -> b.getTitle().toLowerCase().contains(k) || b.getDescription().toLowerCase().contains(k)).collect(Collectors.toList());
    }
}