public class Reservation {
    private String reservationId;
    private String customerId;
    private String tableId;
    private String date;
    private String time;

    public Reservation(String reservationId, String customerId, String tableId, String date, String time) {
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.tableId = tableId;
        this.date = date;
        this.time = time;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getTableId() {
        return tableId;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return reservationId + "," + customerId + "," + tableId + "," + date + "," + time;
    }
}