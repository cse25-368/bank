
public class Organisation extends Customer {

    private String tradingName;

    public Organisation(String tradingName, String name, String id, String number, String address, String password) {
        super(name, id, number, address, password);
        this.tradingName = tradingName;
    }

    public Organisation(String id) {
        super(id);
    }

    public Organisation(String id, String password) {
        super(id, password);
    }

    public String getTradingName() {
        return tradingName;
    }

    public void setTradingName(String tradingName) {
        this.tradingName = tradingName;
    }

    @Override
    public String toString() {
        String s = "Customer Information" +
                "\n\nName: " + getName() +
                "\nTradingName: " + tradingName +
                "\nID: " + getId() +
                "\nAddress: " + getAddress() +
                "\nPhone Number: " + getNumber();

        return s;
    }

}
