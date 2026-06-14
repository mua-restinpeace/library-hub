/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lenovo
 */
public class MemberTable extends AbstractTableModel {

    List<Member> members;

    public MemberTable(List<Member> members) {
        this.members = members;
    }

    @Override
    public int getRowCount() {
        return members.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return switch (columnIndex) {
            case 0 ->
                members.get(rowIndex).getId();
            case 1 ->
                members.get(rowIndex).getName();
            case 2 ->
                members.get(rowIndex).getAddress();
            case 3 ->
                members.get(rowIndex).getPhoneNumber();
            default ->
                null;
        };
    }

    @Override
    public String getColumnName(int column) {
        return switch (column) {
            case 0 ->
                "ID";
            case 1 ->
                "Nama";
            case 2 ->
                "Alamat";
            case 3 ->
                "Nomor Telepon";
            default ->
                null;
        };
    }
}
