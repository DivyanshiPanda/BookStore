package com.bookstore;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        @SuppressWarnings("unchecked")
        List<Book> books = (List<Book>) getServletContext()
                .getAttribute("bookCatalog");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Book Catalogue</title></head><body>");
        out.println("<h2>Welcome, " + session.getAttribute("username") + "</h2>");
        out.println("<h1>Book Catalogue</h1>");
        out.println("<table border='1'><tr><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>");

        for (Book book : books) {
            out.println("<tr>");
            out.println("<td>" + book.getTitle() + "</td>");
            out.println("<td>" + book.getAuthor() + "</td>");
            out.println("<td>₹" + book.getPrice() + "</td>");
            out.println("<td><form action='cart' method='post'>");
            out.println("<input type='hidden' name='bookId' value='" + book.getId() + "'>");
            out.println("<button type='submit'>Add to Cart</button>");
            out.println("</form></td>");
            out.println("</tr>");
        }

        out.println("</table><p><a href='cart'>View Cart</a> | <a href='logout'>Logout</a></p>");
        out.println("</body></html>");
    }
}
