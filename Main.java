import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BugService service = new BugService();

        while (true) {
            System.out.println("\n=== Bug Tracking System ===");
            System.out.println("1. Add Bug");
            System.out.println("2. List All Bugs");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title/Keyword");
            System.out.println("5. Filter by Status");
            System.out.println("6. Filter by Priority");
            System.out.println("7. Update Bug");
            System.out.println("8. Delete Bug");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Description: ");
                    String desc = sc.nextLine().trim();
                    System.out.print("Priority (Low/Medium/High): ");
                    String priority = sc.nextLine().trim();
                    System.out.print("Reporter: ");
                    String reporter = sc.nextLine().trim();
                    Bug b = service.addBug(title, desc, priority, reporter);
                    System.out.println("✅ Bug created: " + b);
                    break;
                case "2":
                    List<Bug> all = service.listBugs();
                    if (all.isEmpty()) System.out.println("No bugs found.");
                    else all.forEach(System.out::println);
                    break;
                case "3":
                    try {
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        service.getById(id).ifPresentOrElse(System.out::println, () -> System.out.println("Not found.")); 
                    } catch (Exception e) { System.out.println("Invalid ID."); }
                    break;
                case "4":
                    System.out.print("Enter keyword: ");
                    String kw = sc.nextLine().trim();
                    List<Bug> res = service.searchByTitle(kw);
                    if (res.isEmpty()) System.out.println("No results."); else res.forEach(System.out::println);
                    break;
                case "5":
                    System.out.print("Status (Open/In Progress/Closed): ");
                    String st = sc.nextLine().trim();
                    service.filterByStatus(st).forEach(System.out::println);
                    break;
                case "6":
                    System.out.print("Priority (Low/Medium/High): ");
                    String pr = sc.nextLine().trim();
                    service.filterByPriority(pr).forEach(System.out::println);
                    break;
                case "7":
                    try {
                        System.out.print("Enter ID to update: ");
                        int uid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New Title (leave blank to keep): ");
                        String nt = sc.nextLine().trim();
                        System.out.print("New Description (leave blank to keep): ");
                        String nd = sc.nextLine().trim();
                        System.out.print("New Priority (leave blank to keep): ");
                        String np = sc.nextLine().trim();
                        System.out.print("New Status (leave blank to keep): ");
                        String ns = sc.nextLine().trim();
                        System.out.print("New Reporter (leave blank to keep): ");
                        String nr = sc.nextLine().trim();
                        boolean ok = service.updateBug(uid, nt, nd, np, ns, nr);
                        System.out.println(ok ? "✅ Updated." : "Bug not found.");
                    } catch (Exception e) { System.out.println("Invalid input."); }
                    break;
                case "8":
                    try {
                        System.out.print("Enter ID to delete: ");
                        int did = Integer.parseInt(sc.nextLine().trim());
                        boolean del = service.deleteBug(did);
                        System.out.println(del ? "✅ Deleted." : "Bug not found.");
                    } catch (Exception e) { System.out.println("Invalid input."); }
                    break;
                case "9":
                    System.out.println("Goodbye!"); sc.close(); System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}