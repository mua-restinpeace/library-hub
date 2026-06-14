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
public class Borrowing {

    private int id;
    private int bookId;
    private int memberId;
    private LocalDateTime reserveDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    private double overdueFine;
    private String status;

    public Borrowing() {
    }

    public Borrowing(int bookId, int memberId, LocalDateTime reserveDate, LocalDateTime dueDate, LocalDateTime returnDate, double overdueFine, String status) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.reserveDate = reserveDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.overdueFine = overdueFine;
        this.status = status;
    }

    public Borrowing(int id, int bookId, int memberId, LocalDateTime reserveDate, LocalDateTime dueDate, LocalDateTime returnDate, double overdueFine, String status) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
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

    /**
     * @return the memberId
     */
    public int getMemberId() {
        return memberId;
    }

    /**
     * @param memberId the memberId to set
     */
    public void setMemberId(int memberId) {
        this.memberId = memberId;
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

}
