package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

public class Request {
    private int id;
    private String accessDate;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String passportNumber;
    private String issuedBy;
    private String wishes;
    private Tour tour;

    public Request(int id, String accessDate, String fullName, String phoneNumber, String email, String passportNumber, String issuedBy, String wishes, Tour tour) {
        this.id = id;
        this.accessDate = accessDate;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.passportNumber = passportNumber;
        this.issuedBy = issuedBy;
        this.wishes = wishes;
        this.tour = tour;
    }

    public int getId() {return id;}

    public String getAccessDate() {return accessDate;}

    public String getFullName() {return fullName;}

    public String getPhoneNumber() {return phoneNumber;}

    public String getEmail() {return email;}

    public String getPassportNumber() {return passportNumber;}

    public String getIssuedBy() {return issuedBy;}

    public String getWishes() {return wishes;}

    public Tour getTour() {return tour;}
}
