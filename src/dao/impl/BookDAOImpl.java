/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import dao.interfaces.BookDAO;
import model.Book;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;
import config.DatabaseConfig;

/**
 *
 * @author Lenovo
 */
public class BookDAOImpl implements BookDAO {

    @Override
    public void insert(Book book) {
        String sql = "INSERT INTO books(title, author, available, categoryId) VALUES(?,?,?,?)";
        try {
            Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getAvailable());
            ps.setInt(4, book.getCategoryId());

            ps.executeUpdate();

        } catch (SQLException e) {
        }
    }

    @Override
    public void update(Book book) {
        String sql = "UPDATE books SET title=?, author=?, available=?, categoryId=? WHERE id=?";
        try {
            Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getAvailable());
            ps.setInt(4, book.getCategoryId());
            ps.setInt(5, book.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
        }
    }

    @Override
    public void delete(String title) {

        String sql = "DELETE FROM books WHERE title=?";

        try {

            Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, title);
            ps.executeUpdate();

        } catch (SQLException e) {
        }
    }

    @Override
    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try {

            Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailable(rs.getInt("available"));
                book.setCategoryId(rs.getInt("categoryId"));

                list.add(book);
            }

        } catch (SQLException e) {
        }

        return list;
    }

    @Override
    public List<Book> searchBook(String keyword) {

        List<Book> list = new ArrayList<>();

        String sql = "SELECT * FROM books WHERE title LIKE ?";

        try {

            Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailable(rs.getInt("available"));
                book.setCategoryId(rs.getInt("categoryId"));

                list.add(book);
            }

        } catch (SQLException e) {
        }

        return list;
    }

}
