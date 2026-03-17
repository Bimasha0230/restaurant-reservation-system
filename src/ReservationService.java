import java.util.ArrayList;

public class ReservationService {

    private static final String FILE = "reservations.txt";

    // CHECK TABLE AVAILABILITY
    public static boolean isTableAvailable(String tableId, String date, String time) {
        ArrayList<String> reservations = FileHandler.read(FILE);

        for (String reservation : reservations) {
            String[] data = reservation.split(",");

            if (data[2].equals(tableId) && data[3].equals(date) && data[4].equals(time)) {
                return false;
            }
        }

        return true;
    }

    // CREATE
    public static void addReservation(Reservation reservation) {
        if (reservation.getReservationId().isEmpty()) {
            System.out.println("Reservation ID cannot be empty.");
            return;
        }

        ArrayList<String> reservations = FileHandler.read(FILE);

        for (String record : reservations) {
            String[] data = record.split(",");
            if (data[0].equals(reservation.getReservationId())) {
                System.out.println("Reservation ID already exists.");
                return;
            }
        }

        if (!isTableAvailable(reservation.getTableId(), reservation.getDate(), reservation.getTime())) {
            System.out.println("Table is already reserved for that date and time.");
            return;
        }

        FileHandler.write(FILE, reservation.toString());
        System.out.println("Reservation added successfully.");
    }

    // READ
    public static void viewReservations() {
        ArrayList<String> reservations = FileHandler.read(FILE);

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (String reservation : reservations) {
            System.out.println(reservation);
        }
    }

    // SEARCH
    public static void searchReservation(String id) {
        ArrayList<String> reservations = FileHandler.read(FILE);
        boolean found = false;

        for (String reservation : reservations) {
            if (reservation.startsWith(id + ",")) {
                System.out.println("Found: " + reservation);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Reservation not found.");
        }
    }

    // UPDATE
    public static void updateReservation(String id, String newDate, String newTime) {
        ArrayList<String> reservations = FileHandler.read(FILE);
        ArrayList<String> updatedReservations = new ArrayList<>();
        boolean found = false;

        for (String reservation : reservations) {
            String[] data = reservation.split(",");

            if (data[0].equals(id)) {
                String tableId = data[2];

                for (String otherReservation : reservations) {
                    String[] otherData = otherReservation.split(",");

                    if (!otherData[0].equals(id)
                            && otherData[2].equals(tableId)
                            && otherData[3].equals(newDate)
                            && otherData[4].equals(newTime)) {
                        System.out.println("Table is already reserved for the new date and time.");
                        return;
                    }
                }

                data[3] = newDate;
                data[4] = newTime;
                updatedReservations.add(String.join(",", data));
                found = true;
            } else {
                updatedReservations.add(reservation);
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedReservations);
            System.out.println("Reservation updated successfully.");
        } else {
            System.out.println("Reservation not found.");
        }
    }

    // DELETE
    public static void deleteReservation(String id) {
        ArrayList<String> reservations = FileHandler.read(FILE);
        ArrayList<String> updatedReservations = new ArrayList<>();
        boolean found = false;

        for (String reservation : reservations) {
            if (!reservation.startsWith(id + ",")) {
                updatedReservations.add(reservation);
            } else {
                found = true;
            }
        }

        if (found) {
            FileHandler.overwrite(FILE, updatedReservations);
            System.out.println("Reservation deleted successfully.");
        } else {
            System.out.println("Reservation not found.");
        }
    }
}