package servlet;

import model.*;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.google.gson.Gson;

public class OrdinateurServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Ordinateur> ordinateurs = new Ordinateur().getAll();

        if(req.getServletPath().equals("/ordi/liste")) {
            resp.setHeader("Access-Control-Allow-Origin", "*");
            resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            resp.setHeader("Access-Control-Allow-Headers", "Content-Type");

            Gson gson = new Gson();

            String json = gson.toJson(ordinateurs);

            resp.setContentType("application/json");
            resp.setCharacterEncoding("UTF-8");

            resp.getWriter().write(json);

            return;
        }

        String idOrdi = req.getParameter("idOrdi");

        if(idOrdi != null) {
            HttpSession session = req.getSession();

            if(session.getAttribute("utilisateur") == null) {
                resp.sendRedirect(req.getContextPath() + "/login");

                return;
            }

            Ordinateur ordinateur = new Ordinateur();

            ordinateur.delete(idOrdi);
        }

        req.setAttribute("ordinateurs", ordinateurs);

        this.getServletContext().getRequestDispatcher("/liste.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        boolean isModif = false;

        String idOrdi = req.getParameter("id");

        if(idOrdi != null) {
            isModif = true;
        }

        int idModele = Integer.parseInt(req.getParameter("idModele"));
        int ram = Integer.parseInt(req.getParameter("ram"));
        String processeur = req.getParameter("processeur");
        int stockage = Integer.parseInt(req.getParameter("stockage"));

        Ordinateur ordinateur = new Ordinateur();

        Modele modele = new Modele();
        modele.setId(idModele);

        ordinateur.setModele(modele);
        ordinateur.setRam(ram);
        ordinateur.setProcesseur(processeur);
        ordinateur.setStockage(stockage);

        if(isModif) {
            ordinateur.setId(Integer.parseInt(idOrdi));

            ordinateur.update(ordinateur);
        } else {
            ordinateur.insert(ordinateur);
        }

        resp.sendRedirect(req.getContextPath() + "/ordi");
    }
}
