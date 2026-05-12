<%-- 
    Document   : payroll_view
    Created on : 12 May 2026, 3:01:44 pm
    Author     : Lenovo
--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Employee Payroll Display</title>
    </head>
    <body>
        <h2>Employee Payroll List</h2>
        <table border="1" cellpadding="10">
            <tr style="background-color: lightgray;">
                <th>Employee ID</th>
                <th>Name</th>
                <th>Department</th>
                <th>Basic Salary (RM)</th>
                <th>Status</th>
            </tr>
            <%-- Use forEach to iterate through the employeeList  --%>
            <c:forEach items="${employeeList}" var="emp">
                <tr>
                    <td>${emp.empId}</td>
                    <td>${emp.name}</td>
                    <td>${emp.department}</td>
                    <td>${emp.basicSalary}</td>
                    <td>
                        <%-- Conditional Logic for Status [cite: 258] --%>
                        <c:choose>
                            <c:when test="${emp.basicSalary >= 3000}">
                                <strong>Senior</strong>
                            </c:when>
                            <c:otherwise>
                                Junior
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
      