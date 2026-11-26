package com.cart.chapter7cart.controller;

import com.cart.chapter7cart.dao.ProductIO;
import com.cart.chapter7cart.dao.UserIO;
import com.cart.chapter7cart.model.Product;
import com.cart.chapter7cart.model.User;
import com.cart.chapter7cart.util.CookieUtil;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.Set;

public class DownloadServlet extends HttpServlet {

    private static final Set<String> VALID_CODES = Set.of("8601", "pf01", "pf02", "jr01");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        request.setAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/download_index.jsp";
        if (action.equals("viewAlbums")) {
            url = "/download_index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        request.setAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));

        String action = request.getParameter("action");
        String url = "/download_index.jsp";
        if ("registerUser".equals(action)) {
            url = registerUser(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String checkUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String productCode = request.getParameter("productCode");
        if (productCode == null || !VALID_CODES.contains(productCode)) {
            productCode = "8601";
        }

        HttpSession session = request.getSession();
        ServletContext sc = getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        session.setAttribute("product", product);
        session.setAttribute("productCode", productCode);

        User user = (User) session.getAttribute("user");

        String url;
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "emailCookie");

            if (emailAddress == null || emailAddress.isEmpty()) {
                url = "/register.jsp";
            } else {
                String path = sc.getRealPath("/WEB-INF/EmailList.txt");
                user = UserIO.getUser(emailAddress, path);
                if (user == null) {
                    user = new User("", "", emailAddress);
                }
                session.setAttribute("user", user);
                url = "/" + productCode + "_download.jsp";
            }
        } else {
            url = "/" + productCode + "_download.jsp";
        }
        return url;
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User(
                firstName != null ? firstName.trim() : "",
                lastName != null ? lastName.trim() : "",
                email != null ? email.trim() : ""
        );

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        if (user.getEmail().isEmpty() || user.getFirstName().isEmpty() || user.getLastName().isEmpty()) {
            request.setAttribute("message", "Please fill out all three text boxes.");
            return "/register.jsp";
        }

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        int twoYears = 60 * 60 * 24 * 365 * 2;
        addSafeCookie(response, "emailCookie", user.getEmail(), twoYears);
        addSafeCookie(response, "firstNameCookie", user.getFirstName(), twoYears);

        Product product = (Product) session.getAttribute("product");
        String productCode = product != null ? product.getCode() : (String) session.getAttribute("productCode");
        if (productCode == null || !VALID_CODES.contains(productCode)) {
            productCode = "8601";
        }
        return "/" + productCode + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (!"JSESSIONID".equalsIgnoreCase(cookie.getName())) {
                    cookie.setMaxAge(0);
                    cookie.setPath("/");
                    response.addCookie(cookie);
                }
            }
        }
        request.getSession().removeAttribute("user");
        return "/delete_cookies.jsp";
    }

    private void addSafeCookie(HttpServletResponse response, String name, String value, int maxAge) {
        try {
            Cookie c = new Cookie(name, value);
            c.setMaxAge(maxAge);
            c.setPath("/");
            response.addCookie(c);
        } catch (IllegalArgumentException ex) {
            Cookie c = new Cookie(name, URLEncoder.encode(value, StandardCharsets.UTF_8));
            c.setMaxAge(maxAge);
            c.setPath("/");
            response.addCookie(c);
        }
    }
}
