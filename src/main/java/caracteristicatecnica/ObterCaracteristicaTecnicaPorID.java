package caracteristicatecnica;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCCaracteristicaTecnicaManager;
import unioeste.geral.equipamento.bo.CaracteristicaTecnica;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/caracteristica-tecnica/id")
public class ObterCaracteristicaTecnicaPorID extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCCaracteristicaTecnicaManager caracteristicaTecnicaServicos = new UCCaracteristicaTecnicaManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            Long id = Long.valueOf(req.getParameter("id"));
            CaracteristicaTecnica caracteristicaTecnica = caracteristicaTecnicaServicos.obterCaracteristicaTecnicaPorId(id);
            String json = objectMapper.writeValueAsString(caracteristicaTecnica);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
