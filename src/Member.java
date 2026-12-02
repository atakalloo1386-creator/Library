public class Member {

    private String name;
    private int ID;
    private Address address;

    public Member(String name, int ID, Address address) {
        setName(name);
        setAddress(address);
        setID(ID);
    }

    public Member(String name, int ID) {
        setName(name);
        setID(ID);
    }

    public int getNumBorrows() {
        return 0;
    }

    public void addBorrow(Borrow borrow) {

    }

    public Borrow[] getTotalBorrows() {
        return null;
    }

    public Member getMember(int id) {
        return null;
    }

    @Override
    public String toString() {
        return "Member{" +
                "name='" + name + '\'' +
                ", ID=" + ID +
                ", address=" + address +
                '}';
    }

    public String getName() {
        return this.name;
    }

    public int getID() {
        return this.ID;
    }

    public Address getAddress() {
        return this.address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setID(int id) {
        this.ID = id;
    }

    public void setAddress(Address address) {
        this.address = address;
    }


}
