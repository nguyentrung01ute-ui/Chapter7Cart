package com.cart.chapter7cart.controller;
import com.cart.chapter7cart.dao.ProductIO;
import com.cart.chapter7cart.model.Cart;
import com.cart.chapter7cart.model.LineItem;
import com.cart.chapter7cart.model.Product;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        setCurrentYear(request);

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "shop";
        }

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/products.txt");

        if ("shop".equals(action)) {
            List<Product> products = ProductIO.getProducts(path);
            request.setAttribute("products", products);
            sc.getRequestDispatcher("/shop.jsp").forward(request, response);
        } else if ("view".equals(action)) {
            sc.getRequestDispatcher("/cart.jsp").forward(request, response);
        } else if ("add".equals(action)) {
            // Hỗ trợ thêm nhanh nếu gọi qua link GET kiểu cart?action=add&productCode=8601
            handleAdd(request, path);
            response.sendRedirect(request.getContextPath() + "/cart?action=view");
        } else {
            response.sendRedirect(request.getContextPath() + "/cart?action=shop");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        setCurrentYear(request);

        String action = request.getParameter("action");
        if (action == null) {
            action = "shop";
        }

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/products.txt");

        if ("shop".equals(action)) {
            response.sendRedirect(request.getContextPath() + "/cart?action=shop");
        } else if ("add".equals(action)) {
            handleAdd(request, path);
            response.sendRedirect(request.getContextPath() + "/cart?action=view");
        } else if ("update".equals(action)) {
            handleUpdate(request);
            response.sendRedirect(request.getContextPath() + "/cart?action=view");
        } else if ("remove".equals(action)) {
            handleRemove(request);
            response.sendRedirect(request.getContextPath() + "/cart?action=view");
        } else if ("checkout".equals(action)) {
            handleCheckout(request, response, sc);
        } else {
            response.sendRedirect(request.getContextPath() + "/cart?action=shop");
        }
    }

    private void handleAdd(HttpServletRequest request, String path) {
        String productCode = request.getParameter("productCode");
        Product product = ProductIO.getProduct(productCode, path);
        if (product == null) {
            return;
        }

        HttpSession session = request.getSession();
        // Đồng bộ trên Session ID đã intern() để an toàn khi user mở nhiều tab (Slide 15-16)
        final Object lock = session.getId().intern();
        synchronized (lock) {
            Cart cart = getOrCreateCart(session);
            LineItem item = new LineItem();
            item.setProduct(product);
            item.setQuantity(1);
            cart.addItem(item);
            session.setAttribute("cart", cart);
        }
    }

    private void handleUpdate(HttpServletRequest request) {
        String productCode = request.getParameter("productCode");
        String quantityStr = request.getParameter("quantity");
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr != null ? quantityStr.trim() : "1");
        } catch (NumberFormatException e) {
            // Nếu người dùng nhập chữ không phải số -> giữ tối thiểu là 1 để không crash
            quantity = 1;
        }

        HttpSession session = request.getSession();
        final Object lock = session.getId().intern();
        synchronized (lock) {
            Cart cart = getOrCreateCart(session);
            cart.updateItem(productCode, quantity);
            session.setAttribute("cart", cart);
        }
    }

    private void handleRemove(HttpServletRequest request) {
        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();
        final Object lock = session.getId().intern();
        synchronized (lock) {
            Cart cart = getOrCreateCart(session);
            cart.removeItem(productCode);
            session.setAttribute("cart", cart);
        }
    }

    private void handleCheckout(HttpServletRequest request, HttpServletResponse response, ServletContext sc)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Cart orderCart;
        final Object lock = session.getId().intern();
        synchronized (lock) {
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null || cart.getItems().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/cart?action=view");
                return;
            }
            orderCart = cart;
            // Xóa giỏ hàng khỏi session sau khi đã xác nhận đặt hàng
            session.removeAttribute("cart");
        }
        // Đẩy sang request scope để checkout.jsp hiển thị tóm tắt hóa đơn vừa đặt
        request.setAttribute("orderCart", orderCart);
        sc.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    private Cart getOrCreateCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
        }
        return cart;
    }

    // Cung cấp ${currentYear} cho /includes/footer.jsp
    private void setCurrentYear(HttpServletRequest request) {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        request.setAttribute("currentYear", currentYear);
    }
}