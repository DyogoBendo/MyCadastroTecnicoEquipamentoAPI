package unidademedida;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCUnidadeMedidaManager;
import unioeste.geral.equipamento.bo.UnidadeMedida;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/unidade-medida")
public class ObterUnidadeMedidaServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCUnidadeMedidaManager unidadeMedidaServicos = new UCUnidadeMedidaManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            List<UnidadeMedida> unidadeMedidas = unidadeMedidaServicos.obterUnidadeMedidas();
            String json = objectMapper.writeValueAsString(unidadeMedidas);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
