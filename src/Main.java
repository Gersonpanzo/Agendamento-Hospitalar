//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Paciente p1=new Paciente("António Pedro",85,"175-420-877-01");
    Medico m1=new Medico("Geraldo Luis","124.349.899-01");
    Agenda ag1=new Agenda();
    m1.DefinirHorarios(ag1,"Segunda","8h00 am");

    p1.consultarDisponibilidade(m1);
    p1.marcarConsulta("9h00 am",m1,ag1);
    p1.consultarDisponibilidade(m1);
    m1.verConsultasMarcadas(ag1);
}
