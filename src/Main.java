import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Restaurant Table Reservation Platform ===");
            System.out.println("1. Add Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Search Reservation");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("6. Add Customer");
            System.out.println("7. View Customers");
            System.out.println("8. Search Customer");
            System.out.println("9. Update Customer");
            System.out.println("10. Delete Customer");
            System.out.println("11. Add Table");
            System.out.println("12. View Tables");
            System.out.println("13. Search Table");
            System.out.println("14. Update Table");
            System.out.println("15. Delete Table");
            System.out.println("16. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Reservation ID: ");
                    String reservationId = input.nextLine();

                    System.out.print("Customer ID: ");
                    String customerId = input.nextLine();

                    System.out.print("Table ID: ");
                    String tableId = input.nextLine();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = input.nextLine();

                    System.out.print("Time: ");
                    String time = input.nextLine();

                    Reservation reservation = new Reservation(reservationId, customerId, tableId, date, time);
                    ReservationService.addReservation(reservation);
                    break;

                case 2:
                    System.out.println("\n--- All Reservations ---");
                    ReservationService.viewReservations();
                    break;

                case 3:
                    System.out.print("Enter Reservation ID to search: ");
                    String searchReservationId = input.nextLine();
                    ReservationService.searchReservation(searchReservationId);
                    break;

                case 4:
                    System.out.print("Enter Reservation ID to update: ");
                    String updateReservationId = input.nextLine();

                    System.out.print("Enter new date (YYYY-MM-DD): ");
                    String newReservationDate = input.nextLine();

                    System.out.print("Enter new time: ");
                    String newReservationTime = input.nextLine();

                    ReservationService.updateReservation(updateReservationId, newReservationDate, newReservationTime);
                    break;

                case 5:
                    System.out.print("Enter Reservation ID to delete: ");
                    String deleteReservationId = input.nextLine();
                    ReservationService.deleteReservation(deleteReservationId);
                    break;

                case 6:
                    System.out.print("Customer ID: ");
                    String newCustomerId = input.nextLine();

                    System.out.print("Name: ");
                    String customerName = input.nextLine();

                    System.out.print("Email: ");
                    String customerEmail = input.nextLine();

                    System.out.print("Phone: ");
                    String customerPhone = input.nextLine();

                    Customer customer = new Customer(newCustomerId, customerName, customerEmail, customerPhone);
                    CustomerService.addCustomer(customer);
                    break;

                case 7:
                    System.out.println("\n--- All Customers ---");
                    CustomerService.viewCustomers();
                    break;

                case 8:
                    System.out.print("Enter Customer ID to search: ");
                    String searchCustomerId = input.nextLine();
                    CustomerService.searchCustomer(searchCustomerId);
                    break;

                case 9:
                    System.out.print("Enter Customer ID to update: ");
                    String updateCustomerId = input.nextLine();

                    System.out.print("Enter new name: ");
                    String newCustomerName = input.nextLine();

                    System.out.print("Enter new email: ");
                    String newCustomerEmail = input.nextLine();

                    System.out.print("Enter new phone: ");
                    String newCustomerPhone = input.nextLine();

                    CustomerService.updateCustomer(updateCustomerId, newCustomerName, newCustomerEmail, newCustomerPhone);
                    break;

                case 10:
                    System.out.print("Enter Customer ID to delete: ");
                    String deleteCustomerId = input.nextLine();
                    CustomerService.deleteCustomer(deleteCustomerId);
                    break;

                case 11:
                    System.out.print("Table ID: ");
                    String newTableId = input.nextLine();

                    System.out.print("Capacity: ");
                    int tableCapacity = input.nextInt();
                    input.nextLine();

                    System.out.print("Status: ");
                    String tableStatus = input.nextLine();

                    Table table = new Table(newTableId, tableCapacity, tableStatus);
                    TableService.addTable(table);
                    break;

                case 12:
                    System.out.println("\n--- All Tables ---");
                    TableService.viewTables();
                    break;

                case 13:
                    System.out.print("Enter Table ID to search: ");
                    String searchTableId = input.nextLine();
                    TableService.searchTable(searchTableId);
                    break;

                case 14:
                    System.out.print("Enter Table ID to update: ");
                    String updateTableId = input.nextLine();

                    System.out.print("Enter new capacity: ");
                    int newTableCapacity = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter new status: ");
                    String newTableStatus = input.nextLine();

                    TableService.updateTable(updateTableId, newTableCapacity, newTableStatus);
                    break;

                case 15:
                    System.out.print("Enter Table ID to delete: ");
                    String deleteTableId = input.nextLine();
                    TableService.deleteTable(deleteTableId);
                    break;

                case 16:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 16);

        input.close();
    }
}