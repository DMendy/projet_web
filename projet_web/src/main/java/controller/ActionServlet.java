package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ActionServlet extends HttpServlet {

    private MaFactory factory;

    @Override
    public void init() throws ServletException {
        factory = new MaFactory();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
        String path = request.getServletPath();

    }

    private void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        if ("/login.perform".equals(path) || "/actionDebut.perform".equals(path)) {
            request.getRequestDispatcher("/Login.jsp").forward(request, response);
            return;
        }

        Action action = factory.getAction(path);
        System.out.println("PATH = " + path);
        System.out.println("ACTION = " + action);

        if (action != null) {
            String nextPage = action.execute(request, response);
            request.getRequestDispatcher(nextPage).forward(request, response);
        } else {
            response.sendRedirect("index.html"); // page par défaut
        }
    }
}