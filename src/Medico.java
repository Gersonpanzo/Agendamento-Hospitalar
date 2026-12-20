import java.util.ArrayList;
import java.util.Map;

public class Medico {
    private String cpf;
    private String nome;
    private ArrayList<String>meusHorarios=new ArrayList<>();

    Medico(String nome,String cpf){
        this.nome=nome;
        this.cpf=cpf;
    }
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void DefinirHorarios(Agenda agd,String dia,String horario){
        if (!meusHorarios.contains(horario)){
        agd.getAgenda().put(dia,horario);
        meusHorarios.add(horario);
        }
        else{
            System.out.println("Este Horário Já está disponibilizado!");
        }
    }

    public ArrayList<String> getMeusHorarios() {
        return meusHorarios;
    }

    public void setMeusHorarios(ArrayList<String> meusHorarios) {
        this.meusHorarios = meusHorarios;
    }

    public void verConsultasMarcadas(Agenda agd){
        if (!agd.getPacientes().isEmpty()) {
        System.out.println("Você tem as seguintes consultas Marcadas");
        agd.getPacientes().entrySet().forEach(paciente-> System.out.println("Nome "+paciente.getKey().getNome()+" Cpf: "+paciente.getKey().getCpf()+" Idade: "+paciente.getKey().getIdade()+" Horário: "+paciente.getValue()));
        }
        else {
            System.out.println("Você não tem consulta nenhuma");
        }
    }

}
