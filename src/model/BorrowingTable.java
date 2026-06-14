/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.BorrowingDTO;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class BorrowingTable extends AbstractTableModel{
    
    List<BorrowingDTO> borrowingList;
    
    public BorrowingTable(List<BorrowingDTO> borrowingList){
        this.borrowingList = borrowingList;
    }

    @Override
    public int getRowCount() {
        return borrowingList.size();
    }

    @Override
    public int getColumnCount() {
        return 9;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return borrowingList.get(rowIndex).getId();
            case 1:
                return borrowingList.get(rowIndex).getMemberName();
            case 2:
                return borrowingList.get(rowIndex).getBookTitle();
            case 3:
                return borrowingList.get(rowIndex).getCategoryName();
            case 4:
                return borrowingList.get(rowIndex).getReserveDate();
            case 5:
                return borrowingList.get(rowIndex).getDueDate();
            case 6:
                return borrowingList.get(rowIndex).getReturnDate();
            case 7:
                return borrowingList.get(rowIndex).getOverdueFine();
            case 8:
                return borrowingList.get(rowIndex).getStatus();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "ID";
            case 1:
                return "Member Name";
            case 2:
                return "Book Title";
            case 3:
                return "Category";
            case 4:
                return "Reserve Date";
            case 5:
                return "Due Date";
            case 6:
                return "Return Date";
            case 7:
                return "Overdue Fine";
            case 8:
                return "Status";
            default:
                throw new AssertionError();
        }
    }
    
    
    
}
