package dao;
import model.Movie;
import util.DBConnection;
import java.sql.*;

public class MovieDAO {
    public boolean isMovieExists(String title, String language) {
        String sql = "SELECT COUNT(*) FROM movies WHERE title = ? AND language = ?";
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            pst = con.prepareStatement(sql);
            pst.setString(1, title);
            pst.setString(2, language);
            rs = pst.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // close resources
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.close(); } catch (SQLException ignored) {}
        }
        return false;
    }

    // add movie and return generated id (or -1 on failure)
    public int addMovie(Movie movie) {
        String sql = "INSERT INTO movies (title, language, duration_min, certification) VALUES (?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet generatedKeys = null;
        try {
            con = DBConnection.getConnection();
            pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, movie.getTitle());
            pst.setString(2, movie.getLanguage());
            pst.setInt(3, movie.getDurationMin());
            pst.setString(4, movie.getCertification());

            int rows = pst.executeUpdate();
            if (rows == 0) {
                System.out.println("Insert failed, no rows affected.");
                return -1;
            }

            generatedKeys = pst.getGeneratedKeys();
            if (generatedKeys.next()) {
                int id = generatedKeys.getInt(1);
                movie.setId(id);
                return id;
            } else {
                System.out.println("Insert succeeded but no ID obtained.");
                return -1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        } finally {
            try { if (generatedKeys != null) generatedKeys.close(); } catch (SQLException ignored) {}
            try { if (pst != null) pst.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.close(); } catch (SQLException ignored) {}
        }
    }

    // optional helper: list all movies (for selection)
    public void listAllMovies() {
        String sql = "SELECT id, title, language, duration_min, certification FROM movies";
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = DBConnection.getConnection();
            st = con.createStatement();
            rs = st.executeQuery(sql);
            System.out.println("Movies:");
            while (rs.next()) {
                System.out.printf("%d) %s (%s) - %dmin - %s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("language"),
                        rs.getInt("duration_min"),
                        rs.getString("certification"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (st != null) st.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.close(); } catch (SQLException ignored) {}
        }
    }
}







