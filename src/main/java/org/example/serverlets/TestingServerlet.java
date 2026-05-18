package org.example.serverlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/testing1")
public class TestingServerlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse res){

        String Header = request.getParameter("Param1");

        System.out.println(Header);

    }



}
