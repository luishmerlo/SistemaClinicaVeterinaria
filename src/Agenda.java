import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Consulta> consultas;
    private List<Animal> animais;
    private List<Veterinario> veterinarios;

    public Agenda() {
        this.consultas = new ArrayList<>();
        this.animais = new ArrayList<>();
        this.veterinarios = new ArrayList<>();
    }

    public void adicionarConsulta(Consulta consulta) {
        if (consulta == null) {
            throw new RegraDeNegocioException("A consulta deve ser informada para ser adicionada.");
        }

        consultas.add(consulta);
    }

    public void adicionarAnimal(Animal animal) {
        if (animal == null) {
            throw new RegraDeNegocioException("O animal deve ser informado para ser adicionado.");
        }

        animais.add(animal);
    }

    public void adicionarVeterinario(Veterinario veterinario) {
        if (veterinario == null) {
            throw new RegraDeNegocioException("O veterinário deve ser informado para ser adicionado.");
        }

        veterinarios.add(veterinario);
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    public List<Veterinario> getVeterinarios() {
        return veterinarios;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public List<Consulta> getConsultasVeterinario(Veterinario veterinario) {
        if (veterinario == null) {
            throw new RegraDeNegocioException("O veterinário deve ser informado para listar suas consultas.");
        }

        return getConsultas().stream().filter(consulta -> consulta.getVeterinario().equals(veterinario)).toList();
    }
}
