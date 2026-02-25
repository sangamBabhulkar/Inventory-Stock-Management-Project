package pages;


import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import pojos.Product;
import dao.ProductDaoImpl;

import java.io.IOException;

 
public class AddProductServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String productName = request.getParameter("productName");
            double price = Double.parseDouble(request.getParameter("price"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            Product product = new Product(productName, price, quantity);

            ProductDaoImpl dao = new ProductDaoImpl();
            dao.addProduct(product);

            response.getWriter().println("Product Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error adding product");
        }
    }
}
