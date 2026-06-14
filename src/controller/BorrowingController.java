/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.impl.BorrowingDAOImpl;
import java.util.List;
import model.Borrowing;
import model.BorrowingDTO;

/**
 *
 * @author Lenovo
 */
public class BorrowingController {

    BorrowingDAOImpl borrowingImpl;

    public BorrowingController() {
        borrowingImpl = new BorrowingDAOImpl();
    }

    public List<BorrowingDTO> getAll(String keyword) {
        if (keyword.equals("all")) {
            return borrowingImpl.getAll();
        }
        return borrowingImpl.getAllByNameOrTitle(keyword);
    }

    public List<BorrowingDTO> getUnreturnBook() {
        return borrowingImpl.getUnreturn();
    }

    public List<BorrowingDTO> getUnreturnBookByName(String name) {
        return borrowingImpl.getBorrowing(name);
    }

    public boolean borrow(Borrowing borrow) {
        return borrowingImpl.insert(borrow);
    }

    public void updateOverdueBorrowing() {
        borrowingImpl.updateOverdue();
    }

    public boolean returnBook(int borrowingId, int bookId, double fine) {
        return borrowingImpl.returnBook(borrowingId, bookId, fine);
    }

    public boolean deleteBorrowing(int borrowingId) {
        return borrowingImpl.delete(borrowingId);
    }
}
