import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Recepcionista extends Funcionario {

    public Recepcionista(String nome, String telefone, String login, String senha) {
        super(nome, telefone, login, senha);
    }

    @Override
    public List<Consulta> visualizarConsultas(Agenda agenda) {
        return agenda.getConsultas();
    }

    public List<Consulta> visualizarConsultas(Agenda agenda, Veterinario vet) {
        return agenda.getConsultasVeterinario(vet);
    }

    public void cadastrarVeterinario(Agenda agenda, Veterinario vet) {
        if (vet == null) {
            throw new RegraDeNegocioException("O veterinário a ser cadastrado deve ser informado.");
        }

        if (agenda.getVeterinarios().contains(vet)) {
            throw new RegraDeNegocioException("Esse veterinário já existe e não pode ser cadastrado novamente.");
        }

        agenda.adicionarVeterinario(vet);
    }

    public void cadastrarAnimal(Agenda agenda, Animal animal) {
        if (animal == null) {
            throw new RegraDeNegocioException("O animal a ser cadastrado deve ser informado.");
        }

        if (agenda.getAnimais().contains(animal)) {
            throw new RegraDeNegocioException("Esse animal já existe e não pode ser cadastrado novamente.");
        }

        agenda.adicionarAnimal(animal);
    }

    public Consulta agendarConsulta(Agenda agenda, Veterinario vet, Animal animal, LocalDateTime dataHorario) {
        List<Consulta> lista = agenda.getConsultasVeterinario(vet);

        for (Consulta c : lista) {
            if (c.getStatus() == StatusConsulta.AGENDADA
                    && c.getDataHorario().truncatedTo(ChronoUnit.MINUTES).equals(dataHorario)) {
                throw new RegraDeNegocioException("O horário selecionado já está ocupado.");
            }
        }

        Consulta consulta = new Consulta(animal, vet, dataHorario, "");
        agenda.adicionarConsulta(consulta);
        return consulta;
    }

    public void cancelarConsulta(Consulta consulta) {
        if (consulta.getStatus() != StatusConsulta.AGENDADA) {
            throw new RegraDeNegocioException("A consulta deve estar agendada para ser cancelada.");
        }

        consulta.setStatus(StatusConsulta.CANCELADA);
    }
}
