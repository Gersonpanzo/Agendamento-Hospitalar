public class Paciente {
    private String nome;
    private int idade;
    private String cpf;
    private Medico medico;
    private boolean temConsulta;
    Paciente(String nome,int idade,String cpf){
        this.nome=nome;
        this.idade=idade;
        this.cpf=cpf;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public boolean isTemConsulta() {
        return temConsulta;
    }

    public void setTemConsulta(boolean temConsulta) {
        this.temConsulta = temConsulta;
    }

    public void consultarDisponibilidade(Medico medico){
        medico.getMeusHorarios().forEach(meuHorario-> System.out.println(medico.getNome()+":"+ meuHorario));
        if (medico.getMeusHorarios().isEmpty()) {
            System.out.println(medico.getNome()+" esta sem Horários disponíneis");
        }
    }
    public void marcarConsulta(String horario,Medico medico, Agenda agd){
        if (medico.getMeusHorarios().contains(horario)){
            this.setTemConsulta(true);
            this.setMedico(medico);
            agd.getPacientes().put(this,horario);
            medico.getMeusHorarios().remove(horario);
            System.out.println("Consulta agendada com Sucesso!");
        }   else {
            System.out.println("ups!"+medico.getNome()+" não disponibilizou esse horário, porfavor escolha um horário disponilizado por ele ou escolha outro médico");
        }
    }
}
