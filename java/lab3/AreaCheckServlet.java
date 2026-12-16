package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(name = "AreaCheckServlet", urlPatterns = "/WEB-INF/area-check")
public class AreaCheckServlet extends HttpServlet {
    private static final Pattern DECIMAL = Pattern.compile("[+-]?(?:[0-9]+(?:[.,][0-9]*)?|[.,][0-9]+)");
    private static final BigDecimal X_LIMIT = BigDecimal.valueOf(3);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            CheckResult result = checkPoint(request);
            ResultHistory history = (ResultHistory) request.getSession().getAttribute(ControllerServlet.HISTORY);
            history.add(result);
            request.setAttribute("results", List.of(result));
        } catch (IllegalArgumentException exception) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("error", "Проверьте значения X, Y и R");
        }
        request.getRequestDispatcher("/WEB-INF/result.jsp").forward(request, response);
    }

    private CheckResult checkPoint(HttpServletRequest request) {
        long started = System.nanoTime();
        int r = Integer.parseInt(request.getParameter("r"));
        if (r < 1 || r > 5) {
            throw new IllegalArgumentException();
        }

        BigDecimal x = decimal(request.getParameter("x"));
        String yValue = request.getParameter("y");
        if ("graph".equals(request.getParameter("source"))) {
            return new CheckResult(x, decimal(yValue), r, started);
        }

        int y = Integer.parseInt(yValue);
        if (x.abs().compareTo(X_LIMIT) >= 0 || y < -3 || y > 5) {
            throw new IllegalArgumentException();
        }
        return new CheckResult(x, BigDecimal.valueOf(y), r, started);
    }

    private BigDecimal decimal(String value) {
        String text = value.strip();
        if (!DECIMAL.matcher(text).matches()) {
            throw new IllegalArgumentException();
        }
        return new BigDecimal(text.replace(',', '.'));
    }
}
