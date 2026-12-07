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
            psReq.setString(6, "ГУ МВД РОССИИ ПО ВОРОНЕЖСКОЙ ОБЛАСТИ");
            psReq.setString(7, "Первая линия, номер с видом на море");
            psReq.setInt(8, tourId);
            psReq.executeUpdate();
        }

        try (PreparedStatement psTour = conn.prepareStatement(insertTour, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psReq = conn.prepareStatement(insertRequest)) {

            psTour.setString(1, "Египет");
            psTour.setString(2, "Шарм-эль-Шейх");
            psTour.setString(3, "Savoy Sharm El Sheikh");
            psTour.setInt(4, 5);
            psTour.setString(5, "AI");
            psTour.setString(6, "Superior Garden View");
            psTour.setString(7, "2026-07-02");
            psTour.setString(8, "2026-07-12");
            psTour.setInt(9, 2);
            psTour.setInt(10, 0);
            psTour.setInt(11, 1);
            psTour.setInt(12, 1);
            psTour.setString(13, "Anex Tour");
            psTour.setInt(14, 162000);
            psTour.executeUpdate();

            int tourId = psTour.getGeneratedKeys().getInt(1);

            psReq.setString(1, "2026-05-14");
            psReq.setString(2, "Смирнова Елена Викторовна");
            psReq.setString(3, "+7 (915) 777-88-99");
            psReq.setString(4, "smirnova.elena@yandex.ru");
            psReq.setString(5, "4518 654321");
            psReq.setString(6, "ГУ МВД РОССИИ ПО ВОРОНЕЖСКОЙ ОБЛАСТИ");
            psReq.setString(7, "Хороший коралловый риф рядом с отелем, без детей");
            psReq.setInt(8, tourId);
            psReq.executeUpdate();
        }

        // 3. Заявка №3: ОАЭ (паспорт пустой, без трансфера)
        try (PreparedStatement psTour = conn.prepareStatement(insertTour, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psReq = conn.prepareStatement(insertRequest)) {

            psTour.setString(1, "ОАЭ");
            psTour.setString(2, "Дубай");
            psTour.setString(3, "Atlantis The Palm");
            psTour.setInt(4, 5);
            psTour.setString(5, "HB");
            psTour.setString(6, "Ocean King Room");
            psTour.setString(7, "2026-08-10");
            psTour.setString(8, "2026-08-17");
            psTour.setInt(9, 2);
            psTour.setInt(10, 2);
            psTour.setInt(11, 0);
            psTour.setInt(12, 1);
            psTour.setString(13, "FUN&SUN");
            psTour.setInt(14, 410000);
            psTour.executeUpdate();

            int tourId = psTour.getGeneratedKeys().getInt(1);

            psReq.setString(1, "2026-06-01");
            psReq.setString(2, "Кузнецов Дмитрий Алексеевич");
            psReq.setString(3, "+7 (926) 555-44-33");
            psReq.setString(4, "d.kuznetsov@gmail.com");
            psReq.setString(5, "2000 678954");
            psReq.setString(6, "ГУ МВД РОССИИ ПО ВОРОНЕЖСКОЙ ОБЛАСТИ");
            psReq.setString(7, "Нужен бесплатный вход в аквапарк, трансфер закажут сами");
            psReq.setInt(8, tourId);
            psReq.executeUpdate();
        }

        try (PreparedStatement psTour = conn.prepareStatement(insertTour, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psReq = conn.prepareStatement(insertRequest)) {

            psTour.setString(1, "Россия");
            psTour.setString(2, "Сочи (Красная Поляна)");
            psTour.setString(3, "Novotel Resort");
            psTour.setInt(4, 4);
            psTour.setString(5, "BB");
            psTour.setString(6, "Standard Twin");
            psTour.setString(7, "2026-09-05");
            psTour.setString(8, "2026-09-12");
            psTour.setInt(9, 1);
            psTour.setInt(10, 0);
            psTour.setInt(11, 1);
            psTour.setInt(12, 0);
            psTour.setString(13, "Алеан");
            psTour.setInt(14, 78500);
            psTour.executeUpdate();

            int tourId = psTour.getGeneratedKeys().getInt(1);

            psReq.setString(1, "2026-06-18");
            psReq.setString(2, "Волкова Анна Сергеевна");
            psReq.setString(3, "+7 (903) 222-11-00");
            psReq.setString(4, "volkova_anna@bk.ru");
            psReq.setString(5, "2019 112233");
            psReq.setString(6, "ОУФМС РОССИИ ПО ВОРОНЕЖСКОЙ ОБЛАСТИ");
            psReq.setString(7, "Вид на горы, поздний выезд из отеля");
            psReq.setInt(8, tourId);
            psReq.executeUpdate();
        }

        try (PreparedStatement psTour = conn.prepareStatement(insertTour, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psReq = conn.prepareStatement(insertRequest)) {

            psTour.setString(1, "Таиланд");
            psTour.setString(2, "Пхукет");
            psTour.setString(3, "Katathani Phuket Beach Resort");
            psTour.setInt(4, 5);
            psTour.setString(5, "BB");
            psTour.setString(6, "Junior Suite");
            psTour.setString(7, "2026-11-12");
            psTour.setString(8, "2026-11-24");
            psTour.setInt(9, 2);
            psTour.setInt(10, 0);
            psTour.setInt(11, 1);
            psTour.setInt(12, 1);
            psTour.setString(13, "Pegas Touristik");
            psTour.setInt(14, 245000);
            psTour.executeUpdate();

            int tourId = psTour.getGeneratedKeys().getInt(1);

            psReq.setString(1, "2026-07-03");
            psReq.setString(2, "Морозов Артём Павлович");
            psReq.setString(3, "+7 (999) 888-77-66");
            psReq.setString(4, "morozov.artem@mail.ru");
            psReq.setString(5, "4566 345345");
            psReq.setString(6, "ГУ МВД РОССИИ ПО ВОРОНЕЖСКОЙ ОБЛАСТИ");
            psReq.setString(7, "Пляж Ката Ной, тихий корпус для молодожёнов");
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
