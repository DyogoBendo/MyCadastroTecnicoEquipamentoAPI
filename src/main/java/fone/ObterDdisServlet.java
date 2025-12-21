package fone;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCFoneManager;
import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.DDI;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/ddi")
public class ObterDdisServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCFoneManager foneManager = new UCFoneManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            List<DDI> ddis = foneManager.obterDDIs();
            String json = objectMapper.writeValueAsString(ddis);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
