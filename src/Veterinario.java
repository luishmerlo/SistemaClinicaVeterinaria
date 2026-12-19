import java.util.List;

public class Veterinario extends Funcionario {
    private String crmv;

    public Veterinario(String nome, String telefone, String login, String senha, String crmv) {
        super(nome, telefone, login, senha);

        this.crmv = crmv;
    }

    @Override
    public List<Consulta> visualizarConsultas(Agenda agenda) {
        return agenda.getConsultasVeterinario(this);
    }

    public void adicionarObservacao(Consulta consulta, String texto) {
        consulta.setObservacoes(texto);
    }

    public void marcarConsultaRealizada(Consulta consulta) {
        if (consulta.getStatus() != StatusConsulta.AGENDADA) {
            throw new RegraDeNegocioException("A consulta está agendada e não pode ser marcada como realizada.");
        }
        consulta.setStatus(StatusConsulta.REALIZADA);
    }
}
