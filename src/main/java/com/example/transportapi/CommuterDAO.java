package com.example.transportapi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommuterDAO {

    public List<Commuter> getAllCommuters() throws SQLException {
        List<Commuter> commuters = new ArrayList<>();

        String sql = "SELECT id, name, ticket_balance FROM commuter";
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            commuters.add(new Commuter(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("ticket_balance")
            ));
        }

        rs.close();
        stmt.close();
        conn.close();

        return commuters;
    }
}
