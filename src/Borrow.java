public class Borrow {
    private int id;
    private Member m;

    public MyArrayList bookList = new MyArrayList();

    public Borrow(int id, Member m) {
        setId(id);
        setM(m);
    }

    public void addItem(Book book) {

        bookList.add(book);
    }

    public void removeItem(Book book) {
        for (int i = 0; i < bookList.size; i++) {
            try {
                if (bookList.get(i)!=null){
                    Book bo = (Book) bookList.get(i);
                    if (bo.getID()==book.getID()){
                        bookList.remove(i);
                        break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Book[] getItems() {
        Book[] books = new Book[bookList.size];
        for (int i =0; i <bookList.size ; i++) {
            try {
                if (bookList.get(i)!=null){
                    Book bo = (Book) bookList.get(i);
                    books[i] = bo;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        return null;
    }


    public int getId() {
        return this.id;
    }

    public Member getM() {
        return this.m;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setM(Member m) {
        this.m = m;
    }

    @Override
    public String toString() {
        return "Borrow{" +
                "id=" + id +
                ", m=" + m +
        ", bookList=" + bookList +
                '}';
    }
}
