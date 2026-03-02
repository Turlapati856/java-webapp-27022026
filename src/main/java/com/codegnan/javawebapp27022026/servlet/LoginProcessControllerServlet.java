package com.codegnan.javawebapp27022026.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.codegnan.javawebapp27022026.entity.Employee;
import com.codegnan.javawebapp27022026.service.EmployeeService;

/**
 * Servlet implementation class LoginProcessController
 */
@WebServlet("/LoginProcessController")
public class LoginProcessControllerServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("signin.html");
		dispatcher.forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = null;
		// TODO Auto-generated method stub
		String  emailAddress = request.getParameter("emadd");
		String loginPassword = request.getParameter("pass");
		
		Employee employee = new Employee();
		employee.setEmailAddress(emailAddress);
		employee.setLoginPassword(loginPassword);
		
		EmployeeService employeeService = EmployeeService.getInstance();
		
		boolean signInStatus = employeeService.signInEmployee(employee);
		
		if(signInStatus) {
			HttpSession session = request.getSession();
			session.setAttribute("EMPLOYEE", employee);
			dispatcher = request.getRequestDispatcher("signin-success.jsp");
		}
		else {
			dispatcher = request.getRequestDispatcher("signin-failure.html");
			
		}
		dispatcher.forward(request,response);
	}

}
