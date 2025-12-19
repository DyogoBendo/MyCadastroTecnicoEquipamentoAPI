package fabricante;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCFabricanteManager;
import unioeste.geral.equipamento.bo.Fabricante;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/fabricante")
public class ObterFabricanteServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCFabricanteManager fabricanteServicos = new UCFabricanteManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            List<Fabricante> fabricantes = fabricanteServicos.obterFabricantes();
            String json = objectMapper.writeValueAsString(fabricantes);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
