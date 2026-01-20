package org.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@WebServlet("/do-purchase")
public class MainServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Map<Integer, Product> catalog = (ConcurrentHashMap<Integer, Product>) getServletContext().getAttribute("catalog");
        HttpSession session = request.getSession();
        List<Product> cart = (List<Product>) session.getAttribute("cart");

        if(cart == null){
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        Integer productID = Integer.parseInt(request.getParameter("product_id"));
        Product selectedProduct = catalog.get(productID);

        synchronized(selectedProduct){
            if(selectedProduct.getQuantity() > 0){
                cart.add(new Product(selectedProduct.getId(), selectedProduct.getName(),
                        selectedProduct.getPrice(), 1));

                selectedProduct.setQuantity(selectedProduct.getQuantity()-1);
                request.setAttribute("message", "Товар успешно добавлен в корзину.");
            } else{
                request.setAttribute("message", "Товар отсутствует на складе!");
            }
        }

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        processRequest(request, response);
    }
}
