package com.pluralsight;

public class hotel {
    private String name;
    private int numberOfsuites;
    private int numberOfRooms;
    private int bookedSuites;
    private int bookedBasicSuites;

    public hotel(String name, int numberOfsuites, int numberOfRooms) {
        this.name = name;
        this.numberOfsuites = numberOfsuites;
        this.numberOfRooms = numberOfRooms;
        this.bookedSuites = 0;
        this.bookedBasicSuites = 0;
    }

    public hotel(String name, int numberOfsuites, int numberOfRooms, int bookedSuites, int bookedBasicSuites) {
        this.name = name;
        this.numberOfsuites = numberOfsuites;
        this.numberOfRooms = numberOfRooms;
        this.bookedSuites = bookedSuites;
        this.bookedBasicSuites = bookedBasicSuites;
    }
    public int getAvalibleBasicroom(){return numberOfRooms - bookedBasicSuites;
    }
    public boolean bookRoom(int numberOfRooms,boolean isSuite) {
        if (isSuite) {

        }

        return isSuite;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfsuites() {
        return numberOfsuites;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public int getBookedSuites() {
        return bookedSuites;
    }

    public int getBookedBasicSuites() {
        return bookedBasicSuites;
    }

    @Override
    public String toString() {
        return "hotel{" +
                "name='" + name + '\'' +
                ", numberOfsuites=" + numberOfsuites +
                ", numberOfRooms=" + numberOfRooms +
                ", bookedSuites=" + bookedSuites +
                ", bookedBasicSuites=" + bookedBasicSuites +
                ", getAvalibleSuites()="+ getBookedBasicSuites()+
                ",getAvalibleBasicRoom()="+getBookedBasicSuites()+
                '}';
    }
}
