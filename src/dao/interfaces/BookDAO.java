/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao.interfaces;

import java.util.List;
import model.Book;

/**
 *
 * @author Lenovo
 */
public interface BookDAO {

    public void insert(Book book);

    public void update(Book book);

    public void delete(String title);

    public List<Book> getAllBooks();

    public List<Book> searchBook(String keyword);
}
