package com.example.data;

import jakarta.persistence.*;

@Embeddable
public class Person {

    @Column(name = "person_name", nullable = false)
    private final String name; //Поле не может быть null, Строка не может быть пустой

    @Column(nullable = false)
    private final Integer weight; //Поле не может быть null, Значение поля должно быть больше 0

    @Column(name = "passport_id", unique = true, length = 23)
    private final String passportID; //Значение этого поля должно быть уникальным, Длина строки не должна быть больше 23, Длина строки должна быть не меньше 8, Поле может быть null

    @Embedded
    private final Location location; //Поле не может быть null
    public Person(String name, Integer weight, String passportID, Location location) {
        if(name == null || name.isBlank()) throw new IllegalArgumentException("name не может быть null или пустым");
        if(weight == null || weight < 0) throw new IllegalArgumentException("weight не может быть null или меньше 0");
        if(location == null) throw new IllegalArgumentException("location не может быть null");
        if(passportID != null) {
            if(passportID.length() < 8 || passportID.length() > 23) throw new IllegalArgumentException("passportID не может быть длиннее 23 символов или короче 8");
        }

        this.name = name;
        this.weight = weight;
        this.passportID = passportID;
        this.location = location;

    }

    public String getName() {
        return name;
    }

    public Integer getWeight() {
        return weight;
    }

    public Location getLocation() {
        return location;
    }

    public String getPassportID() {
        return passportID;
    }
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", weight=" + weight +
                ", passportID='" + passportID + '\'' +
                ", location=" + location +
                '}';
    }

}
