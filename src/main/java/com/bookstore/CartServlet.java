package com.bookstore;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String bookId = request.getParameter("bookId");
        Book book = BookCatalog.getBookById(bookId);

        if (book != null) {
            @SuppressWarnings("unchecked")
            List<Book> cart = (List<Book>) session.getAttribute("cart");

            if (cart == null) {
                cart = new ArrayList<>();
                session.setAttribute("cart", cart);
            }

            cart.add(book);
        }

        response.sendRedirect("cart");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        @SuppressWarnings("unchecked")
        List<Book> cart = (List<Book>) session.getAttribute("cart");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Shopping Cart</title></head><body>");
        out.println("<h1>Your Cart</h1>");

        double total = 0;

        if (cart == null || cart.isEmpty()) {
            out.println("<p>Your cart is empty.</p>");
        } else {
            out.println("<table border='1'><tr><th>Title</th><th>Price</th></tr>");

            for (Book book : cart) {
                out.println("<tr><td>" + book.getTitle() + "</td><td>₹" + book.getPrice() + "</td></tr>");
                total += book.getPrice();
            }

            out.println("</table>");
            out.println("<h3>Total: ₹" + total + "</h3>");
            out.println("<form action='checkout' method='post'><button type='submit'>Checkout</button></form>");
        }

        out.println("<p><a href='catalog'>Continue Shopping</a></p>");
        out.println("</body></html>");
    }
}