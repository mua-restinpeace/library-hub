/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import dao.interfaces.MemberDAO;
import model.Member;
import java.sql.*;
import config.DatabaseConfig;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class MemberDAOImpl implements MemberDAO {

    Connection conn;

    public MemberDAOImpl() {
        conn = DatabaseConfig.getConnection();
    }

    @Override
    public void insert(Member member) {
        try {
            String sql = "insert into members(name, address, phone_number) values(?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, member.getName());
            ps.setString(2, member.getAddress());
            ps.setString(3, member.getPhoneNumber());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Member member) {
        try {
            String sql = "UPDATE members SET name =?, address=?, phone_number=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, member.getName());
            ps.setString(2, member.getAddress());
            ps.setString(3, member.getPhoneNumber());
            ps.setInt(4, member.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Member member) {
        try {
            String sql = "DELETE FROM members WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, member.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Member> getAll() {
        List<Member> listMembers = new ArrayList<Member>();

        try {
            String sql = "select * from members";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Member member = new Member();
                member.setId(rs.getInt("id"));
                member.setName(rs.getString("name"));
                member.setAddress(rs.getString("address"));
                member.setPhoneNumber(rs.getString("phone_number"));
                listMembers.add(member);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listMembers;
    }

    @Override
    public List<Member> getMember(String keyword) {
        List<Member> listMembers = new ArrayList<Member>();
        try {
            String sql = "select * from members where name like ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Member member = new Member();
                member.setId(rs.getInt("id"));
                member.setName(rs.getString("name"));
                member.setAddress(rs.getString("address"));
                member.setPhoneNumber(rs.getString("phone_number"));
                listMembers.add(member);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listMembers;
    }
}
