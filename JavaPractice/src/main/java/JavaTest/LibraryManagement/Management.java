package JavaTest.LibraryManagement;

import java.util.ArrayList;
import java.util.List;

class LimitExceededException extends Exception {
    LimitExceededException(String msg) {
        super(msg);
    }
}
abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available = true;
    void setId(int id) {
        this.id = id;
    }
    void setTitle(String title) {
        this.title = title;
    }
    int getId() {
        return id;
    }

    String getTitle() {
        return title;
    }

    boolean getAvailability() {
        return available;
    }

    abstract int getLoanDays();

    abstract double calculateFine();

    double fine;
    int loanDays;

    LibraryItem(double fine, int loanDays) {
        this.fine = fine;
        this.loanDays = loanDays;
    }

    void checkIn() {
        if (available == true) throw new IllegalStateException("this item was already checkedin");
        available = true;
    }

    void checkOut() {
        if (available == false) throw new IllegalStateException("This item was already checkedout");
        available = false;
    }
}

class Book extends LibraryItem {
    Book(double fine, int loanDays) {
        super(fine, loanDays);
    }

    @Override
    int getLoanDays() {
        return loanDays;
    }

    @Override
    double calculateFine() {
        return fine * loanDays;
    }
}

class Magazine extends LibraryItem {
    Magazine(double fine, int loanDays) {
        super(fine, loanDays);
    }

    @Override
    double calculateFine() {
        return fine * loanDays;
    }

    @Override
    int getLoanDays() {
        return loanDays;
    }
}

class DVD extends LibraryItem {
    DVD(double fine, int loanDays) {
        super(fine, loanDays);
    }

    @Override
    int getLoanDays() {
        return loanDays;
    }

    @Override
    double calculateFine() {
        return fine * loanDays;
    }
}

class Member {
    List<LibraryItem> items = new ArrayList<>();
    void borrowItem(LibraryItem item) throws LimitExceededException {
        if(items.size() >= 3) throw new LimitExceededException("you limit exceeded kindly return some items to borrow this one!");
        items.add(item);
        item.checkOut();
    }
    double returnItem(LibraryItem item, int daysLate) {
        items.remove(items.indexOf(item));
        item.checkIn();
        return item.calculateFine() * daysLate;
    }
}

public class Management {
    static void main() throws LimitExceededException {
        Book book = new Book(2, 14);
        book.setId(1);
        book.setTitle("The Alchemist");
        Magazine magazine = new Magazine(1, 7);
        magazine.setId(2);
        magazine.setTitle("forbes");
        DVD dvd = new DVD(5, 3);
        dvd.setId(3);
        dvd.setTitle("Natiional Geography");
        List<LibraryItem> items = new ArrayList<>();
        items.add(book);
        items.add(magazine);
        items.add(dvd);
        for(LibraryItem i: items) {
            System.out.println(i.getTitle());
        }
        Member member = new Member();
        member.borrowItem(book);
        member.borrowItem(book);
        member.borrowItem(book);
    }
}
