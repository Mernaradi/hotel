package com.example.hotel.model;

public enum RoomType {
    ENKELRUM("Enkelrum", 500, 1, 10),
    DUBBELRUM("Dubbelrum", 1000, 2, 7),
    SVIT("Svit", 2000, 3, 3);

    private final String displayName;
    private final int price;
    private final int maxGuests;
    private final int totalRooms;

    RoomType(String displayName, int price, int maxGuests, int totalRooms) {
        this.displayName = displayName;
        this.price = price;
        this.maxGuests = maxGuests;
        this.totalRooms = totalRooms;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPrice() {
        return price;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public static RoomType fromDisplayName(String displayName) {
        for (RoomType type : values()) {
            if (type.displayName.equals(displayName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Okänd rumstyp: " + displayName);
    }
}