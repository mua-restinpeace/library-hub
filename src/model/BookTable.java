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
public class BookTable extends AbstractTableModel {

    private List<Book> list = new ArrayList<>();

    private final String[] columnNames = {
        "ID",
        "Title",
        "Author",
        "Available",
        "Category ID"
    };

    public void setList(List<Book> list) {
        this.list = list;
        fireTableDataChanged();
    }

    public Book getBook(int row) {
        return list.get(row);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Book book = list.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> book.getId();
            case 1 -> book.getTitle();
            case 2 -> book.getAuthor();
            case 3 -> book.getAvailable();
            case 4 -> book.getCategoryId();
            default -> null;
        };
    }

}
