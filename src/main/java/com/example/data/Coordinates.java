package com.example.data;

public class Coordinates {
    private final Integer x; //Поле не может быть null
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
