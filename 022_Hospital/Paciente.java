import java.util.TreeMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class Paciente implements IPaciente {
    protected String sender;
    protected String diagnostico;
    protected TreeMap<String, IMedico> medicos = new TreeMap<>();

    public Paciente(String sender, String diagnostico) {
        this.sender = sender;
        this.diagnostico = diagnostico;
    }

    public String getId() {
        return sender;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void addMedico(IMedico medico) {
        this.medicos.put(medico.getId(), medico);
    }

    public void removerMedico(String idMedico) {
        this.medicos.remove(idMedico);
    }

    public Collection<IMedico> getMedicos() {
        ArrayList<IMedico> m = new ArrayList<>();

        for(String s : this.medicos.keySet()){
            m.add(this.medicos.get(s));
        }

        return m;
    }

    public String toString() {
        String text = "";
        text += String.format("Pac: %-16s %s", this.getId() + ':' + this.getDiagnostico(), "Meds:[");

        if(this.medicos.size() == 1){
            text += String.format("%s",this.medicos.get(this.medicos.firstKey()).getId());
        }
        else{
            for (String m : this.medicos.keySet()) {
                if (m == this.medicos.lastKey()) {
                    text += String.format("%s", this.medicos.get(m).getId());
                } else {
                    text += String.format("%s, ", this.medicos.get(m).getId());
                }
            }
        }
        text += "]\n";

        return text;
    }
}