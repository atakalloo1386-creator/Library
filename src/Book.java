import java.util.Arrays;

public class Book {

    private String name;
    private int ID;
    private Writer[] writers;
    private int year;
    public boolean is_borrow = false;


    public Book(String name, int ID, Writer[] writers, int year) {
        setName(name);
        setID(ID);
        setWriters(writers);
        setYear(year);
    }

    public boolean isIs_borrow(boolean b) {
        return is_borrow;
    }

    public void setIs_borrow(boolean is_borrow) {
        this.is_borrow = is_borrow;
    }

    public String getName() {
        return this.name;
    }

    public int getID() {
        return this.ID;
    }

    public int getYear() {
        return this.year;
    }

    public Writer[] getWriters() {
        return writers;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setID(int id) {
        this.ID = id;
    }

    public void setWriters(Writer[] writers) {
        this.writers = writers;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                ", ID=" + ID +
                ", writers=" + Arrays.toString(writers) +
                ", year=" + year +
                ", is_borrow=" + is_borrow +
                '}';
    }
}

