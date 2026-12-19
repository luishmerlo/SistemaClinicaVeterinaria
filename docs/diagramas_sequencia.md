```mermaid
sequenceDiagram
    title Agendar consulta
    
    actor R as Recepcionista
    participant M as main:Main
    participant RC as recepcionista:Recepcionista
    participant A as agenda:Agenda
    participant C as consulta:Consulta
    
    R ->> M: Seleciona Agendar consulta
    M ->> R: Solicita os dados agendamento
    R ->> M: Fornece os dados da consulta
    M ->> RC: agendarConsulta(agenda, vet, animal, dataHorario)
    
    RC ->> A: getConsultasVeterinario(vet)
    A -->> RC: Lista de consultas do veterinário
    RC ->> RC: Valida se o horário pedido está livre
    
    alt Horario valido
        RC ->> C: <<create>> Consulta(id, animal, vet, dataHorario, observacoes)
        RC ->> A: adicionarConsulta(consulta)
        RC -->> M: Retorna a consulta agendada
        M -->> R: Exibe confirmação ao usuário
    else Horario invalido
        RC -->> M: Retorna uma mensagem de erro
        M -->> R: Exibe mensagem de erro ao usuário
        M -->> R: Retorna a etapa de solicitação de dados
    end
```
```mermaid
sequenceDiagram
    title Cancelar consulta

    actor R as Recepcionista
    participant M as main:Main
    participant RC as recepcionista:Recepcionista
    participant A as agenda:Agenda
    participant C as consulta:Consulta

    R ->> M: Seleciona Cancelar consulta
    M ->> R: Solicita o veterinário desejado
    R ->> M: Informa o veterinário
    M ->> RC: visualizarConsultas(agenda, vet)

    RC ->> A: getConsultasVeterinario(vet)
    A -->> RC: Lista de consultas do veterinário
    RC -->> M: Retorna lista de consultas
    M -->> R: Exibe consultas do veterinário

    R ->> M: Seleciona consulta e opção Cancelar
    RC -->> M: Solicita confirmação do cancelamento
    M -->> R: Exibe solicitação de confirmação
    R ->> M: Confirma cancelamento
    M ->> RC: cancelarConsulta(consulta)
    RC ->> C: Verifica status da consulta
    C -->> RC: Status da consulta

    alt Consulta agendada
        RC ->> RC: Atualiza status da consulta para CANCELADA
        RC -->> M: Retorna confirmação
        M -->> R: Exibe confirmação do cancelamento
    else Consulta não está agendada
        RC -->> M: Retorna erro de cancelamento
        M -->> R: Exibe erro de cancelamento
        M -->> R: Retorna a listagem de consultas
    end
```
```mermaid
sequenceDiagram
    title Marcar consulta como realizada

    actor V as Veterinario
    participant M as main:Main
    participant VC as veterinario:Veterinario
    participant A as agenda:Agenda
    participant C as consulta:Consulta
    
    V ->> M: Seleciona acessar minhas consultas
    M ->> VC: visualizarConsultas(agenda)
    
    VC ->> A: getConsultasVeterinario(vet)
    A -->> VC: Retorna as consultas do veterinario
    VC -->> M: Exibe as consultas do veterinario
    V ->> M: Seleciona consulta e opção Marcar como Realizada
    M ->> VC: marcarConsultaRealizada(consulta)
    VC ->> C: Verifica status da consulta
    C -->> VC: Status da consulta
    
    alt Consulta agendada
       VC ->> VC: Atualiza status da consulta para REALIZADA
        VC -->> M: Retorna confirmação
        M -->> V: Exibe confirmação da marcação
    else Consulta não está agendada
        VC -->> M: Retorna erro de mudança de status
        M -->> V: Exibe erro de mudança de status
        M -->> V: Retorna a listagem de consultas
    end
```