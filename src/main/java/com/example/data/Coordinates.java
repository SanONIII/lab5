package com.example.data;

import jakarta.persistence.*;

@Embeddable
public class Coordinates {

    @Column(name = "coordinates_x", nullable = false)
    private final Integer x; //Поле не может быть null

    @Column(name = "coordinates_y", nullable = false)
    private final long y;
    public Coordinates(Integer x, long y) {
        if(x == null) throw new IllegalArgumentException("координата x не может быть null");

        this.x = x;
        this.y = y;
    }

    public Integer getX() {
        return x;
    }

    public long getY() {
        return y;
    }

    @Override
    public String toString() {
        return "Координата x: " + x +
                "\n Координата y: " + y;
    }
}
