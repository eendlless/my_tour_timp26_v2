package ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DB {
    private static final String DB_URL = "jdbc:sqlite:mytour.db";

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
