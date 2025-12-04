package dao;

import model.Show;
import util.DBConnection;

import java.sql.*;

public class ShowDAO {
    public boolean isShowConflit(int auditoriumId, Timestamp newStart, Timestamp newEnd) {
        String sql = "SELECT COUNT(*) FROM shows" +
                "WHERE auditorium_id=?" +
                "AND(show_time < ? AND end_tiime > ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, auditoriumId);
            pst.setTimestamp(2, newEnd);
            pst.setTimestamp(3, newStart);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e){
        e.printStackTrace();
    }
    return false;
}
public int addShow(Show s){
        String sql="INSERT INTO shows("movie_id,auditorium_id,show_time,end_time) VALUES(?,?,?,?)";
            Connection con=null;
            preparedStatements pst=null;
            ResultSet keys=nul;


    try {
        con = DBConnection.getConnection();
        pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, s.getMovieId());
        pst.setInt(2, s.getAuditoriumId());
        pst.setTimestamp(3, s.getShowTime());
        pst.setTimestamp(4, s.getEndTime());

        pst.executeUpdate();
        keys = pst.getGeneratedKeys();
        if (keys.next()) return keys.getInt(1);

    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        try {
            if (keys != null) keys.close();
        } catch (Exception ignored) {
        }
        try {
            if (pst != null) pst.close();
        } catch (Exception ignored) {
        }
        try {
            if (con != null) con.close();
        } catch (Exception ignored) {
        }
    }
    return -1;
    }
public void createShowSeats(int showId,int auditoriumId){
        String sql="INSERT INTO show_seats(show_id, seat_id, status, price) " +
                "SELECT ?, id, 'AVAILABLE', 150 FROM seats WHERE auditorium_id = ?";
        try(Connection con= DBConnection.getconnection();
        PreparedStatement pst=con.prepareStatement(sql)){
            pst.setInt(1,  );
        }

}

}

