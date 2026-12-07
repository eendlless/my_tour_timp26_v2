package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

public class Tour {
    private String country;
    private String resort;
    private String hotel;
    private int hotelStars;
    private String catering;
    private String room;
    private String arrival;
    private String departure;
    private int adults;
    private int chilren;
    private boolean isAHAEnabled;
    private boolean isHealthInsuranceEnabled;
    private String tourOperator;
    private int price;

    public Tour(String country, String resort, String hotel, int hotelStars, String catering, String room, String arrival, String departure, int adults, int chilren, boolean isAHAEnabled, boolean isHealthInsuranceEnabled, String tourOperator, int price) {
        this.country = country;
        this.resort = resort;
        this.hotel = hotel;
        this.hotelStars = hotelStars;
        this.catering = catering;
        this.room = room;
        this.arrival = arrival;
        this.departure = departure;
        this.adults = adults;
        this.chilren = chilren;
        this.isAHAEnabled = isAHAEnabled;
        this.isHealthInsuranceEnabled = isHealthInsuranceEnabled;
        this.tourOperator = tourOperator;
        this.price = price;
    }

    public String getCountry() {return country;}

    public String getResort() {return resort;}

    public String getHotel() {return hotel;}

    public int getHotelStars() {return hotelStars;}

    public String getCatering() {return catering;}

    public String getRoom() {return room;}

    public String getArrival() {return arrival;}

    public String getDeparture() {return departure;}

    public int getAdults() {return adults;}

    public int getChilren() {return chilren;}

    public boolean isAHAEnabled() {return isAHAEnabled;}

    public boolean isHealthInsuranceEnabled() {return isHealthInsuranceEnabled;}

    public String getTourOperator() {return tourOperator;}

    public int getPrice() {return price;}
}
