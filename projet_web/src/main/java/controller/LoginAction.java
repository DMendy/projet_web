package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.UserBean;

public class LoginAction implements Action{

    public String execute(HttpServletRequest request, HttpServletResponse response){



        String login = request.getParameter("login");
        String password = request.getParameter("password");

        if ("admin".equals(login) && "1234".equals(password)) {

            UserBean user = new UserBean();
            user.setLogin(login);
            user.setAttribut2("Valeur 2");
            user.setAttribut3("Valeur 3");

            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            return "Page1.jsp";

        } else {
            return"Erreur.jsp";
        }
    }
}