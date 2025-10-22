package com.pluralsight;

public class Room {
    private int numberOfbeds;
    private double price;
    private boolean isOccupied;
    private boolean isDirty;

    public Room(int numberOfBeds){
        this.numberOfbeds = numberOfBeds;
        this.price = 120.00;
        this.isOccupied = false;
        this.isDirty = false;
    }

    public int getNumberOfBeds() {
        return numberOfbeds;
    }

    public double getPrice() {
        return price;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public boolean isDirty() {
        return isDirty;
    }

    public boolean isAvailable(){
//        if( isOccupied || isDirty){
//            return false;
//        }
//        else{
//            return true;
//        }
        // return !(isOccupied || isDirty);
        return (!isOccupied && !isDirty);

    }
    public void checkin(){
        this.isDirty = true;
        this.isOccupied = true;
    }
    public void checkout(){
        this.isOccupied = false;

    }
    public void cleanRoom(){
        if(!isOccupied ){
            this.isDirty = false;
        }

    }

    @Override
    public String toString() {
        return "Room{" +
                "numberOfBeds=" + numberOfbeds +
                ", price=" + price +
                ", isOccupied=" + isOccupied +
                ", isDirty=" + isDirty +
                ", isAvailable=" + isAvailable() +
                "}";
    }


}