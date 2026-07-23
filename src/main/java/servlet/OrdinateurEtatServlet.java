package servlet;

import com.google.gson.Gson;
import model.Ordinateur;
import model.OrdinateurEtat;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

public class OrdinateurEtatServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String dateEtatStr = req.getParameter("date_etat");
        Date date = (dateEtatStr != null && !dateEtatStr.isEmpty())
                ? java.sql.Date.valueOf(dateEtatStr) : new Date(System.currentTimeMillis());

        OrdinateurEtat ordinateurEtat = new OrdinateurEtat();

        int nbOrdiFonctionnel = ordinateurEtat.getNbOrdiDate(date, 1);
        int nbOrdiNonFonctionnel = ordinateurEtat.getNbOrdiDate(date, 2);

        int nbOrdiMatyAlim = ordinateurEtat.getNbOrdiParObs(date, 1);
        int nbOrdiMatyDur = ordinateurEtat.getNbOrdiParObs(date, 3);
        int nbOrdiMatyMere = ordinateurEtat.getNbOrdiParObs(date, 2);

        req.setAttribute("ordiFonctionnel", nbOrdiFonctionnel);
        req.setAttribute("ordiNonFonctionnel", nbOrdiNonFonctionnel);

        req.setAttribute("ordiMatyAlim", nbOrdiMatyAlim);
        req.setAttribute("ordiMatyDur", nbOrdiMatyDur);
        req.setAttribute("ordiMatyMere", nbOrdiMatyMere);

        this.getServletContext().getRequestDispatcher("/listeEtat.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String idOrdinateurStr = req.getParameter("id_ordinateur");
        String idEtatStr = req.getParameter("id_etat");
        String idObservation = req.getParameter("observation");
        String dateEtatStr = req.getParameter("date_etat");

        Date date = (dateEtatStr != null && !dateEtatStr.isEmpty())
                ? java.sql.Date.valueOf(dateEtatStr) : new Date(System.currentTimeMillis());

        if (idOrdinateurStr != null && idEtatStr != null && dateEtatStr != null) {

            OrdinateurEtat nouvelEtat = new OrdinateurEtat();
            nouvelEtat.setIdOrdinateur(Integer.parseInt(idOrdinateurStr));
            nouvelEtat.setEtat(Integer.parseInt(idEtatStr));
            nouvelEtat.setDate(date);
            nouvelEtat.setObservation(Integer.parseInt(idObservation));

            nouvelEtat.insert(nouvelEtat);
        }

        resp.sendRedirect("http://localhost/work/ITU/ParcOrdinateur/?success=true");
    }
}
