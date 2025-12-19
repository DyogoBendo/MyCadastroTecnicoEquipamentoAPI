package equipamento;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCEquipamentoManager;
import unioeste.geral.equipamento.bo.Equipamento;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/equipamento/id")
public class ObterEquipamentoPorID extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCEquipamentoManager equipamentoServicos = new UCEquipamentoManager();

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            Long id = Long.valueOf(req.getParameter("id"));
            Equipamento equipamento = equipamentoServicos.obterEquipamentoPorId(id);
            String json = objectMapper.writeValueAsString(equipamento);
            resp.getWriter().write(json);
        } catch (Exception e) {
            String error = objectMapper.writeValueAsString(e);
            resp.setStatus(500);
            resp.getWriter().println(error);
        }
    }
}
