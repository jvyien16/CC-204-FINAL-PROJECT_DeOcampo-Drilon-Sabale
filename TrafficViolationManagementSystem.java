import java.util.*;

class ViolationRecord {

    String violatorName;
    double penaltyAmount;
    String violationDate;
    int offenseCount;
    String caseStatus;

    public ViolationRecord(String violatorName,
                           double penaltyAmount,
                           String violationDate,
                           int offenseCount,
                           String caseStatus) {

        this.violatorName = violatorName;
        this.penaltyAmount = penaltyAmount;
        this.violationDate = violationDate;
        this.offenseCount = offenseCount;
        this.caseStatus = caseStatus;
    }

    public void display() {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.printf("║ Name      : %-30s║%n", violatorName);
        System.out.printf("║ Penalty   : PHP %-26.2f║%n", penaltyAmount);
        System.out.printf("║ Date      : %-30s║%n", violationDate);
        System.out.printf("║ Offenses  : %-30d║%n", offenseCount);
        System.out.printf("║ Status    : %-30s║%n", caseStatus);
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}

public class TrafficViolationManagementSystem {

    static ArrayList<ViolationRecord> records = new ArrayList<>();

    public static void main(String[] args) {

        loadSampleData();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║      TRAFFIC VIOLATION MANAGEMENT SYSTEM    ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║ [1]  Display Records                        ║");
            System.out.println("║ [2]  Add Record                             ║");
            System.out.println("║ [3]  Search Violator                        ║");
            System.out.println("║ [4]  Update Case Status                     ║");
            System.out.println("║ [5]  Delete Record                          ║");
            System.out.println("║ [6]  Sort by Penalty (Merge Sort)           ║");
            System.out.println("║ [7]  Sort by Date (Quick Sort)              ║");
            System.out.println("║ [8]  Sort by Offense Count (Heap Sort)      ║");
            System.out.println("║ [9]  Frequent Violators                     ║");
            System.out.println("║ [10] Pending Cases                          ║");
            System.out.println("║ [11] Dashboard                              ║");
            System.out.println("║ [12] Exit                                   ║");
            System.out.println("╚══════════════════════════════════════════════╝");

            System.out.print("Enter Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input!");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayRecords();
                    break;

                case 2:
                    addRecord(sc);
                    break;

                case 3:
                    searchViolator(sc);
                    break;

                case 4:
                    updateStatus(sc);
                    break;

                case 5:
                    deleteRecord(sc);
                    break;

                case 6:
                    sortByPenalty();
                    displayRecords();
                    break;

                case 7:
                    sortByDate();
                    displayRecords();
                    break;

                case 8:
                    sortByOffenseCount();
                    displayRecords();
                    break;

                case 9:
                    frequentViolators();
                    break;

                case 10:
                    pendingCases();
                    break;

                case 11:
                    dashboard();
                    break;

                case 12:
                    System.out.println("\nProgram Ended.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    static void loadSampleData() {

        records.add(new ViolationRecord(
                "Juan Dela Cruz",
                1500,
                "2024-06-01",
                3,
                "Pending"));

        records.add(new ViolationRecord(
                "Maria Santos",
                500,
                "2024-07-15",
                1,
                "Resolved"));

        records.add(new ViolationRecord(
                "Pedro Reyes",
                2500,
                "2024-05-10",
                5,
                "Pending"));

        records.add(new ViolationRecord(
                "Ana Cruz",
                1000,
                "2024-08-01",
                2,
                "Pending"));

        records.add(new ViolationRecord(
                "Angelo Garcia",
                2000,
                "2024-10-12",
                7,
                "Resolved"));
    }

    static void addRecord(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Penalty Amount: ");
        double penalty = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Offense Count: ");
        int offense = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Status (Pending/Resolved): ");
        String status = sc.nextLine();

        records.add(new ViolationRecord(
                name,
                penalty,
                date,
                offense,
                status));

        System.out.println("Record Added Successfully.");
    }

    static void searchViolator(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Violator Name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (ViolationRecord record : records) {

            if (record.violatorName.equalsIgnoreCase(name)) {
                record.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Record Not Found.");
        }
    }

    static void updateStatus(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Violator Name: ");
        String name = sc.nextLine();

        for (ViolationRecord record : records) {

            if (record.violatorName.equalsIgnoreCase(name)) {

                System.out.print("Enter New Status: ");
                record.caseStatus = sc.nextLine();

                System.out.println("Status Updated.");
                return;
            }
        }

        System.out.println("Record Not Found.");
    }

    static void deleteRecord(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Name To Delete: ");
        String name = sc.nextLine();

        Iterator<ViolationRecord> iterator =
                records.iterator();

        while (iterator.hasNext()) {

            ViolationRecord record = iterator.next();

            if (record.violatorName.equalsIgnoreCase(name)) {

                iterator.remove();
                System.out.println("Record Deleted.");
                return;
            }
        }

        System.out.println("Record Not Found.");
    }

    static void displayRecords() {

        System.out.println("\n========= ALL RECORDS =========");

        if (records.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for (ViolationRecord record : records) {
            record.display();
        }

        System.out.println("Total Records: " + records.size());
    }

    static void frequentViolators() {

        System.out.println("\n====== FREQUENT VIOLATORS ======");

        boolean found = false;

        for (ViolationRecord record : records) {

            if (record.offenseCount >= 3) {
                record.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No frequent violators found.");
        }
    }

    static void pendingCases() {

        System.out.println("\n======== PENDING CASES ========");

        boolean found = false;

        for (ViolationRecord record : records) {

            if (record.caseStatus.equalsIgnoreCase("Pending")) {
                record.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending cases found.");
        }
    }

    static void dashboard() {

        int totalRecords = records.size();
        int pending = 0;
        int resolved = 0;
        int frequent = 0;
        double totalPenalty = 0;

        for (ViolationRecord record : records) {

            totalPenalty += record.penaltyAmount;

            if (record.caseStatus.equalsIgnoreCase("Pending"))
                pending++;

            if (record.caseStatus.equalsIgnoreCase("Resolved"))
                resolved++;

            if (record.offenseCount >= 3)
                frequent++;
        }

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║             DASHBOARD              ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.printf("║ Total Records      : %-12d║%n", totalRecords);
        System.out.printf("║ Pending Cases      : %-12d║%n", pending);
        System.out.printf("║ Resolved Cases     : %-12d║%n", resolved);
        System.out.printf("║ Frequent Violators : %-12d║%n", frequent);
        System.out.printf("║ Total Penalties    : PHP %-8.2f║%n", totalPenalty);
        System.out.println("╚════════════════════════════════════╝");
    }

    // MERGE SORT

    static void sortByPenalty() {

        ViolationRecord[] arr =
                records.toArray(new ViolationRecord[0]);

        mergeSort(arr, 0, arr.length - 1);

        records.clear();
        records.addAll(Arrays.asList(arr));

        System.out.println("Sorted using Merge Sort.");
    }

    static void mergeSort(ViolationRecord[] arr,
                          int left,
                          int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    static void merge(ViolationRecord[] arr,
                      int left,
                      int mid,
                      int right) {

        ViolationRecord[] temp =
                new ViolationRecord[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (arr[i].penaltyAmount <=
                    arr[j].penaltyAmount)

                temp[k++] = arr[i++];
            else
                temp[k++] = arr[j++];
        }

        while (i <= mid)
            temp[k++] = arr[i++];

        while (j <= right)
            temp[k++] = arr[j++];

        for (i = left, k = 0;
             i <= right;
             i++, k++)
            arr[i] = temp[k];
    }

    // QUICK SORT

    static void sortByDate() {

        ViolationRecord[] arr =
                records.toArray(new ViolationRecord[0]);

        quickSort(arr, 0, arr.length - 1);

        records.clear();
        records.addAll(Arrays.asList(arr));

        System.out.println("Sorted using Quick Sort.");
    }

    static void quickSort(ViolationRecord[] arr,
                          int low,
                          int high) {

        if (low < high) {

            int pi =
                    partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(ViolationRecord[] arr,
                         int low,
                         int high) {

        String pivot =
                arr[high].violationDate;

        int i = low - 1;

        for (int j = low;
             j < high;
             j++) {

            if (arr[j].violationDate
                    .compareTo(pivot) <= 0) {

                i++;

                ViolationRecord temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        ViolationRecord temp =
                arr[i + 1];

        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // HEAP SORT

    static void sortByOffenseCount() {

        ViolationRecord[] arr =
                records.toArray(new ViolationRecord[0]);

        heapSort(arr);

        records.clear();
        records.addAll(Arrays.asList(arr));

        Collections.reverse(records);

        System.out.println("Sorted using Heap Sort.");
    }

    static void heapSort(ViolationRecord[] arr) {

        int n = arr.length;

        for (int i = n / 2 - 1;
             i >= 0;
             i--) {

            heapify(arr, n, i);
        }

        for (int i = n - 1;
             i > 0;
             i--) {

            ViolationRecord temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    static void heapify(ViolationRecord[] arr,
                        int n,
                        int root) {

        int largest = root;

        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < n &&
                arr[left].offenseCount >
                        arr[largest].offenseCount)

            largest = left;

        if (right < n &&
                arr[right].offenseCount >
                        arr[largest].offenseCount)

            largest = right;

        if (largest != root) {

            ViolationRecord temp =
                    arr[root];

            arr[root] = arr[largest];
            arr[largest] = temp;

            heapify(arr,
                    n,
                    largest);
        }
    }
}