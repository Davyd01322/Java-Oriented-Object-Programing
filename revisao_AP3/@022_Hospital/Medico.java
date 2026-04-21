import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

class Medico implements IMedico{
    String sender;
    String classe;
    TreeMap<String, IPaciente> pacientes = new TreeMap<>();
    
    public Medico(String sender, String classe){
        this.sender = sender;
        this.classe = classe;
    }
    
    public String getId(){
        return sender;
    }
    
    public void addPaciente(IPaciente paciente){
        if(!(this.pacientes.containsValue(paciente))){
            this.pacientes.put(paciente.getId(),paciente);
        }
    }
    
    public void removerPaciente(String idPaciente){
        if(this.pacientes.containsKey(idPaciente)){
            this.pacientes.remove(idPaciente);
        }
    }
    
    public ArrayList<IPaciente> getPacientes(){
        ArrayList<IPaciente> pac = new ArrayList<>();

        for(IPaciente p : this.pacientes.values()){
            pac.add(p);
        }

        return pac;
    }
    
    public String getClasse(){
        return classe;
    }
    
    public String toString(){
        String text = "";

        text += String.format("Med: %-16s %s", this.getId() + ":" + this.getClasse(), "Pacs: [");
        
        ArrayList<IPaciente> pacientes = this.getPacientes();
        for(int i = 0; i < pacientes.size(); i++){
            if(i == 0){
                text += pacientes.get(i).getId();
            }
            else{
                text += String.format(", %s", pacientes.get(i).getId());
            }
        }
        text += "]";

        return text;
    }
}