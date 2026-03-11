package com.example.demoAjax;

import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "ServletDemoAjax", value = {"/ServletDemoAjax"
    ,"/hien-thi"
    ,"/api/list"
})
public class ServletDemoAjax extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
if(uri.contains("hien-thi")) {
    hienThi(request,response);
}else if(uri.contains("api/list")) {
    getApiList(request,response);
}
    }

    private void getApiList(HttpServletRequest request, HttpServletResponse response) throws IOException {
        SinhVien sv = new SinhVien(1,"Nguyen Van A",true);
        // Chuyen doi object sang json
        Gson gson = new Gson();
        String data = gson.toJson(sv);
        // Ky hieu goi tin tra ve
        response.setContentType("appLication/json");
        // Gui du lieu xuong client
        PrintWriter pw = response.getWriter();
        pw.print(data);
        pw.flush();
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/demoAjax/hien-thi.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
