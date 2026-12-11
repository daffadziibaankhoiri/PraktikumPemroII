package com.example.module07.model;

import java.sql.Date;

public class Sale {
    private int sale_id;
    private int quantity;
    private double total_price;
    private Date sale_date;
    private int customer_id;
    private int book_id;

    public Sale() {}

    public Sale(int sale_id, int quantity, double total_price, Date sale_date, int customer_id, int book_id) {
        this.sale_id = sale_id;
        this.quantity = quantity;
        this.total_price = total_price;
        this.sale_date = sale_date;
        this.customer_id = customer_id;
        this.book_id = book_id;
    }

    public int getSale_id() {
        return sale_id;
    }

    public void setSale_id(int sale_id) {
        this.sale_id = sale_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal_price() {
        return total_price;
    }

    public void setTotal_price(double total_price) {
        this.total_price = total_price;
    }

    public Date getSale_date() {
        return sale_date;
    }

    public void setSale_date(Date sale_date) {
        this.sale_date = sale_date;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getBook_id() {
        return book_id;
    }

    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }
}
