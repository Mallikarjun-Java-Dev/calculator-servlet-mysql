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
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final CalculationDao calculationDao = new CalculationDao();
    private final CalculatorService calculatorService = new CalculatorService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HtmlRenderer.beginPage(out, "Calculation History", request.getContextPath());
        out.println("<section class=\"panel wide\">");
        out.println("  <div class=\"section-head\">");
        out.println("    <div>");
        out.println("      <p class=\"eyebrow\">Database records</p>");
        out.println("      <h1>Recent calculations</h1>");
        out.println("    </div>");
        out.println("    <a class=\"button primary\" href=\"" + request.getContextPath() + "/\">New calculation</a>");
        out.println("  </div>");

        try {
            renderHistoryTable(out, calculationDao.findRecent(50));
        } catch (SQLException exception) {
            out.println("  <p class=\"message error\">Could not load records. Check that MySQL is running and the schema exists.</p>");
        }

        out.println("</section>");
        HtmlRenderer.endPage(out);
    }

    private void renderHistoryTable(PrintWriter out, List<CalculationRecord> records) {
        if (records.isEmpty()) {
            out.println("  <p class=\"message\">No calculation records have been saved yet.</p>");
            return;
        }

        out.println("  <div class=\"table-wrap\">");
        out.println("    <table>");
        out.println("      <thead>");
        out.println("        <tr>");
        out.println("          <th>ID</th>");
        out.println("          <th>Expression</th>");
        out.println("          <th>Result</th>");
        out.println("          <th>Created</th>");
        out.println("        </tr>");
        out.println("      </thead>");
        out.println("      <tbody>");
        for (CalculationRecord record : records) {
            out.println("        <tr>");
            out.println("          <td>" + HtmlRenderer.escape(record.getId()) + "</td>");
            out.println("          <td>" + HtmlRenderer.escape(record.getFirstNumber()) + " "
                    + HtmlRenderer.escape(calculatorService.symbolFor(record.getOperator())) + " "
                    + HtmlRenderer.escape(record.getSecondNumber()) + "</td>");
            out.println("          <td>" + HtmlRenderer.escape(record.getResult()) + "</td>");
            out.println("          <td>" + HtmlRenderer.escape(formatCreatedAt(record)) + "</td>");
            out.println("        </tr>");
        }
        out.println("      </tbody>");
        out.println("    </table>");
        out.println("  </div>");
    }

    private String formatCreatedAt(CalculationRecord record) {
        if (record.getCreatedAt() == null) {
            return "";
        }
        return record.getCreatedAt().format(DATE_FORMAT);
    }
}
