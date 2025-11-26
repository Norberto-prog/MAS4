package edu.pja.mas.s24413;

import java.util.*;
import java.util.regex.Pattern;

public class Hotel {
    private String hotelName;
    private int roomNumber;
    private String roomType;
    private double price;
    private String description;
    private List<Reservation> reservations; // Lista rezerwacji (Bag lub History)

    private static final Map<String, Set<Integer>> roomNumberByHotel = new HashMap<>();

    public Hotel(String hotelName, int roomNumber, String roomType, double price, String description) throws Exception {
        if (hotelName == null || hotelName.isEmpty() || roomNumber < 0 || roomType == null || roomType.isEmpty() || price < 0)
            throw new IllegalArgumentException("BŁĄD !");

        validateUniqueRoom(roomNumber, hotelName);

        this.hotelName = hotelName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.description = description;
        this.reservations = new ArrayList<>(); // Inicjalizacja listy

        roomNumberByHotel.computeIfAbsent(hotelName, k -> new HashSet<>()).add(roomNumber);
    }


    public String getHotelName() {
        return hotelName;
    }
    public void setHotelName(String hotelName) {
        if (hotelName == null || hotelName.isEmpty()) throw new IllegalArgumentException("hotelName is null !");
        this.hotelName = hotelName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        if (roomNumber < 0) throw new IllegalArgumentException("roomNumber is null !");

        roomNumberByHotel.get(this.hotelName).remove(this.roomNumber);
        roomNumberByHotel.get(this.hotelName).add(this.roomNumber);

        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }
    public void setRoomType(String roomType) {
        if (roomType == null || roomType.isEmpty()) throw new IllegalArgumentException("roomType is null !");
        this.roomType = roomType;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price must be positive!");
        if ("Luxury".equalsIgnoreCase(this.roomType) && price <= 200.0)
            throw new IllegalArgumentException("Luxury rooms must have a price of at least 200.0!");
        this.price = price;
    }


    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        if (description == null || description.isEmpty() || !Pattern.matches("^[a-zA-z0-9\\s]+$", description))
            throw new IllegalArgumentException("description is null ! Description cannot contain special characters.");
        this.description = description;
    }

    private void validateUniqueRoom(int roomNumber, String hotelName) throws Exception {
        Set<Integer> rooms = roomNumberByHotel.get(hotelName);
        if (rooms != null && rooms.contains(roomNumber))
            throw new IllegalArgumentException("Room number " + roomNumber + " already exists in hotel " + hotelName + ".");
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }
    public void setReservations(List<Reservation> reservations) {
        if (reservations == null) throw new IllegalArgumentException("Reservations list cannot be null!");
        this.reservations = new ArrayList<>(reservations);
        this.reservations.sort(Comparator.comparing(Reservation::getCheckInDate));
    }

    public void addReservation(Reservation reservation) {
        if (reservation == null) throw new IllegalArgumentException("Reservation cannot be null!");

        reservations.add(reservation); // Pozwalamy na wielokrotne wystąpienia
        reservations.sort(Comparator.comparing(Reservation::getCheckInDate));
    }

}
