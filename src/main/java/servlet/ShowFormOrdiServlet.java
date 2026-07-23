package servlet;

import model.Modele;
import model.Ordinateur;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class ShowFormOrdiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        if(session.getAttribute("utilisateur") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");

            return;
        }

        boolean isModif = false;

        String idOrdi = req.getParameter("idOrdi");

        if(idOrdi != null) {
            isModif = true;
        }

        List<Modele> modeles = new Modele().getAll();

        req.setAttribute("modeles", modeles);

        if(isModif) {
            Ordinateur ordinateur = new Ordinateur().getById(Integer.parseInt(idOrdi));

            req.setAttribute("ordinateur", ordinateur);
        }

        this.getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
    }
}
