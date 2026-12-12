package com.example.module07.service;

import com.example.module07.dao.SaleDao;
import com.example.module07.dao.impl.SaleDaoImpl;
import com.example.module07.model.Sale;
import javafx.collections.ObservableList;

public class SaleService {

    public final SaleDao saleDao = new SaleDaoImpl();

    public void addSale(Sale sale) {
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales() {
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale) {
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int salesId) {
        saleDao.deleteSale(salesId);
    }

    public void validateSale(Sale sale) {
        if (sale.getQuantity() <= 0 || sale.getTotal_price() <= 0 || sale.getSale_date() == null || sale.getCustomer_id() <= 0 || sale.getBook_id() <= 0) {
            throw new IllegalArgumentException("All Sale fields must be filled");
        }
    }
}
