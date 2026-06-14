/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import config.DatabaseConfig;
import dao.interfaces.CategoryDAO;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import java.sql.*;

/**
 *
 * @author Lenovo
 */
public class CategoryDAOImpl implements CategoryDAO {

    Connection conn;

    public CategoryDAOImpl() {
        conn = DatabaseConfig.getConnection();
    }

    @Override
    public List<Category> getAll() {
        List<Category> categoryList = new ArrayList<Category>();

        try {
            String sql = "select * from categories";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));

                categoryList.add(category);
            }
        } catch (Exception e) {
            System.err.println("category getAll error: " + e);
        }

        return categoryList;
    }

    @Override
    public boolean insert(Category category) {
        try {
            String sql = "insert into categories(name) values(?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, category.getName());

            int rows = ps.executeUpdate();

            return rows > 0;
        } catch (Exception e) {
            System.err.println("categoru insert error: " + e);
            return false;
        }
    }

    @Override
    public List<Category> getCategory(String name) {
        List<Category> categoryList = new ArrayList<Category>();

        try {
            String sql = "select * from categories where name like ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                
                categoryList.add(category);
            }
        } catch (Exception e) {
            System.err.println("getCategory error: " + e);
        }

        return categoryList;
    }

    @Override
    public boolean update(Category category) {
        try {
            String sql = "update categories set name = ? where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, category.getName());
            ps.setString(2, Integer.toString(category.getId()));
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.err.println("category update error: "+e);
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        try {
            String sql = "delete from categories where id = ?";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.err.println("category delete error: "+e);
            return false;
        }
    }

}
