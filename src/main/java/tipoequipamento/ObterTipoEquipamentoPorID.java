package tipoequipamento;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCTipoEquipamentoManager;
import unioeste.geral.equipamento.bo.TipoEquipamento;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/tipo-equipamento/id")
public class ObterTipoEquipamentoPorID extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCTipoEquipamentoManager tipoEquipamentoServicos = new UCTipoEquipamentoManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            Long id = Long.valueOf(req.getParameter("id"));
            TipoEquipamento tipoEquipamento = tipoEquipamentoServicos.obterTipoEquipamentoPorId(id);
            String json = objectMapper.writeValueAsString(tipoEquipamento);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
