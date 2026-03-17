public class Table {
    private String tableId;
    private int capacity;
    private String status;

    public Table(String tableId, int capacity, String status) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.status = status;
    }

    public String getTableId() {
        return tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return tableId + "," + capacity + "," + status;
    }
}