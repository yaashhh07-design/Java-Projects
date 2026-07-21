package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {

    public boolean registerUser(User user) 
    {

        try {

            Connection con = DBConnection.getConnection();

            String check = "SELECT * FROM users WHERE username=? OR email=?";
            PreparedStatement cps = con.prepareStatement(check);
            cps.setString(1, user.getUsername());
            cps.setString(2, user.getEmail());

            ResultSet rs = cps.executeQuery();

            if (rs.next()) 
            {
                return false;
            }

            String sql = "INSERT INTO users(full_name,username,email,phone,gender,address,password) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getGender());
            ps.setString(6, user.getAddress());
            ps.setString(7, user.getPassword());

            int rows = ps.executeUpdate();

            ps.close();
            cps.close();
            con.close();

            return rows > 0;

        } 
        
        catch (Exception e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public boolean loginUser(String username, String password) 
    {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean found = rs.next();

            rs.close();
            ps.close();
            con.close();

            return found;

        } 
        
        catch (Exception e) 
        {
            e.printStackTrace();
        }

        return false;
    }
}