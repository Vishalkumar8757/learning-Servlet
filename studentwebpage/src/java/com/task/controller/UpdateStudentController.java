/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.task.controller;

import com.task.bean.StudentBean;
import com.task.dao.StudentDAo;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author visha
 */
public class UpdateStudentController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UpdateStudentController</title>");            
            out.println("</head>");
            out.println("<body>");
             
            //step1: Fetch data
            int sid=Integer.parseInt(request.getParameter("sid"));
            
            int p=Integer.parseInt(request.getParameter("p"));
            int c=Integer.parseInt(request.getParameter("c"));
            int m=Integer.parseInt(request.getParameter("m"));
            int h=Integer.parseInt(request.getParameter("h"));
            int e=Integer.parseInt(request.getParameter("e"));
            String name=request.getParameter("name");
            String enroll=request.getParameter("enroll");
            //step2: Create StudentBean Object
            StudentBean sb=new StudentBean();
            sb.setSid(sid);
            sb.setName(name);
            sb.setEnroll(enroll);
            sb.setP(p);
            sb.setC(c);
            sb.setM(m);
            sb.setH(h);
            sb.setE(e);
            //step4: Create DAO Object
            StudentDAo sd=new StudentDAo();
            //step5: call
            int r=sd.updateStudent(sb);
            if(r>0){
                response.sendRedirect("ViewStudent");
                out.println("<h1><font color='green'>Student Added Success</font></h1>"); 
            }else{
                   out.println("<h1><font color='red'>StudentNot Added</font></h1>"); 
            }
           
            
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
