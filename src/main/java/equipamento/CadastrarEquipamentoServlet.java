package equipamento;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCEquipamentoManager;
import unioeste.geral.equipamento.bo.Equipamento;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/equipamento/cadastrar")
public class CadastrarEquipamentoServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCEquipamentoManager equipamentoServicos = new UCEquipamentoManager();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            Equipamento equipamentoForm = objectMapper.readValue(request.getReader(), Equipamento.class);
            Equipamento equipamentoCadastrado = equipamentoServicos.cadastrarEquipamento(equipamentoForm);

            String json = objectMapper.writeValueAsString(equipamentoCadastrado);

            response.getWriter().println(json);
        } catch (Exception e) {
            String errorJson =  objectMapper.writeValueAsString(e);
            response.setStatus(500);
            response.getWriter().println(errorJson);
        }
    }
}
