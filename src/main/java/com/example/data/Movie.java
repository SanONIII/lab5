package com.example.data;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Date;

@Entity
@Table(name = "movies")
public class Movie implements Comparable<Movie> {
    private static long nextId = 1;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "movies_name", nullable = false)
    private final String name;

    @Embedded
    private final Coordinates coordinates;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false, updatable = false)
    private Date creationDate;

    @Column(nullable = false)
    private final Integer oscarsCount;

    @Column(nullable = false)
    private final double totalBoxOffice;

    private final Double usaBoxOffice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private final MpaaRating mpaaRating;

    @Embedded
    private final Person operator;

    public Movie(String name, Coordinates coordinates, Integer oscarsCount,
                 double totalBoxOffice, Double usaBoxOffice, MpaaRating mpaaRating, Person operator) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name не может быть пустым");
        if (coordinates == null) throw new IllegalArgumentException("coordinates не может быть null");
        if (oscarsCount == null || oscarsCount <= 0) throw new IllegalArgumentException("oscarsCount должен быть положительным числом");
        if (totalBoxOffice <= 0) throw new IllegalArgumentException("totalBoxOffice должен быть положительным числом");
        if (mpaaRating == null) throw new IllegalArgumentException("mpaaRating не может быть null");
        if (operator == null) throw new IllegalArgumentException("operator не может быть null");

        this.id = nextId++;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = Date.from(Instant.now());
        this.oscarsCount = oscarsCount;
        this.totalBoxOffice = totalBoxOffice;
        this.usaBoxOffice = usaBoxOffice;
        this.mpaaRating = mpaaRating;
        this.operator = operator;
    }

    public Movie(long id, String name, Coordinates coordinates, Date creationDate, Integer oscarsCount,
                 double totalBoxOffice, Double usaBoxOffice, MpaaRating mpaaRating, Person operator) {
        if (id <= 0) throw new IllegalArgumentException("id не может быть меньше или равно нулю");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name не может быть пустым");
        if (coordinates == null) throw new IllegalArgumentException("coordinates не может быть null");
        if (creationDate == null) throw new IllegalArgumentException("creationDate не может быть null");
        if (oscarsCount == null || oscarsCount <= 0) throw new IllegalArgumentException("oscarsCount должен быть положительным числом");
        if (totalBoxOffice <= 0) throw new IllegalArgumentException("totalBoxOffice должен быть положительным числом");
        if (mpaaRating == null) throw new IllegalArgumentException("mpaaRating не может быть null");
        if (operator == null) throw new IllegalArgumentException("operator не может быть null");

        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.oscarsCount = oscarsCount;
        this.totalBoxOffice = totalBoxOffice;
        this.usaBoxOffice = usaBoxOffice;
        this.mpaaRating = mpaaRating;
        this.operator = operator;
    }

    public static void updateIdGenerator(long newNextId) {
        if (newNextId > nextId) nextId = newNextId;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public Integer getOscarsCount() {
        return oscarsCount;
    }

    public double getTotalBoxOffice() {
        return totalBoxOffice;
    }

    public Double getUsaBoxOffice() {
        return usaBoxOffice;
    }

    public MpaaRating getMpaaRating() {
        return mpaaRating;
    }

    public Person getOperator() {
        return operator;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", oscarsCount=" + oscarsCount +
                ", totalBoxOffice=" + totalBoxOffice +
                ", usaBoxOffice=" + usaBoxOffice +
                ", mpaaRating=" + mpaaRating +
                ", operator=" + operator +
                '}';
    }

    @Override
    public int compareTo(Movie movie) {
        return Integer.compare(this.name.length(), movie.name.length()) +
                Integer.compare(this.oscarsCount, movie.oscarsCount) +
                Double.compare(this.totalBoxOffice, movie.totalBoxOffice);
    }
}
