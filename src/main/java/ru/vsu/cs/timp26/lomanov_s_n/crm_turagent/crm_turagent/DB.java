package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DB {
    private static final String DB_URL = "jdbc:sqlite:mytour.db";

    public static void initDatabase() {
        String createToursSql = """
                CREATE TABLE IF NOT EXISTS tours (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    country TEXT NOT NULL,
                    resort TEXT NOT NULL,
                    hotel TEXT NOT NULL,
                    hotel_stars INTEGER,
                    catering TEXT,
                    room TEXT,
                    arrival TEXT,
                    departure TEXT,
                    adults INTEGER,
                    children INTEGER,
                    is_aha_enabled INTEGER,
                    is_health_insurance_enabled INTEGER,
                    tour_operator TEXT,
                    price INTEGER
                );
                """;

        String createRequestsSql = """
                CREATE TABLE IF NOT EXISTS requests (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    access_date TEXT,
                    full_name TEXT NOT NULL,
                    phone_number TEXT,
                    email TEXT,
                    passport_number TEXT,
                    issued_by TEXT,
                    wishes TEXT,
                    tour_id INTEGER,
                    FOREIGN KEY (tour_id) REFERENCES tours(id)
                );
                """;

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute(createToursSql);
            stmt.execute(createRequestsSql);

            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM requests");
            if (rs.next() && rs.getInt(1) == 0) {
                insertTestData(conn);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertTestData(Connection conn) throws SQLException {
        String insertTour = """
                INSERT INTO tours (country, resort, hotel, hotel_stars, catering, room, 
                arrival, departure, adults, children, is_aha_enabled, is_health_insurance_enabled, tour_operator, price)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        String insertRequest = """
                INSERT INTO requests (access_date, full_name, phone_number, email, passport_number, issued_by, wishes, tour_id)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement psTour = conn.prepareStatement(insertTour, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psReq = conn.prepareStatement(insertRequest)) {

            psTour.setString(1, "Турция");
            psTour.setString(2, "Анталья");
            psTour.setString(3, "Rixos Downtown");
            psTour.setInt(4, 5);
            psTour.setString(5, "UAI");
            psTour.setString(6, "Standard Sea View");
            psTour.setString(7, "2026-06-15");
            psTour.setString(8, "2026-06-25");
            psTour.setInt(9, 2);
            psTour.setInt(10, 1);
            psTour.setInt(11, 1);
            psTour.setInt(12, 1);
            psTour.setString(13, "Coral Travel");
            psTour.setInt(14, 185000);
            psTour.executeUpdate();

            int tourId = psTour.getGeneratedKeys().getInt(1);

            psReq.setString(1, "2026-05-10");
            psReq.setString(2, "Иванов Иван Иванович");
            psReq.setString(3, "+7 (900) 123-45-67");
            psReq.setString(4, "ivanov@mail.ru");
            psReq.setString(5, "2021 123456");
            psReq.setString(6, "ГУ МВД РОССИИ ПО Г. МОСКВА");
            psReq.setString(7, "Первая линия, номер с видом на море");
            psReq.setInt(8, tourId);
            psReq.executeUpdate();
        }
    }

    public static List<Request> getAllRequests() {
        List<Request> requests = new ArrayList<>();
        String sql = """
                SELECT r.*, t.country, t.resort, t.hotel, t.hotel_stars, t.catering, t.room,
                       t.arrival, t.departure, t.adults, t.children, t.is_aha_enabled,
                       t.is_health_insurance_enabled, t.tour_operator, t.price
                FROM requests r
                JOIN tours t ON r.tour_id = t.id
                """;

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Tour tour = new Tour(
                        rs.getString("country"),
                        rs.getString("resort"),
                        rs.getString("hotel"),
                        rs.getInt("hotel_stars"),
                        rs.getString("catering"),
                        rs.getString("room"),
                        rs.getString("arrival"),
                        rs.getString("departure"),
                        rs.getInt("adults"),
                        rs.getInt("children"),
                        rs.getInt("is_aha_enabled") == 1,
                        rs.getInt("is_health_insurance_enabled") == 1,
                        rs.getString("tour_operator"),
                        rs.getInt("price")
                );

                Request request = new Request(
                        rs.getInt("id"),
                        rs.getString("access_date"),
                        rs.getString("full_name"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("passport_number"),
                        rs.getString("issued_by"),
                        rs.getString("wishes"),
                        tour
                );

                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }
}
