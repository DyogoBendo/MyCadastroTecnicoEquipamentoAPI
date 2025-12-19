package tipoequipamento;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCTipoEquipamentoManager;
import unioeste.geral.equipamento.bo.TipoEquipamento;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/tipo-equipamento/cadastrar")
public class CadastrarTipoEquipamentoServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCTipoEquipamentoManager tipoEquipamentoServicos = new UCTipoEquipamentoManager();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            TipoEquipamento tipoTipoEquipamentoForm = objectMapper.readValue(request.getReader(), TipoEquipamento.class);
            TipoEquipamento tipoTipoEquipamentoCadastrado = tipoEquipamentoServicos.cadastrarTipoEquipamento(tipoTipoEquipamentoForm);

            String json = objectMapper.writeValueAsString(tipoTipoEquipamentoCadastrado);

            response.getWriter().println(json);
        } catch (Exception e) {
            String errorJson =  objectMapper.writeValueAsString(e);
            response.setStatus(500);
            response.getWriter().println(errorJson);
        }
    }
}
