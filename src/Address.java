public class Address {

    private String provinceName;
    private String townName;
    private String streetName;
    private int plaque;

    public Address(String provinceName, String townName, String streetName, int plaque) {
        setProvinceName(provinceName);
        setTownName(townName);
        setStreetName(streetName);
        setPlaque(plaque);
    }


    public String getProvinceName() {
        return this.provinceName;
    }

    @Override
    public String toString() {
        return "Address{" +
                "provinceName='" + provinceName + '\'' +
                ", townName='" + townName + '\'' +
                ", streetName='" + streetName + '\'' +
                ", plaque=" + plaque +
                '}';
    }

    public String getTownName() {
        return this.townName;
    }

    public String getStreetName() {
        return this.streetName;
    }

    public int getPlaque() {
        return this.plaque;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public void setTownName(String townName) {
        this.townName = townName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public void setPlaque(int plaque) {
        this.plaque = plaque;
    }


}
