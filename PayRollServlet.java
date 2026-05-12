/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.lab.controller;

import com.lab.bean.Employee;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PayrollServlet")
public class PayRollServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Create and populate a list with 5 Employee objects 
        List<Employee> employeeList = new ArrayList<>();
        
        Employee e1 = new Employee();
        e1.setEmpId("E001"); e1.setName("John Doe"); e1.setDepartment("IT"); e1.setBasicSalary(4500.00);
        
        Employee e2 = new Employee();
        e2.setEmpId("E002"); e2.setName("Jane Smith"); e2.setDepartment("HR"); e2.setBasicSalary(2800.00);
        
        Employee e3 = new Employee();
        e3.setEmpId("E003"); e3.setName("Ali Abu"); e3.setDepartment("Sales"); e3.setBasicSalary(3500.00);
        
        Employee e4 = new Employee();
        e4.setEmpId("E004"); e4.setName("Siti Aminah"); e4.setDepartment("Finance"); e4.setBasicSalary(2500.00);
        
        Employee e5 = new Employee();
        e5.setEmpId("E005"); e5.setName("Muthusamy"); e5.setDepartment("Marketing"); e5.setBasicSalary(5000.00);

        employeeList.add(e1); employeeList.add(e2); employeeList.add(e3);
        employeeList.add(e4); employeeList.add(e5);

        // Share the list with the JSP 
        request.setAttribute("employeeList", employeeList);

        // Forward to the view file 
        RequestDispatcher rd = request.getRequestDispatcher("payroll_view.jsp");
        rd.forward(request, response);
    }
}