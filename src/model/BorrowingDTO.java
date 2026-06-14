/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author Lenovo
 */
public class BorrowingDTO {

    private int id;
    private String memberName;
    private String bookTitle;
    private int bookId;
    private String categoryName;
    private LocalDateTime reserveDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    private double overdueFine;
    private String status;

    public BorrowingDTO() {
    }

    public BorrowingDTO(int id, String memberName, String bookTitle, String categoryName, LocalDateTime reserveDate, LocalDateTime returnDate, double overdueFine, String status) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.categoryName = categoryName;
        this.reserveDate = reserveDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.overdueFine = overdueFine;
        this.status = status;
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the memberName
     */
    public String getMemberName() {
        return memberName;
    }

    /**
     * @param memberName the memberName to set
     */
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    /**
     * @return the bookTitle
     */
    public String getBookTitle() {
        return bookTitle;
    }

    /**
     * @param bookTitle the bookTitle to set
     */
    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    /**
     * @return the categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * @param categoryName the categoryName to set
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * @return the reserveDate
     */
    public LocalDateTime getReserveDate() {
        return reserveDate;
    }

    /**
     * @param reserveDate the reserveDate to set
     */
    public void setReserveDate(LocalDateTime reserveDate) {
        this.reserveDate = reserveDate;
    }

    /**
     * @return the dueDate
     */
    public LocalDateTime getDueDate() {
        return dueDate;
    }

    /**
     * @param dueDate the dueDate to set
     */
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * @return the returnDate
     */
    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    /**
     * @param returnDate the returnDate to set
     */
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * @return the overdueFine
     */
    public double getOverdueFine() {
        return overdueFine;
    }

    /**
     * @param overdueFine the overdueFine to set
     */
    public void setOverdueFine(double overdueFine) {
        this.overdueFine = overdueFine;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the bookId
     */
    public int getBookId() {
        return bookId;
    }

    /**
     * @param bookId the bookId to set
     */
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
}
