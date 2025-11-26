package edu.pja.mas.s24413;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Tworzenie obiektu Hotel
            Hotel hotel1 = new Hotel("Grand Hotel", 101, "Luxury", 300.0, "Spacious and elegant room");
            System.out.println("Utworzono hotel: " + hotel1.getHotelName() + ", Pokój nr: " + hotel1.getRoomNumber());

            System.out.println("\n--------exception unique----------");
            // Próba dodania pokoju o istniejącym numerze w tym samym hotelu (pkt 2)
            try {
                Hotel hotel2 = new Hotel("Grand Hotel", 101, "Standard", 150.0, "Standard room with basic amenities");
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }

            System.out.println("\n--------exception własne----------");
            // Modyfikacja ceny pokoju (pkt 7)
            try {
                hotel1.setPrice(250.0);
                System.out.println("Nowa cena pokoju: " + hotel1.getPrice());
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }

            // Przykład 4: Próba ustawienia nieprawidłowej ceny dla pokoju typu "Luxury"
            try {
                hotel1.setPrice(150.0);
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }

            System.out.println("\n--------exception atrybutu----------");
            // Zmiana opisu pokoju (pkt 1)
            try {
                hotel1.setDescription("Updated description with valid characters");
                System.out.println("Nowy opis pokoju: " + hotel1.getDescription());
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }

            // Próba ustawienia opisu z niedozwolonymi znakami
            try {
                hotel1.setDescription("Invalid description with @#!");
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Błąd przy tworzeniu obiektu Hotel: " + e.getMessage());
        }

        // Przykład Bag zniesienie ograniczenia ze powiazanie musi byc unikalne (pkt 5)
        try {
            Hotel hotelBag = new Hotel("Bag Hotel", 102, "Standard", 150.0, "Cozy room for budget travelers");

            System.out.println("\n--------exception BAG----------");
            Reservation res1 = new Reservation("John Doe", LocalDate.of(2024, 12, 20), LocalDate.of(2024, 12, 25));
            Reservation res2 = new Reservation("John Doe", LocalDate.of(2024, 12, 26), LocalDate.of(2024, 12, 30));
            Reservation res3 = new Reservation("John Doe", LocalDate.of(2024, 12, 20), LocalDate.of(2024, 12, 25)); // Powtórzenie

            hotelBag.addReservation(res1);
            hotelBag.addReservation(res2);
            hotelBag.addReservation(res3); // Dodanie tej samej rezerwacji

            System.out.println("Lista rezerwacji w hotelu:");
            for (Reservation res : hotelBag.getReservations()) {
                System.out.println(res);
            }

        } catch (Exception e) {
            System.out.println("Błąd: " + e.getMessage());
        }

        System.out.println("\n--------exception ordered----------");
        try {
            Hotel orderedHotel = new Hotel("Ordered Hotel", 103, "Deluxe", 200.0, "A hotel with ordered reservations");

            // Przykład Ordered pokazuje tworzenie listy rezerwacji która zostaje dodana nie posortowana natomiast jest automatycznie sortowana podczas wyswietlania
            // pelnej listy rezerwacji (pkt 4)
            Reservation resA = new Reservation("Alice", LocalDate.of(2024, 12, 25), LocalDate.of(2024, 12, 30));
            Reservation resB = new Reservation("Bob", LocalDate.of(2024, 12, 20), LocalDate.of(2024, 12, 24));
            Reservation resC = new Reservation("Charlie", LocalDate.of(2024, 12, 28), LocalDate.of(2025, 1, 2));

            orderedHotel.addReservation(resA);
            orderedHotel.addReservation(resB); // nie posortowane
            orderedHotel.addReservation(resC);

            System.out.println("Reservations after adding unsorted:");
            for (Reservation res : orderedHotel.getReservations()) {
                System.out.println(res);
            }

            // Forcing a manual sorting test
            List<Reservation> invalidReservations = Arrays.asList(resC, resA, resB);
            orderedHotel.setReservations(invalidReservations);

            System.out.println("Reservations after manual set:");
            for (Reservation res : orderedHotel.getReservations()) {
                System.out.println(res);
            }

        } catch (Exception e) {
            System.out.println("Błąd: " + e.getMessage());
        }

    }
}
