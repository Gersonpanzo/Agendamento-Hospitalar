Exercício em Java que simula o agendamento de consultas em um hospital: médicos disponibilizam horários, pacientes consultam a disponibilidade e marcam consultas, sem que dois pacientes ocupem o mesmo horário com o mesmo médico.

Projeto de estudo, desenvolvido durante a leitura do livro *Use a Cabeça Java* (3ª edição), com foco no capítulo 4 — como os objetos se comportam.

## Funcionalidades

- Médico define seus horários disponíveis, com recusa de horários duplicados
- Paciente consulta os horários disponíveis de um médico
- Paciente marca uma consulta apenas em horário disponibilizado pelo médico
- Ao agendar, o horário sai da lista de disponíveis, impedindo conflito com outro paciente
- Tentativa de marcar em horário indisponível é recusada com mensagem orientando o paciente
- Médico lista as consultas marcadas, com aviso quando não há nenhuma

## Conceitos praticados

- Programação orientada a objetos: classes, objetos, estado e comportamento
- Encapsulamento: atributos `private` com getters e setters
- Construtores e uso do `this`
- Coleções: `ArrayList` para os horários disponíveis e `HashMap` para a agenda
- Expressões lambda com `forEach`
- Validações com `if/else` e mensagens de retorno para o usuário

## Estrutura

- `Paciente` — dados do paciente, consulta de disponibilidade e marcação de consulta
- `Medico` — dados do médico, definição de horários e listagem de consultas marcadas
- `Agenda` — guarda os horários definidos e as consultas agendadas

## Como executar

Com o JDK instalado, compile os arquivos e execute a classe principal:

```bash
javac *.java
java Main
```

> Ajuste o nome da classe principal de acordo com o arquivo que contém o método `main`.

## Próximos passos

- Encapsular os mapas da `Agenda` com métodos próprios
- Evitar a exposição direta da lista de horários do médico, oferecendo métodos de comportamento (`temHorario`, `reservarHorario`)
- Permitir cancelamento de consulta, liberando o horário novamente
- Usar tipos de data e hora (`LocalDateTime`) no lugar de textos para os horários

---

Projeto de estudo de Java — Gerson Panzo
