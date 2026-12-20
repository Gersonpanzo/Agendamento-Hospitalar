import java.util.HashMap;
import java.util.Map;

public class Agenda {
    private Map<String,String>agenda=new HashMap<>();
    private Map<Paciente,String>pacientes=new HashMap<>();

    public Map<String, String> getAgenda() {
        return agenda;
    }

    public void setAgenda(Map<String, String> agenda) {
        this.agenda = agenda;
    }

    public Map<Paciente, String> getPacientes() {
        return pacientes;
    }

    public void setPacientes(Map<Paciente, String> pacientes) {
        this.pacientes = pacientes;
    }
}
