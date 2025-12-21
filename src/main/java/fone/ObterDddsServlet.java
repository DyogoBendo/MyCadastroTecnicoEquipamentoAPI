package fone;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCCaracteristicaTecnicaManager;
import manager.UCFoneManager;
import unioeste.geral.equipamento.bo.CaracteristicaTecnica;
import unioeste.geral.pessoa.bo.DDD;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ddd")
public class ObterDddsServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCFoneManager foneManager = new UCFoneManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            List<DDD> ddds = foneManager.obterDDDs();
            String json = objectMapper.writeValueAsString(ddds);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
