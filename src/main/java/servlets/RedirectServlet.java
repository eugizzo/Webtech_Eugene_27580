package servlets;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class RedirectServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get the search query from the input field
        String searchQuery = request.getParameter("searchQuery");
        
        // Encode the search query for URL
        String encodedQuery = URLEncoder.encode(searchQuery != null ? searchQuery : "", StandardCharsets.UTF_8);
        
        // Redirect to Google Search with the query
        String googleUrl = "https://www.google.com/search?q=" + encodedQuery;
        response.sendRedirect(googleUrl);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Redirect GET requests to the redirect page
        response.sendRedirect("redirect.html");
    }
}
