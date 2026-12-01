package org.example;

public class DVD extends LibraryItem {

    private int runtimeMinutes;

    public DVD(String title, int runtimeMinutes) {
        super(title);

        if (runtimeMinutes <= 0) {
            throw new IllegalArgumentException("Runtime must be greater than zero");
        }

        this.runtimeMinutes = runtimeMinutes;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
        if (runtimeMinutes <= 0) {
            throw new IllegalArgumentException("Runtime must be greater than zero");
        }

        this.runtimeMinutes = runtimeMinutes;
    }

    public int getLoanPeriodDays() {
        return 3;
    }


    public String getType() {
        return "DVD";
    }
}

