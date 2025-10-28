package com.railway.app;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Train t1 = new Train("T100", "Express A", 300);
        Booking b1 = new Booking("B001", t1, "Laksh", LocalDate.now());

        System.out.println("✅ Project running successfully!");
        System.out.println(t1);
        System.out.println(b1);
    }
}