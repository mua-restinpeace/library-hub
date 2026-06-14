/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import javax.swing.table.AbstractTableModel;
import model.Category;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class CategoryTable extends AbstractTableModel {

    List<Category> categoryList;

    public CategoryTable(List<Category> categoryList) {
        this.categoryList = categoryList;
    }

    @Override
    public int getRowCount() {
        return categoryList.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return categoryList.get(rowIndex).getId();
            case 1:
                return categoryList.get(rowIndex).getName();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "ID";
            case 1:
                return "Name";
            default:
                return null;
        }
    }

}
