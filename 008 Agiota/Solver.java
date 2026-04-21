import java.util.Scanner;

public class Solver {
    static Agiota ag;

    public static void main(String[] args) {
        Boolean flag = true;
        Scanner reader = new Scanner(System.in);
        String line = "";
        String cmd[];

        while (flag) {
            line = reader.nextLine();
            System.out.println("$" + line);
            cmd = line.split(" ");

            switch (cmd[0]) {
                case "init":
                    ag = new Agiota(Integer.parseInt(cmd[1]));
                    break;

                case "addCli":
                    ag.addClient(cmd[1], Integer.parseInt(cmd[2]));
                    break;

                case "lend":
                    ag.give(cmd[1], Integer.parseInt(cmd[2]));
                    break;

                case "show":
                    System.out.println(ag.toString());
                    break;

                case "receive":
                    ag.take(cmd[1], Integer.parseInt(cmd[2]));
                    break;

                case "kill":
                    ag.kill(cmd[1]);
                    break;

                case "end":
                    flag = false;
                    break;

                default:
                    System.out.println("comando invalido\n");
                    break;
            }
        }

        reader.close();
    }
}