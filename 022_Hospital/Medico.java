import java.util.TreeMap;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

class Medico implements IMedico {
    String sender;
    String classe;
    TreeMap<String, IPaciente> pacientes = new TreeMap<>();

    public Medico(String sender, String classe) {
        this.sender = sender;
        this.classe = classe;
    }

    public String getId() {
        return sender;
    }

    public String getClasse() {
        return classe;
    }

    public void addPaciente(IPaciente paciente) {
        this.pacientes.put(paciente.getId(), paciente);
    }

    public void removerPaciente(String idPaciente) {
        this.pacientes.remove(idPaciente);
    }

    public Collection<IPaciente> getPacientes() {
        List<IPaciente> p = new ArrayList<>();

        for(String s : this.pacientes.keySet()){
            p.add(this.pacientes.get(s));
        }

        return p;
    }

    public String toString() {
        String text = "";
        text += String.format("Med: %-16s %s", this.getId() + ":" + this.getClasse(), "Pacs:[");

        if(this.pacientes.size() == 1){
            text += String.format("%s",this.pacientes.get(this.pacientes.firstKey()).getId());
        }
        else{
            for (String p : this.pacientes.keySet()) {
                if (p == this.pacientes.lastKey()) {
                    text += String.format("%s", this.pacientes.get(p).getId());
                } else {
                    text += String.format("%s, ", this.pacientes.get(p).getId());
                }
            }
        }
        text += "]\n";

        return text;
    }
}