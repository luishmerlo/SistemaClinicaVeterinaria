import java.util.List;
import java.util.UUID;

public abstract class Funcionario {
    private String id;
    private String nome;
    private String telefone;
    private String login;
    private String senha;

    public Funcionario(String nome, String telefone, String login, String senha) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.telefone = telefone;
        this.login = login;
        this.senha = senha;
    }

    public String getId() {
        return id;
    }

    public abstract List<Consulta> visualizarConsultas(Agenda agenda);
}
