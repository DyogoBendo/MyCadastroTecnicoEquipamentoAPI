package fabricante;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCFabricanteManager;
import unioeste.geral.equipamento.bo.Fabricante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/fabricante/cadastrar")
public class CadastrarFabricanteServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCFabricanteManager fabricanteServicos = new UCFabricanteManager();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            Fabricante tipoFabricanteForm = objectMapper.readValue(request.getReader(), Fabricante.class);
            Fabricante tipoFabricanteCadastrado = fabricanteServicos.cadastrarFabricante(tipoFabricanteForm);

            String json = objectMapper.writeValueAsString(tipoFabricanteCadastrado);

            response.getWriter().println(json);
        } catch (Exception e) {
            String errorJson =  objectMapper.writeValueAsString(e);
            response.setStatus(500);
            response.getWriter().println(errorJson);
        }
    }
}
