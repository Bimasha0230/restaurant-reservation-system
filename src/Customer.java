public class Customer extends User {
    private String phone;

    public Customer(String id, String name, String email, String phone) {
        super(id, name, email);
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + email + "," + phone;
    }
}