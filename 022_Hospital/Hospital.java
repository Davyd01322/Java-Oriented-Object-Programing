import java.lang.reflect.Array;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.List;

class Hospital {
    private TreeMap<String, IPaciente> pacientes = new TreeMap<>();
    private TreeMap<String, IMedico> medicos = new TreeMap<>();

    public Hospital() {

    }

    public void removerPaciente(String sender) {
        this.pacientes.remove(sender);
    }

    public void removerMedico(String sender) {
        this.medicos.remove(sender);
    }

    public void addPaciente(IPaciente paciente) {
        this.pacientes.put(paciente.getId(), paciente);
    }

    public void addMedico(IMedico medico) {
        this.medicos.put(medico.getId(), medico);
    }

    public void vincular(String nomeMedico, String nomePaciente) {
        boolean flag = false;
        List<IMedico> med = new ArrayList<>(this.pacientes.get(nomePaciente).getMedicos());
        List<IPaciente> pac = new ArrayList<>(this.medicos.get(nomeMedico).getPacientes());
        int i = 0, j = 0;
        
        while(i < med.size() && !flag){
            if(med.get(i).getClasse().equals(this.medicos.get(nomeMedico).getClasse())){
                flag = true;
                j = i;
            }
            i++;
        }
        
        if(!flag){
            this.pacientes.get(nomePaciente).addMedico(this.medicos.get(nomeMedico));
            this.medicos.get(nomeMedico).addPaciente(this.pacientes.get(nomePaciente));
        }
        else{
            System.out.println(String.format("fail: ja existe outro medico da especialidade %s",med.get(j).getClasse()));
        }
    }

    public String toString() {
        String text = "";

        for (String p : this.pacientes.keySet()) {
            text += this.pacientes.get(p).toString();
        }
        for (String m : this.medicos.keySet()) {
            text += this.medicos.get(m).toString();
        }

        return text;
    }
}