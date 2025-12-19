package caracteristicatecnica;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCCaracteristicaTecnicaManager;
import unioeste.geral.equipamento.bo.CaracteristicaTecnica;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/caracteristica-tecnica")
public class ObterCaracteristicaTecnicaServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCCaracteristicaTecnicaManager caracteristicaTecnicaServicos = new UCCaracteristicaTecnicaManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            List<CaracteristicaTecnica> caracteristicaTecnicas = caracteristicaTecnicaServicos.obterCaracteristicasTecnicas();
            String json = objectMapper.writeValueAsString(caracteristicaTecnicas);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
