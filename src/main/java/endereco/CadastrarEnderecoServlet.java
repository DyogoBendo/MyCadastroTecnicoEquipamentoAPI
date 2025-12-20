package endereco;

import com.fasterxml.jackson.databind.ObjectMapper;
import manager.UCEnderecoGeralServicos;
import unioeste.geral.endereco.bo.Endereco;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/endereco/cadastrar")
public class CadastrarEnderecoServlet extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UCEnderecoGeralServicos enderecoGeralServicos = new UCEnderecoGeralServicos();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            Endereco enderecoForm = objectMapper.readValue(request.getReader(), Endereco.class);
            Endereco enderecoCadastrado = enderecoGeralServicos.cadastrarEndereco(enderecoForm);

            String json = objectMapper.writeValueAsString(enderecoCadastrado);

            response.getWriter().println(json);
        } catch (Exception e) {
            String errorJson =  objectMapper.writeValueAsString(e);
            response.setStatus(500);
            response.getWriter().println(errorJson);
        }
    }
}
