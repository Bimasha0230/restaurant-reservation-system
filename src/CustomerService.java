import java.util.ArrayList;

public class CustomerService {

    private static final String FILE = "customers.txt";

    // CREATE
    public static void addCustomer(Customer customer) {
        if (customer.getId().isEmpty()) {
            System.out.println("Customer ID cannot be empty.");
            return;
        }

        ArrayList<String> customers = FileHandler.read(FILE);

        for (String record : customers) {
            String[] data = record.split(",");
            if (data[0].equals(customer.getId())) {
                System.out.println("Customer ID already exists.");
                return;
            }
        }

        FileHandler.write(FILE, customer.toString());
        System.out.println("Customer added successfully.");
    }

    // READ
    public static void viewCustomers() {
        ArrayList<String> customers = FileHandler.read(FILE);

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (String customer : customers) {
            System.out.println(customer);
        }
    }

    // SEARCH
    public static void searchCustomer(String id) {
        ArrayList<String> customers = FileHandler.read(FILE);
        boolean found = false;

        for (String customer : customers) {
            if (customer.startsWith(id + ",")) {
                System.out.println("Found: " + customer);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Customer not found.");
        }
    }

    // UPDATE
    public static void updateCustomer(String id, String newName, String newEmail, String newPhone) {
        ArrayList<String> customers = FileHandler.read(FILE);
        ArrayList<String> updatedCustomers = new ArrayList<>();
        boolean found = false;

        for (String customer : customers) {
            String[] data = customer.split(",");

            if (data[0].equals(id)) {
                data[1] = newName;
                data[2] = newEmail;
                data[3] = newPhone;
                updatedCustomers.add(String.join(",", data));
                found = true;
            } else {
                updatedCustomers.add(customer);
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedCustomers);
            System.out.println("Customer updated successfully.");
        } else {
            System.out.println("Customer not found.");
        }
    }

    // DELETE
    public static void deleteCustomer(String id) {
        ArrayList<String> customers = FileHandler.read(FILE);
        ArrayList<String> updatedCustomers = new ArrayList<>();
        boolean found = false;

        for (String customer : customers) {
            if (!customer.startsWith(id + ",")) {
                updatedCustomers.add(customer);
            } else {
                found = true;
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedCustomers);
            System.out.println("Customer deleted successfully.");
        } else {
            System.out.println("Customer not found.");
        }
    }
}