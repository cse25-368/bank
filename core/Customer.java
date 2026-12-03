
public abstract class Customer {

    private String name;
    private String id;
    private String number;
    private String address;
    private String password;

    public Customer(String name, String id, String number, String address, String password) {
        this.name = name;
        this.id = id;
        this.number = number;
        this.address = address;
        this.password = password;
    }

    public Customer(String id) {
        this.id = id;

    }

    public Customer(String id, String password) {
        this.id = id;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String toString() {

        String s = "Customer Information" + "\n\nName: " + name +
                "\nID: " + id +
                "\nNumber: " + number +
                "\nAddress: " + address;

        return s;
    }

}