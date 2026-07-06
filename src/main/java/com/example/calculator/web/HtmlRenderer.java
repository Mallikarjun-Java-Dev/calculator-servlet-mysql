package com.example.calculator.web;

import java.io.PrintWriter;

final class HtmlRenderer {
    private HtmlRenderer() {
    }

    static void beginPage(PrintWriter out, String title, String contextPath) {
        out.println("<!doctype html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("  <meta charset=\"utf-8\">");
        out.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">");
        out.println("  <title>" + escape(title) + "</title>");
        out.println("  <link rel=\"stylesheet\" href=\"" + contextPath + "/assets/styles.css\">");
        out.println("</head>");
        out.println("<body>");
        out.println("<main class=\"shell\">");
        out.println("  <header class=\"topbar\">");
        out.println("    <a class=\"brand\" href=\"" + contextPath + "/\">Servlet Calculator</a>");
        out.println("    <nav>");
        out.println("      <a href=\"" + contextPath + "/\">Calculator</a>");
        out.println("      <a href=\"" + contextPath + "/history\">History</a>");
        out.println("    </nav>");
        out.println("  </header>");
    }

    static void endPage(PrintWriter out) {
        out.println("</main>");
        out.println("</body>");
        out.println("</html>");
    }

    static String escape(Object value) {
        if (value == null) {
            return "";
        }
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
