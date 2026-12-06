//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        program programs[] = new program[6];
        programs[0] = new Tool("excel",99);
        programs[1] = new Tool("Chrome", 500);
        programs[2] = new Game("CyberPunk2077",99999, Game.Genre.Action);
        programs[3] = new Game("Pokemon Sun",99999, Game.Genre.JRPG);
        programs[4] = new OnlineGame("Gta Online",80000, Game.Genre.Action,16);
        programs[5] = new OnlineGame("Fortnite",4000, Game.Genre.Action,100);
        for (program p: programs){
            p.install();
            p.run();
            if (p instanceof OnlineGame){
                ((OnlineGame) p).connect();
            }
        }
    }
}