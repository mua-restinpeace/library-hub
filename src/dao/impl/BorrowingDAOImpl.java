/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import dao.interfaces.BorrowingDAO;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import model.Borrowing;
import config.DatabaseConfig;
import model.BorrowingDTO;

/**
 *
 * @author Lenovo
 */
public class BorrowingDAOImpl implements BorrowingDAO {

    Connection conn;

    public BorrowingDAOImpl() {
        conn = DatabaseConfig.getConnection();
    }

    @Override
    public List<BorrowingDTO> getAll() {
        List<BorrowingDTO> borrowingList = new ArrayList<BorrowingDTO>();
        try {
            String sql = "select br.*, m.name as memberName, b.id as bookId, b.title, c.name as categoryName "
                    + "from borrowings br "
                    + "join members m on br.memberId = m.id "
                    + "join books b on br.bookId = b.id "
                    + "join categories c on b.categoryId = c.id "
                    + "order by br.return_date desc";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                BorrowingDTO borrowing = new BorrowingDTO();
                borrowing.setId(rs.getInt("id"));
                borrowing.setMemberName(rs.getString("memberName"));
                borrowing.setBookId(rs.getInt("bookId"));
                borrowing.setBookTitle(rs.getString("title"));
                borrowing.setCategoryName(rs.getString("categoryName"));
                borrowing.setReserveDate(rs.getTimestamp("reserve_date").toLocalDateTime());
                borrowing.setDueDate(rs.getTimestamp("due_date").toLocalDateTime());

                Timestamp returnDate = rs.getTimestamp("return_date");
                borrowing.setReturnDate(returnDate != null ? returnDate.toLocalDateTime() : null);
                borrowing.setOverdueFine(rs.getDouble("overdue_fine"));
                borrowing.setStatus(rs.getString("status"));

                borrowingList.add(borrowing);
            }
        } catch (Exception e) {
            System.err.println("borrowing getAll error: " + e);
        }
        return borrowingList;
    }

    @Override
    public List<BorrowingDTO> getAllByNameOrTitle(String keyword) {
        List<BorrowingDTO> borrowingList = new ArrayList<BorrowingDTO>();
        try {
            String sql = "select br.*, m.name as memberName, b.id as bookId, b.title, c.name as categoryName "
                    + "from borrowings br "
                    + "join members m on br.memberId = m.id "
                    + "join books b on br.bookId = b.id "
                    + "join categories c on b.categoryId = c.id "
                    + "where m.name like ? or b.title like ?"
                    + "order by br.return_date desc ";
            PreparedStatement ps = conn.prepareStatement(sql);
            sql = sql + " where m.name like ? or b.title like ?";
            ps.setString(1, "%"+keyword+"%");
            ps.setString(2, "%"+keyword+"%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                BorrowingDTO borrowing = new BorrowingDTO();
                borrowing.setId(rs.getInt("id"));
                borrowing.setMemberName(rs.getString("memberName"));
                borrowing.setBookId(rs.getInt("bookId"));
                borrowing.setBookTitle(rs.getString("title"));
                borrowing.setCategoryName(rs.getString("categoryName"));
                borrowing.setReserveDate(rs.getTimestamp("reserve_date").toLocalDateTime());
                borrowing.setDueDate(rs.getTimestamp("due_date").toLocalDateTime());

                Timestamp returnDate = rs.getTimestamp("return_date");
                borrowing.setReturnDate(returnDate != null ? returnDate.toLocalDateTime() : null);
                borrowing.setOverdueFine(rs.getDouble("overdue_fine"));
                borrowing.setStatus(rs.getString("status"));

                borrowingList.add(borrowing);
            }
        } catch (Exception e) {
            System.err.println("borrowing getAll error: " + e);
        }
        return borrowingList;
    }

    @Override
    public boolean insert(Borrowing borrowing) {
        try {
            conn.setAutoCommit(false);

            String insertSql = "insert into borrowings(bookId, memberId, due_date, status) values (?, ?, ?, 'borrowed')";
            PreparedStatement insertPs = conn.prepareStatement(insertSql);
            insertPs.setString(1, Integer.toString(borrowing.getBookId()));
            insertPs.setString(2, Integer.toString(borrowing.getMemberId()));
            insertPs.setTimestamp(3, Timestamp.valueOf(borrowing.getDueDate()));
            insertPs.executeUpdate();

            String updateSql = "update books set available = available - 1 where id = ? and available > 0";
            PreparedStatement updatePs = conn.prepareStatement(updateSql);
            updatePs.setInt(1, borrowing.getBookId());
            int rows = updatePs.executeUpdate();

            if (rows == 0) {
                conn.rollback();
                System.err.println("borrow failed: book not available");
                return false;
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.err.println("Transaction rollback: " + e);
            } catch (Exception rollBackE) {
                System.err.println("Failed to rollback transaction: " + rollBackE);
            }
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.getLogger(BorrowingDAOImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    @Override
    public void updateOverdue() {
        try {
            String sql = "update borrowings set status = 'overdue' where status = 'borrowed' and due_date < NOW()";
            Statement st = conn.createStatement();
            int rows = st.executeUpdate(sql);
            System.out.println("borrowing status updated: " + rows + " affected");
        } catch (Exception e) {
            System.err.println("update overdue error: " + e);
        }
    }

    @Override
    public List<BorrowingDTO> getUnreturn() {
        List<BorrowingDTO> borrowingList = new ArrayList<BorrowingDTO>();
        try {
            String sql = "select br.*, m.name as memberName, b.id as bookId, b.title as bookTitle, c.name as categoryName "
                    + "from borrowings br "
                    + "join members m on br.memberId = m.id "
                    + "join books b on br.bookId = b.id "
                    + "join categories c on b.categoryId = c.id "
                    + "where status in ('overdue', 'borrowed')";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                BorrowingDTO borrowing = new BorrowingDTO();
                borrowing.setId(rs.getInt("id"));
                borrowing.setMemberName(rs.getString("memberName"));
                borrowing.setBookId(rs.getInt("bookId"));
                borrowing.setBookTitle(rs.getString("bookTitle"));
                borrowing.setCategoryName(rs.getString("categoryName"));
                borrowing.setReserveDate(rs.getTimestamp("reserve_date").toLocalDateTime());
                borrowing.setDueDate(rs.getTimestamp("due_date").toLocalDateTime());

                Timestamp returnDate = rs.getTimestamp("return_date");
                borrowing.setReturnDate(returnDate != null ? returnDate.toLocalDateTime() : null);
                borrowing.setOverdueFine(rs.getDouble("overdue_fine"));
                borrowing.setStatus(rs.getString("status"));

                borrowingList.add(borrowing);
            }
        } catch (Exception e) {
            System.err.println("getUnreturn borrowing error: " + e);
        }
        return borrowingList;
    }

    @Override
    public List<BorrowingDTO> getBorrowing(String name) {
        List<BorrowingDTO> borrowingList = new ArrayList<BorrowingDTO>();
        try {
            String sql = "select br.*, m.name as memberName, b.id as bookId, b.title as bookTitle, c.name as categoryName "
                    + "from borrowings br "
                    + "join members m on br.memberId = m.id "
                    + "join books b on br.bookId = b.id "
                    + "join categories c on b.categoryId = c.id "
                    + "where br.status in ('borrowed', 'overdue') and m.name like ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BorrowingDTO borrowing = new BorrowingDTO();
                borrowing.setId(rs.getInt("id"));
                borrowing.setMemberName(rs.getString("memberName"));
                borrowing.setBookId(rs.getInt("bookId"));
                borrowing.setBookTitle(rs.getString("bookTitle"));
                borrowing.setCategoryName(rs.getString("categoryName"));
                borrowing.setReserveDate(rs.getTimestamp("reserve_date").toLocalDateTime());
                borrowing.setDueDate(rs.getTimestamp("due_date").toLocalDateTime());

                Timestamp returnDate = rs.getTimestamp("return_date");
                borrowing.setReturnDate(returnDate != null ? returnDate.toLocalDateTime() : null);
                borrowing.setOverdueFine(rs.getDouble("overdue_fine"));
                borrowing.setStatus(rs.getString("status"));

                borrowingList.add(borrowing);
            }
        } catch (Exception e) {
            System.err.println("getBorrowing error: " + e);
        }
        return borrowingList;
    }

    @Override
    public boolean returnBook(int borrowingId, int bookId, double fine) {
        try {
            conn.setAutoCommit(false);

            String updateBorrowing = "update borrowings set status = 'returned', return_date = NOW(), overdue_fine = ? where id = ?";
            PreparedStatement ps1 = conn.prepareStatement(updateBorrowing);
            ps1.setDouble(1, fine);
            ps1.setInt(2, borrowingId);
            ps1.executeUpdate();

            String udpateBook = "update books set available = available + 1 where id = ?";
            PreparedStatement ps2 = conn.prepareStatement(udpateBook);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.getLogger(BorrowingDAOImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.getLogger(BorrowingDAOImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    @Override
    public boolean delete(int borrowingId) {
        try {
            String sql = "delete from borrowings where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, borrowingId);

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            System.err.println("delete borrowing error: " + e);
            return false;
        }
    }

}
