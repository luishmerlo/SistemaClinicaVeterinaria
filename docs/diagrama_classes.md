```mermaid
classDiagram
    class Funcionario {
        <<abstract>>
        - id: String
        - nome: String
        - telefone: String
        - login: String
        - senha: String
        + autenticar(login: String, senha: String): boolean
        + visualizarConsultas(agenda: Agenda)*: List~Consulta~
    }
    class Veterinario {
        - crmv: String
        + visualizarConsultas(agenda: Agenda): List~Consulta~
        + adicionarObservacao(consulta: Consulta, texto: String): void
        + marcarConsultaRealizada(consulta: Consulta): void
    }
    class Recepcionista {
        + visualizarConsultas(agenda: Agenda): List~Consulta~
        + visualizarConsultas(agenda: Agenda, vet: Veterinario): List~Consulta~
        + cadastrarVeterinario(agenda: Agenda, vet: Veterinario): void
        + cadastrarAnimal(agenda: Agenda, animal: Animal): void
        + agendarConsulta(agenda: Agenda, vet: Veterinario, animal: Animal, dataHorario: LocalDateTime): Consulta
        + cancelarConsulta(consulta: Consulta): void
    }
    Funcionario <|-- Veterinario
    Funcionario <|-- Recepcionista

    class Animal {
        - id: int
        - nome: String
        - especie: Especie
        - idade: int
        - nomeTutor: String
        - telefoneTutor: String
    }

    class Consulta {
        - id: int
        - animal: Animal
        - veterinario: Veterinario
        - dataHorario: LocalDateTime
        - status: StatusConsulta
        - observacoes: String
    }

    class Agenda {
        - consultas: List~Consulta~
        - animais: List~Animal~
        - veterinarios: List~Veterinario~
        + adicionarConsulta(consulta: Consulta): void
        + adicionarAnimal(animal: Animal): void
        + adicionarVeterinario(vet: Veterinario): void
        + getConsultas(): List~Consulta~
        + getConsultasVeterinario(vet: Veterinario): List~Consulta~
    }

    class Especie {
        <<enumeration>>
        CACHORRO
        GATO
        AVE
        ROEDOR
        EQUINO
        SUINO
        OUTROS
    }
    class StatusConsulta {
        <<enumeration>>
        AGENDADA
        CANCELADA
        REALIZADA
    }

    Consulta "*" --> "1" Veterinario
    Consulta "*" --> "1" Animal
    Agenda "1" o-- "*" Consulta
    Agenda "1" o-- "*" Animal
    Agenda "1" o-- "*" Veterinario
    Recepcionista ..> Agenda : usa
    Veterinario ..> Agenda : usa
```