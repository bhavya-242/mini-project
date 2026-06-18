import java.util.*;

class Leave {
    int id;
    String name;
    int days;
    String status;

    Leave(int id, String name, int days, String status) {
        this.id = id;
        this.name = name;
        this.days = days;
        this.status = status;
    }
}

public class EmployeeLeaveManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Leave> leaves = new ArrayList<>();
    static int idCounter = 1;

    // Apply Leave
    public static void applyLeave() {
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of leave days: ");
        int days = sc.nextInt();
        sc.nextLine();

        leaves.add(new Leave(idCounter++, name, days, "Pending"));
        System.out.println("✅ Leave Applied Successfully");
    }

    // View Leaves
    public static void viewLeaves() {
        if (leaves.isEmpty()) {
            System.out.println("No leave records found.");
            return;
        }

        System.out.println("\nID | Name | Days | Status");
        for (Leave l : leaves) {
            System.out.println(l.id + " | " + l.name + " | " + l.days + " | " + l.status);
        }
    }

    // Approve Leave
    public static void approveLeave() {
        viewLeaves();
        System.out.print("Enter Leave ID to approve: ");
        int id = sc.nextInt();

        for (Leave l : leaves) {
            if (l.id == id) {
                l.status = "Approved";
                System.out.println("✅ Leave Approved");
                return;
            }
        }
        System.out.println("Leave ID not found.");
    }

    // Reject Leave
    public static void rejectLeave() {
        viewLeaves();
        System.out.print("Enter Leave ID to reject: ");
        int id = sc.nextInt();

        for (Leave l : leaves) {
            if (l.id == id) {
                l.status = "Rejected";
                System.out.println("❌ Leave Rejected");
                return;
            }
        }
        System.out.println("Leave ID not found.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Employee Leave Management System ---");
            System.out.println("1. Apply Leave");
            System.out.println("2. View Leaves");
            System.out.println("3. Approve Leave");
            System.out.println("4. Reject Leave");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    applyLeave();
                    break;
                case 2:
                    viewLeaves();
                    break;
                case 3:
                    approveLeave();
                    break;
                case 4:
                    rejectLeave();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}