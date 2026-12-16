package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.annotation.WebServlet;


@WebServlet(name = "ControllerServlet", urlPatterns = {"", "/check"})
public class ControllerServlet extends HttpServlet {
    static final String HISTORY = "history";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-store");
        ResultHistory history = historyFor(request.getSession());

        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");
        if (x != null && y != null && r != null) {
            getServletContext().getNamedDispatcher("AreaCheckServlet").forward(request, response);
            return;
        }

        request.setAttribute("results", history.getResults());
        request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        if (!"clear".equals(request.getParameter("action"))) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        ResultHistory history = historyFor(request.getSession());
        history.clear();
        String formUrl = request.getContextPath() + "/check";
        response.sendRedirect(response.encodeRedirectURL(formUrl));
    }

    private ResultHistory historyFor(HttpSession session) {
        ResultHistory history = (ResultHistory) session.getAttribute(HISTORY);
        if (history == null) {
            history = new ResultHistory();
            session.setAttribute(HISTORY, history);
        }
        return history;
    }
    @WebListener
    public static class ServletRegistration implements ServletContextListener {
        @Override
        public void contextInitialized(ServletContextEvent event) {
            event.getServletContext().addServlet("AreaCheckServlet", AreaCheckServlet.class);
        }
    }
}