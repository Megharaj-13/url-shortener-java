import java.sql.*;
import java.util.Scanner;
import java.util.UUID;

public class UrlShortener {

    static final String DB_URL = "jdbc:postgresql://localhost:5432/url_db";
    static final String USER = "postgres";
    static final String PASS = "mvsroman";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);

            System.out.println("Enter URL:");
            String longUrl = sc.nextLine();

            String shortCode = UUID.randomUUID().toString().substring(0,6);

            String sql = "INSERT INTO urls(short_code,long_url) VALUES (?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, shortCode);
            ps.setString(2, longUrl);

            ps.executeUpdate();

            System.out.println("Short URL: http://short.ly/" + shortCode);

            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
