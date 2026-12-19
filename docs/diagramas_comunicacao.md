### Agendar consulta
```mermaid
graph LR
    R([R: Recepcionista])
    M[main:Main]
    RC[recepcionista:Recepcionista]
    A[agenda:Agenda]
    C[consulta:Consulta]
    
    R -- "`1: Seleciona Agendar consulta
    3: Fornece os dados da consulta`" --> M
    M -- "`2: Solicita dados do agendamento
    5a: [válido] Exibe confirmação
    5b: [inválido] Exibe erro`" --> R
    M -- "4: agendarConsulta(agenda, vet, animal, dataHorario)" --> RC
    RC -- "`4.1: lista := getConsultasVeterinario(vet)
    4.4: [válido] adicionarConsulta(consulta)`" --> A
    RC -- "4.2: Valida a data e o horário" --> RC
    RC -- "4.3: [válido] create Consulta(id, animal, vet, dataHorario, obs)" --> C
```
### Cancelar consulta
```mermaid
graph LR
    R([R: Recepcionista])
    M[main:Main]
    RC[recepcionista:Recepcionista]
    A[agenda:Agenda]
    C[consulta:Consulta]
    
    R -- "`1: Seleciona Cancelar consulta
    3: Informa o veterinário
    6: Seleciona consulta e opção Cancelar
    8: Confirma cancelamento`" --> M
    M -- "`2: Solicita o veterinário desejado
    5: Exibe consultas do veterinário
    7: Solicita confirmação do cancelamento
    10a: [agendada] Exibe confirmação do cancelamento
    10b: [não agendada] Exibe erro e retorna a listagem`" --> R
    M -- "`4: visualizarConsultas(agenda, vet)
    9: cancelarConsulta(consulta)`" --> RC
    RC -- "4.1: lista := getConsultasVeterinario(vet)" --> A
    RC -- "9.1: status := Verifica o status" --> C
    RC -- "9.2: [agendada] Atualiza o status" --> RC
```
### Marcar consulta como realizada
```mermaid
graph LR
    V([V: Veterinário])
    M[main:Main]
    VC[veterinario:Veterinario]
    A[agenda:Agenda]
    C[consulta:Consulta]
    
    V -- "`1: Seleciona acessar minhas consultas
    4: Seleciona consulta e opção Marcar como Realizada`" --> M
    M -- "`3: Exibe as consultas do veterinário
    6a: [agendada] Exibe confirmação da marcação
    6b: [não agendada] Exibe erro e retorna à listagem`" --> V
    M -- "`2: visualizarConsultas(agenda)
    5: marcarConsultaRealizada(consulta)`" --> VC
    VC -- "2.1: lista := getConsultasVeterinario(vet)" --> A
    VC -- "5.1: status := Verificar o status" --> C
    VC -- "5.2: [agendada] Atualizar o status" --> VC
```