package com.example.data;

public class Location {
    private final long x;
    private final Float y; // Поле не может быть null
    private final float z;
    private final String name; // Строка не может быть пустой, Поле может быть null

    public Location(long x, Float y, float z, String name) {
        if(y == null) throw new IllegalArgumentException("локация x не может быть null");
        if(name.isBlank()) throw new IllegalArgumentException("name не может быть пустым");

        this.x = x;
        this.y = y;
        this.z = z;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Float getY() {
        return y;
    }

    public float getZ() {
        return z;
    }

    public long getX() {
        return x;
    }

    @Override
    public String toString() {
        return "Location{" +
                "x=" + x +
                ", y=" + y +
                ", z=" + z +
                ", name='" + name + '\'' +
                '}';
    }
}
