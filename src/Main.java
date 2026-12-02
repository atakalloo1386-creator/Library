import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library("toplearn");
        while (true) {
            System.out.println("enter command");
            String command = input.next();
            if (command.equals("terminate")) {
                break;
            } else if (command.equals("add")) {
                String entity = input.next();
                if (entity.equals("member")) {

                    System.out.println("Enter name:");
                    String name = input.next();
                    int id = (int) (Math.random() * 10000 + 1);
                    System.out.println("Enter province name");
                    String province = input.next();
                    System.out.println("Enter townName:");
                    String townName = input.next();
                    System.out.println("Enter streetName:");
                    String streetName = input.next();
                    System.out.println("enter plaque:");
                    int plaque = input.nextInt();
                    Address address = new Address(province, townName, streetName, plaque);
                    Member member = new Member(name, id, address);
                    library.addMember(member);

                    System.out.println("member add successfully.your id is " + id);

                } else if (entity.equals("book")) {
                    System.out.println("Enter name");
                    String name = input.next();
                    int id = (int) (Math.random() * 10000 + 1);
                    System.out.println("Enter number of writers:");
                    int n = input.nextInt();
                    Writer[] writers = new Writer[n];
                    for (int i = 0; i < n; i++) {
                        System.out.println("firstName:");
                        String firstName = input.next();
                        System.out.println("lastName:");
                        String lastName = input.next();
                        writers[i] = new Writer(firstName, lastName);
                    }
                    System.out.println("Enter year:");
                    int year = input.nextInt();
                    Book book = new Book(name, id, writers, year);
                    book.isIs_borrow(false);
                    library.addBook(book);
                    System.out.println("book add successfully");

                }


            } else if (command.equals("borrow")) { //قرض بده
                System.out.println("Enter member id: ");
                System.out.println("Enter borrow id: ");
                int b_id = input.nextInt();

                Borrow[] borrows = library.getBorrows();
                for (Borrow b : borrows) {
                    if (b != null) {
                        if (b.getId() == b_id) {
                            System.out.println(b.toString());
                            Book[] n = b.getItems();
                            for (int i = 0; i < n.length; i++) {
                                if (n[i] != null) {
                                    System.out.println(n[i].toString());
                                }
                            }
                            break;
                        }
                    }
                }

                System.out.println("Enter member id:");
                int mem_id = input.nextInt();
                Member member = get_member(library.getMembers(), mem_id);
                if (member != null) {
                    int id = (int) (Math.random() * 10000 + 1);

                    Borrow borrow = new Borrow(id, member);
                    library.borrows.add(borrow);
                    System.out.println("your  borrow id is" + id);

                } else {
                    System.out.println("member not found");
                }

            } else if (command.equals("item")) { // قرض بگیره
                System.out.println("Enter borrow id:");
                int b_id = input.nextInt();
                Book[] books = library.getExistBooks();
                for (Book b : books) {
                    if (b != null)
                        System.out.println(b.toString());
                }
                System.out.println("Enter book id:");
                int book_id = input.nextInt();
                if (book_is_exist(book_id, books)) {
                    Borrow[] borrows = library.getBorrows();
                    for (Borrow b : borrows) {
                        if (b != null) {
                            if (b.getId() == b_id) {
                                b.addItem(book_info(book_id, books));
                                System.out.println("book borrowed");

                                /////////////////////////////
                                for (int i = 0; i < library.books.size; i++) {
                                    try {
                                        if (library.books.get(i) != null) {
                                            Book bo = (Book) library.books.get(i);
                                            if (bo.getID() == book_id) {
                                                library.books.remove(i);
                                                break;
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    /////////////////////////////
                                    for (int j = 0; j < library.books.size; j++) {
                                        try {
                                            if (library.books.get(i) != null) {
                                                Book bo = (Book) library.books.get(i);
                                                if (bo.getID() == book_id) {
                                                    library.books.remove(i);
                                                    bo.setIs_borrow(true);
                                                    break;
                                                }
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    ////////////////////////////

                                    library.borrows.add(book_info(book_id, books));

                                    ////////////////////////////
                                }

                            }
                        } else {
                            System.out.println("book not found");
                        }

                    }

                }
            } else if (command.equals("report")) {
                String entity = input.next();
                if (entity.equals("customers")) {

                    Member[] members = library.getMembers();
                    for (Member m : members) {
                        if (m != null)
                            System.out.println(m.toString());
                    }

                } else if (entity.equals("book")) {

                    System.out.println("1.all books");
                    System.out.println("2.exist books");
                    System.out.println("3.borrow books");
                    int n = input.nextInt();

                    Book[] books = library.getExistBooks();

                    switch (n) {
                        case 1: {
                            Book[] books1 = library.getAllBooks();
                            for (Book b : books1) {
                                if (books != null)
                                    System.out.println(books.toString());
                            }
                            break;
                        }
                        case 2: {
                            Book[] books1 = library.getExistBooks();
                            for (Book b : books1) {
                                if (books != null)
                                    System.out.println(books.toString());
                            }
                            break;
                        }
                        case 3: {
                            Book[] books1 = library.getBorrowedBooks();
                            for (Book b : books1) {
                                if (books != null)
                                    System.out.println(books.toString());
                                break;
                            }

                        }
                    }


                } else if (entity.equals("borrow")) {

                    System.out.println("Enter borrow id: ");
                    int b_id = input.nextInt();

                    Borrow[] borrows = library.getBorrows();
                    for (Borrow b : borrows) {
                        if (b != null) {
                            if (b.getId() == b_id) {
                                System.out.println(b.toString());
                                Book[] n = b.getItems();
                                for (int i = 0; i < n.length; i++) {
                                    if (n[i] != null) {
                                        System.out.println(n[i].toString());
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
            } else if (command.equals("remove")) { //پس دادن کتاب قرض داده شده
                int id_resques = input.nextInt();
                int id_book = input.nextInt();

                Borrow[] borrows = library.getBorrows();
                for (Borrow b : borrows) {
                    if (b != null) {
                        if (b.getId() == id_resques) {
                            System.out.println(b.toString());
                            Book[] n = b.getItems();
                            for (int i = 0; i < n.length; i++) {
                                if (n[i] != null) {
                                    if (n[i].getID() == id_book) {
                                        b.removeItem(n[i]);
                                        System.out.println("book remove");

                                        for (int j = 0; j < library.borrows.size; j++) {
                                            try {
                                                if (library.borrows.get(i) != null) {
                                                    Book bo = (Book) library.borrows.get(i);
                                                    if (bo.getID() == id_book) {
                                                        library.borrows.remove(j);
                                                        bo.setIs_borrow(false);
                                                        break;
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        library.borrows.add(n[i]);
                                        break;
                                    }
//
                                }
                            }
                            break;
                        }


                    }
                }


            } else {
                System.out.println("invalid command");
            }

        }


    }

    private static Book book_info(int book_id, Book[] books) {
        for (Book b : books) {
            if (b != null) {
                if (b.getID() == book_id) {
                    return b;
                }
            }
        }
        return null;
    }

    private static Member get_member(Member[] members, int mem_id) {
        for (Member m : members) {
            if (m != null) {
                if (m.getID() == mem_id) {
                    return m;
                }
            }
        }
        return null;
    }

    private static boolean book_is_exist(int book_id, Book[] books) {
        for (Book b : books) {
            if (b != null) {
                if (b.getID() == book_id) {
                    return true;
                }
            }
        }
        return false;
    }
}


