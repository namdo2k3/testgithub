package com.example.DonHang.controller;

import com.example.DonHang.model.DonHang;
import com.example.DonHang.model.MonAn;
import com.example.DonHang.repo.DonHangRepository;
import com.example.DonHang.repo.MonAnRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "ServletDonHang", value = {"/ServletDonHang"
    ,"/don-hang/hien-thi"
    ,"/don-hang/view-update"
    ,"/don-hang/them"
    ,"/don-hang/sua"
    ,"/don-hang/xoa"
})
public class ServletDonHang extends HttpServlet {
    DonHangRepository donHangRepository = new DonHangRepository();
    MonAnRepository monAnRepository = new MonAnRepository();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String uri = request.getRequestURI();
if(uri.contains("/don-hang/hien-thi")) {
    hienThi(request,response);
}else if(uri.contains("/don-hang/view-update")) {
    viewUpdate(request,response);
}else if(uri.contains("/don-hang/xoa")) {
    xoa(request,response);
}
    }

    private void xoa(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        donHangRepository.donHangXoa(id);
        request.setAttribute("listDonHang", donHangRepository.getAll());
        request.setAttribute("listMonAn", monAnRepository.getAll());
        response.sendRedirect("/don-hang/hien-thi");
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        request.setAttribute("dh",donHangRepository.GetById(id));
        request.setAttribute("listDonHang", donHangRepository.getAll());
        request.setAttribute("listMonAn", monAnRepository.getAll());
        request.getRequestDispatcher("/b2/view-update.jsp").forward(request,response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listDonHang", donHangRepository.getAll());
        request.setAttribute("listMonAn", monAnRepository.getAll());
        request.getRequestDispatcher("/b2/hien-thi.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if(uri.contains("/don-hang/them")) {
            them(request,response);
        }else if(uri.contains("/don-hang/sua")) {
            sua(request,response);
        }
    }

    private void sua(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        String khachHang = request.getParameter("khachHang");
        Integer soLuong = Integer.valueOf(request.getParameter("soLuong"));
        Boolean daGiao = Boolean.valueOf(request.getParameter("daGiao"));
        Integer idMonAn = Integer.valueOf(request.getParameter("idMonAn"));
        MonAn monAn = monAnRepository.GetById(idMonAn);
        DonHang donHang = new DonHang(id,khachHang,soLuong,daGiao,monAn);
        donHangRepository.donHangSua(donHang);
        response.sendRedirect("/don-hang/hien-thi");
    }

    private void them(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String khachHang = request.getParameter("khachHang");
        Integer soLuong = Integer.valueOf(request.getParameter("soLuong"));
        Boolean daGiao = Boolean.valueOf(request.getParameter("daGiao"));
        Integer idMonAn = Integer.valueOf(request.getParameter("idMonAn"));
        MonAn monAn = monAnRepository.GetById(idMonAn);
        DonHang donHang = new DonHang(null,khachHang,soLuong,daGiao,monAn);
        donHangRepository.donHangThem(donHang);
        response.sendRedirect("/don-hang/hien-thi");
    }
}
