import java.util.Map;
import java.util.TreeMap;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

class Paciente implements IPaciente {
    protected String sender;
    protected String diagnostico;
    protected TreeMap<String, IMedico> medicos = new TreeMap<>();
    
    public Paciente(String sender, String diagnostico){
        this.sender = sender;
        this.diagnostico = diagnostico;
    }
    
    public String getId(){
        return sender;
    }

    public void addMedico(IMedico medico){
        this.medicos.put(medico.getId(), medico);
    }


    public void removerMedico(String idMedico){
        this.medicos.remove(idMedico);
    }

    public ArrayList<IMedico> getMedicos(){
        ArrayList<IMedico> med = new ArrayList<>();

        for(IMedico m : this.medicos.values()){
            med.add(m);
        }

        return med;
    }

    public String getDiagnostico(){
        return diagnostico;
    }

    public String toString(){
        String text = "";

        text += String.format("Pac: %-16s %s", this.getId() + ":" + this.getDiagnostico(), "Meds: [");
        
        ArrayList<IMedico> medicos = this.getMedicos();
        for(int i = 0; i < medicos.size(); i++){
            if(i == 0){
                text += medicos.get(i).getId();
            }
            else{
                text += String.format(", %s", medicos.get(i).getId());
            }
        }
        text += "]";

        return text;
    }
}