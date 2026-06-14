/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.interfaces;

import java.util.List;
import model.Borrowing;
import model.BorrowingDTO;

/**
 *
 * @author Lenovo
 */
public interface BorrowingDAO {
    public List<BorrowingDTO> getAll();
    public List<BorrowingDTO> getAllByNameOrTitle(String keyword);
    public List<BorrowingDTO> getUnreturn();
    public List<BorrowingDTO> getBorrowing(String name);
    public boolean insert(Borrowing borrowing);
    public void updateOverdue();
    public boolean returnBook(int borrowingId, int bookId, double fine);
    public boolean delete(int borrowingId);
}
