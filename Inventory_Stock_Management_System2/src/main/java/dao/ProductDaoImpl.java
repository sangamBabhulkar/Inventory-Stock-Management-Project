package dao;

import pojos.Product;
import utility.DBUtility;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProductDaoImpl implements IProductDao {

    private static final String INSERT_PRODUCT =
        "INSERT INTO products (product_name, price, quantity) VALUES (?, ?, ?)";

    @Override
    public void addProduct(Product product) throws Exception {

        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_PRODUCT)) {

            ps.setString(1, product.getProductName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());

            ps.executeUpdate();
        }
    }
}
