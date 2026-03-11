package com.example.BacSi2.controller;

import com.example.BacSi2.model.BacSi;
import com.example.BacSi2.model.BenhVien;
import com.example.BacSi2.repository.BacSiRepository;
import com.example.BacSi2.repository.BenhVienRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "ServletBenhVien", value = {"/ServletBenhVien"
    ,"/bac-si/hien-thi"
    ,"/bac-si/view-update"
    ,"/bac-si/xoa"
    ,"/bac-si/them"
    ,"/bac-si/sua"
})
public class ServletBenhVien extends HttpServlet {
    BacSiRepository bacSiRepository = new BacSiRepository();
    BenhVienRepository benhVienRepository = new BenhVienRepository();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
if(uri.contains("/bac-si/hien-thi")) {
    hienThi(request,response);
}else if(uri.contains("/bac-si/view-update")) {
    viewUpdate(request,response);
}else if(uri.contains("/bac-si/xoa")) {
    xoa(request,response);
}
    }

    private void xoa(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        bacSiRepository.xoaBacSi(id);
        response.sendRedirect("/bac-si/hien-thi");
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        BacSi bs = bacSiRepository.getById(id);
        request.setAttribute("bs", bs);
        request.setAttribute("listBacSi", bacSiRepository.getAll());
        request.setAttribute("listBenhVien", benhVienRepository.getAll());
        request.getRequestDispatcher("/b1/view-update.jsp").forward(request,response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listBacSi", bacSiRepository.getAll());
        request.setAttribute("listBenhVien", benhVienRepository.getAll());
        request.getRequestDispatcher("/b1/hien-thi.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
if(uri.contains("/bac-si/them")) {
    them(request,response);
}else if(uri.contains("/bac-si/sua")) {
    sua(request,response);
}
    }

    private void sua(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        String tenBacSi = request.getParameter("tenBacSi");
        Integer tuoi = Integer.valueOf(request.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(request.getParameter("gioiTinh"));

        Integer benhId = Integer.valueOf(request.getParameter("benhId"));
        BenhVien benhVien = benhVienRepository.getById(benhId);

        BacSi bacSi = new BacSi(id,tenBacSi,tuoi,gioiTinh,benhVien);
        bacSiRepository.suaBacSi(bacSi);

        response.sendRedirect("/bac-si/hien-thi");
    }

    private void them(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String tenBacSi = request.getParameter("tenBacSi");
        Integer tuoi = Integer.valueOf(request.getParameter("tuoi"));
        Boolean gioiTinh = Boolean.valueOf(request.getParameter("gioiTinh"));

        Integer benhId = Integer.valueOf(request.getParameter("benhId"));
        BenhVien benhVien = benhVienRepository.getById(benhId);

        BacSi bacSi = new BacSi(null,tenBacSi,tuoi,gioiTinh,benhVien);
        bacSiRepository.themBacSi(bacSi);

        response.sendRedirect("/bac-si/hien-thi");
    }

}
