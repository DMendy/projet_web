package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ActionDebut implements Action {

    public String execute(HttpServletRequest request, HttpServletResponse response){
        return "/Login.jsp";
    };
}