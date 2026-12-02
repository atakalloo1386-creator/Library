public class Library {

    private String name;

    MyArrayList borrows = new MyArrayList();
     static MyArrayList members = new MyArrayList();
      MyArrayList books = new MyArrayList();

    public Library(String name) {
        setName(name);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Member[] getMembers() {
        Member[] mem = new Member[members.data.length];
        for (int i = 0; i < members.data.length; i++) {
            try {
                if (members.get(i) != null)
                    mem[i] = (Member) members.get(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return mem;
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public Book[] getExistBooks() {
        Book[] book = new Book[books.data.length];
        for (int i = 0; i < books.data.length; i++) {
            try {
                if (books.get(i) != null) {
                    Book b = (Book) books.get(i);

                    if (!b.is_borrow) {
                        book[i] = (Book) books.get(i);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return book;
    }

    public Book[] getBorrowedBooks() {
        Book[] book = new Book[books.data.length];
        for (int i = 0; i < books.data.length; i++) {
            try {
                if (books.get(i) != null) {
                    Book b = (Book) books.get(i);

                    if (b.is_borrow) {
                        book[i] = (Book) books.get(i);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return book;
    }

    public Book[] getAllBooks() {
        Book[] book = new Book[books.data.length+borrows.data.length];
        for (int i = 0; i < books.data.length; i++) {
            try {
                if (books.get(i) != null){
                    book[i] = (Book) books.get(i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return book;
    }

    public Borrow[] getBorrows() {
        Borrow[] bor = new Borrow[borrows.data.length];
        int index_bor = 0;
        for (int i = 0; i < borrows.data.length; i++) {
            try {
                if (borrows.get(i) !=null){
                    bor[index_bor] = (Borrow) borrows.get(i);
                    index_bor++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return bor;
    }

    public Borrow getBorrow(int id) {
        return null;
    }


    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                '}';
    }
}
