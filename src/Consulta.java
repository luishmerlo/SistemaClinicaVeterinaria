import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Consulta {
    private String id;
    private Animal animal;
    private Veterinario veterinario;
    private LocalDateTime dataHorario;
    private StatusConsulta status;
    private String observacoes;

    public Consulta(Animal animal, Veterinario veterinario, LocalDateTime dataHorario, String observacoes) {
        if (animal == null) {
            throw new RegraDeNegocioException("O animal da consulta deve ser informado.");
        }

        if (veterinario == null) {
            throw new RegraDeNegocioException("O veterinário da consulta deve ser informado.");
        }

        if (dataHorario == null) {
            throw new RegraDeNegocioException("A data e o horário da consulta devem ser informados.");
        }

        this.id = UUID.randomUUID().toString();
        this.animal = animal;
        this.veterinario = veterinario;
        this.dataHorario = dataHorario.truncatedTo(ChronoUnit.MINUTES);
        this.status = StatusConsulta.AGENDADA;
        this.observacoes = observacoes;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusConsulta status) {
        this.status = status;
    }

    public LocalDateTime getDataHorario() {
        return dataHorario;
    }
}
