package com.example.calculator.web;

import com.example.calculator.dao.CalculationDao;
import com.example.calculator.model.CalculationRecord;
import com.example.calculator.service.CalculatorService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.SQLException;

@WebServlet("/calculate")
public class CalculateServlet extends HttpServlet {
    private final CalculatorService calculatorService = new CalculatorService();
    private final CalculationDao calculationDao = new CalculationDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try {
            BigDecimal firstNumber = parseNumber(request.getParameter("firstNumber"), "First number");
            BigDecimal secondNumber = parseNumber(request.getParameter("secondNumber"), "Second number");
            String operator = request.getParameter("operator");
            BigDecimal result = calculatorService.calculate(firstNumber, secondNumber, operator);

            CalculationRecord record = new CalculationRecord(firstNumber, secondNumber, operator, result);
            calculationDao.save(record);

            renderResult(response.getWriter(), request.getContextPath(), record);
        } catch (IllegalArgumentException exception) {
            renderError(response.getWriter(), request.getContextPath(), exception.getMessage());
        } catch (SQLException exception) {
            renderError(response.getWriter(), request.getContextPath(),
                    "The calculation worked, but the record could not be saved. Check your MySQL settings.");
        }
    }

    private BigDecimal parseNumber(String rawValue, String label) {
        if (rawValue == null || rawValue.isBlank()) {
            throw new IllegalArgumentException(label + " is required.");
        }
        try {
            return new BigDecimal(rawValue.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(label + " must be a valid number.");
        }
    }

    private void renderResult(PrintWriter out, String contextPath, CalculationRecord record) {
        HtmlRenderer.beginPage(out, "Calculation Result", contextPath);
        out.println("<section class=\"panel result-panel\">");
        out.println("  <p class=\"eyebrow\">Result</p>");
        out.println("  <h1>" + HtmlRenderer.escape(record.getResult()) + "</h1>");
        out.println("  <p class=\"expression\">"
                + HtmlRenderer.escape(record.getFirstNumber()) + " "
                + HtmlRenderer.escape(calculatorService.symbolFor(record.getOperator())) + " "
                + HtmlRenderer.escape(record.getSecondNumber()) + " = "
                + HtmlRenderer.escape(record.getResult()) + "</p>");
        out.println("  <div class=\"actions\">");
        out.println("    <a class=\"button primary\" href=\"" + contextPath + "/\">New calculation</a>");
        out.println("    <a class=\"button\" href=\"" + contextPath + "/history\">View history</a>");
        out.println("  </div>");
        out.println("</section>");
        HtmlRenderer.endPage(out);
    }

    private void renderError(PrintWriter out, String contextPath, String message) {
        HtmlRenderer.beginPage(out, "Calculation Error", contextPath);
        out.println("<section class=\"panel\">");
        out.println("  <p class=\"eyebrow\">Could not calculate</p>");
        out.println("  <h1>Check your input</h1>");
        out.println("  <p class=\"message error\">" + HtmlRenderer.escape(message) + "</p>");
        out.println("  <a class=\"button primary\" href=\"" + contextPath + "/\">Back to calculator</a>");
        out.println("</section>");
        HtmlRenderer.endPage(out);
    }
}
