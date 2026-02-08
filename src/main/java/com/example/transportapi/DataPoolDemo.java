package com.example.transportapi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DataPoolDemo {

    public static void main(String[] args) {

        List<Bus> buses = new ArrayList<>();

        buses.add(new Bus(10, 50));
        buses.add(new Bus(20, 40));
        buses.add(new Bus(30, 60));

        // фильтр
        List<Bus> filtered = buses.stream()
                .filter(b -> b.getCapacity() > 45)
                .toList();

        // сорт
        buses.sort(Comparator.comparingInt(Bus::getCapacity));

        // поиск типа
        Bus found = buses.stream()
                .filter(b -> b.getRouteNumber() == 20)
                .findFirst()
                .orElse(null);

        System.out.println(filtered);
        System.out.println(found);
    }
}
