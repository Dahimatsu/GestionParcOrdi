package servlet;

import model.*;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username").trim();
        String password = req.getParameter("password").trim();

        Utilisateur utilisateur = new Utilisateur().checkLogin(username, password);

        if (utilisateur != null) {
            HttpSession session = req.getSession();
            session.setAttribute("utilisateur", utilisateur);

            resp.sendRedirect(req.getContextPath() + "/ordi");
        } else {
            String error = "Nom d'utilisateur ou mot de passe incorrect.";
            req.setAttribute("error", error);

            this.getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}
