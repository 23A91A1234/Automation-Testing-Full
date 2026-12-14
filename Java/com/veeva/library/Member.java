package com.veeva.library;

import java.util.ArrayList;
import java.util.List;

abstract class LibraryIteam {
    private int id;
    private String title;
    private boolean available;

    abstract int getLoandays();
    abstract double calculateFine(int dayslate);

    public LibraryIteam() {
        this.available = true; // Fixed: defaulted to false previously, blocking checkOut()
    }

    boolean checkOut() {
        if (!available) {
            throw new IllegalStateException("Item is already checked out.");
        }
        available = false;
        return true;
    }

    boolean checkIn() {
        if (available) { // Fixed: changed from !available so checked-out items can be returned
            throw new IllegalStateException("Item is already checked in.");
        }
        available = true;
        return true;
    }
}

class Book extends LibraryIteam {
    @Override
    int getLoandays() {
        return 14;
    }

    @Override
    double calculateFine(int dayslate) {
        return 2 * dayslate;
    }
}

class Magzine extends LibraryIteam {
    @Override
    int getLoandays() {
        return 7;
    }

    @Override
    double calculateFine(int dayslate) {
        return dayslate;
    }
}

class DVD extends LibraryIteam {
    @Override
    int getLoandays() {
        return 3;
    }

    @Override
    double calculateFine(int dayslate) {
        return 5 * dayslate;
    }
}

class Member {
    List<LibraryIteam> items = new ArrayList<>();

    public static void main(String args[]) {
        Member member = new Member();
        Book b1 = new Book();
        Magzine m1 = new Magzine();
        DVD d1 = new DVD();

        member.borrowIteam(b1);
        member.borrowIteam(m1);
        member.borrowIteam(d1);
        System.out.println("Fine: " + member.returnItem(d1, 2));
    }

    void borrowIteam(LibraryIteam item) {
        if (items.size() == 3) {
            throw new IllegalStateException("Hello You took already 3 Books");
        }
        item.checkOut();
        items.add(item);
        for (LibraryIteam i : items) {
            i.getLoandays();
            i.calculateFine(5);
        }
    }

    double returnItem(LibraryIteam item, int daysLate) {
        item.checkIn();
        items.remove(item);
        return item.calculateFine(daysLate);
    }
}
