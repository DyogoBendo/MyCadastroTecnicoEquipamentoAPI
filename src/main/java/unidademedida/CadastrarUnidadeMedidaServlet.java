package unidademedida;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCUnidadeMedidaManager;
import unioeste.geral.equipamento.bo.UnidadeMedida;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/unidade-medida/cadastrar")
public class CadastrarUnidadeMedidaServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCUnidadeMedidaManager unidadeMedidaServicos = new UCUnidadeMedidaManager();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            UnidadeMedida tipoUnidadeMedidaForm = objectMapper.readValue(request.getReader(), UnidadeMedida.class);
            UnidadeMedida tipoUnidadeMedidaCadastrado = unidadeMedidaServicos.cadastrarUnidadeMedida(tipoUnidadeMedidaForm);

            String json = objectMapper.writeValueAsString(tipoUnidadeMedidaCadastrado);

            response.getWriter().println(json);
        } catch (Exception e) {
            String errorJson =  objectMapper.writeValueAsString(e);
            response.setStatus(500);
            response.getWriter().println(errorJson);
        }
    }
}
