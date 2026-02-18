import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author eduardoescobar
 */
public class Main {
    public static void main(String[] args) {
        String filename = "src/employees.txt";
        int m = 3;
        BTree tree = new BTree(m);

        int count = 0;

        int firstId = -1;
        int lastId = -1;

        // Read employees.txt
        // Id (line 1), Name (line 2),Salary (line 3) and repeat
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            while (true) {
                String idLine = br.readLine();
                if (idLine == null) break;

                String nameLine = br.readLine();
                String salaryLine = br.readLine();

                if (nameLine == null || salaryLine == null) {
                    System.out.println("File ended mid-record. Last partial record ignored.");
                    break;
                }

                idLine = idLine.trim();
                nameLine = nameLine.trim();
                salaryLine = salaryLine.trim();

                if (idLine.isEmpty()) continue;

                int id = Integer.parseInt(idLine);
                String name = nameLine;
                int salary = Integer.parseInt(salaryLine);

                if (firstId == -1) firstId = id;
                lastId = id;

                tree.insert(id, new Employee(id, name, salary));
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
            e.printStackTrace();
            return;
        }

        System.out.println("Loaded employees: " + count);

        // Inorder traversal (print all employees sorted by id)
        System.out.println("\n---------- INORDER TRAVERSAL (Sorted by ID) ----------");
        tree.inorder();

        // Make sure to search for items are and are not in
        //          the BTree instance
        System.out.println("\n---------- SEARCH TESTS --------");
        int[] testIds = { firstId, lastId, 999999, -10 };

        for (int id : testIds) {
            Employee found = tree.find(id);
            if (found != null) {
                System.out.println("FOUND -> ID: " + found.getId()
                        + ", Name: " + found.getName()
                        + ", Salary: " + found.getSalary());
            } else {
                System.out.println("NOT FOUND -> ID: " + id);
            }
        }
    }
}