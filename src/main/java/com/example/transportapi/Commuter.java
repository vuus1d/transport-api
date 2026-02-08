package com.example.transportapi;

import java.util.Objects;

public class Commuter {

    private int id;
    private String name;
    private double ticketBalance;

    public Commuter(int id, String name, double ticketBalance) {
        this.id = id;
        this.name = name;
        this.ticketBalance = ticketBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTicketBalance() {
        return ticketBalance;
    }

    public void setTicketBalance(double ticketBalance) {
        this.ticketBalance = ticketBalance;
    }

    @Override
    public String toString() {
        return "Commuter{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ticketBalance=" + ticketBalance +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Commuter)) return false;
        Commuter commuter = (Commuter) o;
        return id == commuter.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
