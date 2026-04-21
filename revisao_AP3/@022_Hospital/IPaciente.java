import java.util.ArrayList;

interface IPaciente {
    public String getId();
    public void addMedico(IMedico medico);
    public void removerMedico(String idMedico);
    public ArrayList<IMedico> getMedicos();
    public String getDiagnostico();
}