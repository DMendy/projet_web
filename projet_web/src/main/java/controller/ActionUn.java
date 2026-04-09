package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.UserBean;

public class ActionUn implements Action {

    public String execute(HttpServletRequest request, HttpServletResponse response){
        return "Page1.jsp";
    };
}