import javax.swing.*;

public class SimpleFrame extends JFrame{
    JButton load = new JButton("Load");
    JButton save = new JButton("Save");
    JButton unsubscribe = new JButton("Unsubscribe");
    public SimpleFrame(){
        super("Minha Janela");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.add(load);
        panel.add(save);
        panel.add(unsubscribe);
        add(panel);        
        setVisible(true);
    }
}
