import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

class Hospital {
    private TreeMap<String, IPaciente> pacientes = new TreeMap<>();
    private TreeMap<String, IMedico> medicos = new TreeMap<>();
    
    public Hospital(){}
    
    public void removerPaciente(String sender){
        if(this.pacientes.containsKey(sender)){
            this.pacientes.remove(sender);
        }
    }
    
    public void removerMedico(String sender){
        if(this.medicos.containsKey(sender)){
            this.pacientes.remove(sender);
        }
    }
    
    public void addPaciente(IPaciente paciente){
        if(!(this.pacientes.containsKey(paciente.getId()))){
            this.pacientes.put(paciente.getId(), paciente);
        }
    }
    
    public void addMedico(IMedico medico){
        if(!(this.medicos.containsKey(medico.getId()))){
            this.medicos.put(medico.getId(), medico);
        }
    }
    
    public void vincular(String nomeMedico, String nomePaciente){
        if(this.medicos.containsKey(nomeMedico)){
            if(this.pacientes.containsKey(nomePaciente)){
                boolean flag = false;
                ArrayList<IMedico> m = this.pacientes.get(nomePaciente).getMedicos();

                for(int i = 0; i < m.size(); i++){
                    if(m.get(i).getClasse().equals(this.medicos.get(nomeMedico).getClasse())){
                        flag = true;
                    }
                }

                if(!flag){
                    IMedico med = this.medicos.get(nomeMedico);
                    IPaciente pac = this.pacientes.get(nomePaciente);

                    med.addPaciente(pac);
                    pac.addMedico(med);
                }
                else{
                    System.out.println(String.format("ja existe outro medico da especialidade %s", this.medicos.get(nomeMedico).getClasse()));
                }
            }
            else{
                System.out.println("Esse paciente nao está neste hospital");
            }
        }
        else{
            System.out.println("Esse medico nao trabalha neste hospital");
        }
    }
    
    public String toString(){
        String text = "";
        
        for(IPaciente paciente : this.pacientes.values()){
            text += paciente.toString() + "\n";
        }

        
        for(IMedico medico : this.medicos.values()){
            text += medico.toString() + "\n";
        }

        return text;
    }
}