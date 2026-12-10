package com.example.hotel.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Booking {

    private Long id;

    @NotBlank(message = "Namn får inte vara tomt")
    private String guestName;

    @NotBlank(message = "Rumstyp måste anges")
    @Pattern(regexp = "Enkelrum|Dubbelrum|Svit", message = "Rumstyp måste vara Enkelrum, Dubbelrum eller Svit")
    private String roomType;

    @Min(value = 1, message = "Minst 1 gäst")
    @Max(value = 3, message = "Max 3 gäster")
    private int numberOfGuests;

    private int totalPrice;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }
}
