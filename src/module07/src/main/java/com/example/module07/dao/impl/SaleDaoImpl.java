package com.example.module07.dao.impl;

import com.example.module07.config.DatabaseConnection;
import com.example.module07.dao.SaleDao;
import com.example.module07.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class SaleDaoImpl implements SaleDao {


    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (quantity,total_price,sale_date, customer_id, book_id) VALUES (?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, sale.getQuantity());
            ps.setDouble(2, sale.getTotal_price());
            ps.setDate(3, sale.getSale_date());
            ps.setInt(4, sale.getCustomer_id());
            ps.setInt(5, sale.getBook_id());
            ps.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT * FROM sales";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_price"),
                        rs.getDate("sale_date"),
                        rs.getInt("customer_id"),
                        rs.getInt("book_id")
                ));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales SET quantity=?, total_price=?, sale_date=?, customer_id=?, book_id=? WHERE sale_id=?";

        try (Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){


            ps.setInt(1, sale.getQuantity());
            ps.setDouble(2, sale.getTotal_price());
            ps.setDate(3, sale.getSale_date());
            ps.setInt(4, sale.getCustomer_id());
            ps.setInt(5, sale.getBook_id());
            ps.setInt(6, sale.getSale_id());
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void deleteSale(int saleId) {
        String query = "DELETE FROM sales WHERE sale_id=?";

        try (Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, saleId);
            ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
