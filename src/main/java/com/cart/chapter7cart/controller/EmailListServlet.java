package com.cart.chapter7cart.controller;

import com.cart.chapter7cart.dao.UserIO;
import com.cart.chapter7cart.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();

        // Exercise 8-1 Step 5: Store current date in request scope
        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);
        request.setAttribute("currentYear", Calendar.getInstance().get(Calendar.YEAR));

        // Exercise 8-1 Step 5: Retrieve users list and store in session scope
        String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
        ArrayList<User> users = UserIO.getUsers(path);
        session.setAttribute("users", users);

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String url = "/index.jsp";
        if (action.equals("join")) {
            url = "/index.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User(
                    firstName != null ? firstName.trim() : "",
                    lastName != null ? lastName.trim() : "",
                    email != null ? email.trim() : ""
            );
            session.setAttribute("user", user);

            String message;
            if (user.getFirstName().isEmpty()
                    || user.getLastName().isEmpty()
                    || user.getEmail().isEmpty()) {
                message = "Please fill out all three text boxes.";
                url = "/index.jsp";
            } else {
                message = "";
                UserIO.add(user, path);
                users = UserIO.getUsers(path);
                session.setAttribute("users", users);
                url = "/thanks.jsp";
            }
            request.setAttribute("message", message);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
