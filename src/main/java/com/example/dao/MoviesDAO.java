package com.example.dao;

import com.example.data.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MoviesDAO {
    private final Connection connection;

    public MoviesDAO(Connection connection) {
        this.connection = connection;
    }

    public Movie save(Movie movie, long userId) {
        String sql = "INSERT INTO movies (" +
                "movies_name, coordinate_x, coordinate_y, coordinates_x, coordinates_y, creationdate, " +
                "oscarscount, totalboxoffice, usaboxoffice, mpaarating, " +
                "person_name, weight, passport_id, location_x, location_y, location_z, location_name, user_id" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " + // ← ровно 18 ?
                "RETURNING id, creationdate";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1,  movie.getName());
            stmt.setInt(2,     movie.getCoordinates().getX()); // coordinate_x
            stmt.setLong(3,    movie.getCoordinates().getY()); // coordinate_y
            stmt.setInt(4,     movie.getCoordinates().getX()); // coordinates_x
            stmt.setLong(5,    movie.getCoordinates().getY()); // coordinates_y
            stmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(7,     movie.getOscarsCount());
            stmt.setDouble(8,  movie.getTotalBoxOffice());
            if (movie.getUsaBoxOffice() != null) stmt.setDouble(9, movie.getUsaBoxOffice());
            else stmt.setNull(9, Types.DOUBLE);
            stmt.setString(10, movie.getMpaaRating().name());

            Person op = movie.getOperator();
            stmt.setString(11, op.getName());
            stmt.setInt(12,    op.getWeight());
            if (op.getPassportID() != null) stmt.setString(13, op.getPassportID());
            else stmt.setNull(13, Types.VARCHAR);

            Location loc = op.getLocation();
            stmt.setLong(14,  loc.getX());
            stmt.setFloat(15, loc.getY());
            stmt.setFloat(16, loc.getZ());
            if (loc.getName() != null) stmt.setString(17, loc.getName());
            else stmt.setNull(17, Types.VARCHAR);

            stmt.setLong(18, userId); // последний параметр

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    movie.setId(rs.getLong("id"));
                    movie.setCreationDate(rs.getTimestamp("creationdate"));
                    return movie;
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении фильма: " + e.getMessage());
        }
        return null;
    }


    public Movie findMinMovie() {
        String sql = "SELECT * FROM movies " +
                "ORDER BY LENGTH(movies_name) + oscarscount + COALESCE(totalboxoffice, 0) ASC LIMIT 1";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return extractMovieFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при поиске минимального фильма: " + e.getMessage());
        }
        return null;
    }

    public Movie findMinByCoordinates() {
        // Учитываем оба названия колонок
        String sql = "SELECT * FROM movies " +
                "ORDER BY COALESCE(coordinate_x, coordinates_x) ASC, " +
                "         COALESCE(coordinate_y, coordinates_y) ASC " +
                "LIMIT 1";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return extractMovieFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при поиске фильма с минимальными координатами: " + e.getMessage());
        }
        return null;
    }

    public int clearByUser(long userId) {
        String sql = "DELETE FROM movies WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка при удалении фильмов пользователя: " + e.getMessage());
            return 0;
        }
    }

    public int countAllMovies() {
        String sql = "SELECT COUNT(*) FROM movies";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при подсчёте фильмов: " + e.getMessage());
        }
        return 0;
    }

    public List<Double> fetchTotalBoxOfficesAscending() {
        List<Double> result = new ArrayList<>();
        String sql = "SELECT totalboxoffice FROM movies ORDER BY totalboxoffice ASC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                result.add(rs.getObject("totalboxoffice") != null ? rs.getDouble("totalboxoffice") : null);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при получении totalBoxOffice: " + e.getMessage());
        }
        return result;
    }

    public int removeAllByOscarsCount(long userId, int oscarsCount) {
        String sql = "DELETE FROM movies WHERE oscarscount = ? AND user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, oscarsCount);
            stmt.setLong(2, userId);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка при удалении фильмов по количеству Оскаров: " + e.getMessage());
            return 0;
        }
    }

    public List<Movie> fetchAllByUser(long userId) {
        List<Movie> result = new ArrayList<>();
        String sql = "SELECT * FROM movies WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(extractMovieFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при получении фильмов пользователя: " + e.getMessage());
        }
        return result;
    }

    public boolean deleteByIdAndUser(long id, long userId) {
        String sql = "DELETE FROM movies WHERE id = ? AND user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.setLong(2, userId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Ошибка при удалении фильма по ID и user_id: " + e.getMessage());
            return false;
        }
    }

    // Обёртка под короткое имя метода
    public boolean removeById(long id, long userId) {
        return deleteByIdAndUser(id, userId);
    }

    private Movie extractMovieFromResultSet(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        String name = rs.getString("movies_name");

        // Безопасно читаем X/Y с учётом обоих имён колонок
        int x = getIntAny(rs, "coordinate_x", "coordinates_x");
        long y = getLongAny(rs, "coordinate_y", "coordinates_y");
        Coordinates coordinates = new Coordinates(x, y);

        Date creationDate = rs.getTimestamp("creationdate");
        int oscarsCount = rs.getInt("oscarscount");
        Double totalBoxOffice = rs.getObject("totalboxoffice") != null ? rs.getDouble("totalboxoffice") : null;
        Double usaBoxOffice = rs.getObject("usaboxoffice") != null ? rs.getDouble("usaboxoffice") : null;

        MpaaRating mpaaRating = MpaaRating.valueOf(rs.getString("mpaarating"));

        String operatorName = rs.getString("person_name");
        int weight = rs.getInt("weight");
        String passportID = rs.getString("passport_id");

        long locX = rs.getLong("location_x");
        float locY = rs.getFloat("location_y");
        float locZ = rs.getFloat("location_z");
        String locName = rs.getString("location_name");

        Location location = new Location(locX, locY, locZ, locName);
        Person operator = new Person(operatorName, weight, passportID, location);

        return new Movie(id, name, coordinates, creationDate, oscarsCount, totalBoxOffice, usaBoxOffice, mpaaRating, operator);
    }

    // --- утилиты для чтения колонок с альтернативными именами ---
    private int getIntAny(ResultSet rs, String... names) throws SQLException {
        for (String n : names) {
            try {
                rs.findColumn(n);
                return rs.getInt(n);
            } catch (SQLException ignore) { /* пробуем следующее имя */ }
        }
        throw new SQLException("Не найдена ни одна из колонок (int): " + String.join(", ", names));
    }

    private long getLongAny(ResultSet rs, String... names) throws SQLException {
        for (String n : names) {
            try {
                rs.findColumn(n);
                return rs.getLong(n);
            } catch (SQLException ignore) { /* пробуем следующее имя */ }
        }
        throw new SQLException("Не найдена ни одна из колонок (long): " + String.join(", ", names));
    }
}
