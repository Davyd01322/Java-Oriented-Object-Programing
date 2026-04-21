import java.util.ArrayList;
import java.util.Collection;

interface IMedico {
    public String getId();
    public void addPaciente(IPaciente paciente);
    public void removerPaciente(String idPaciente);
    public ArrayList<IPaciente> getPacientes();
    public String getClasse();
}