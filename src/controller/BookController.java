/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.impl.BookDAOImpl;
import java.util.List;
import model.Book;

/**
 *
 * @author Lenovo
 */
public class BookController {

    private final BookDAOImpl dao;

    public BookController() {
        dao = new BookDAOImpl();
    }

    public void insert(Book book){
        dao.insert(book);
    }

    public void update(Book book){
        dao.update(book);
    }

    public void delete(String title){
        dao.delete(title);
    }

    public List<Book> getAllBooks(){
        return dao.getAllBooks();
    }

    public List<Book> searchBook(String keyword){
        return dao.searchBook(keyword);
    }

}
